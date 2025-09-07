import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class OrderStatus extends JFrame {

    private JTable table;
    private String[] steps = {"Placed", "In Production", "Quality Check", "Dispatched", "Delivered"};
    private int currentStep = 0; // 0-based index
    private JPanel timelinePanel;
    private Map<String, Integer> stepMap;

    // Progress bar components
    private JProgressBar progressBar;
    private JLabel progressLabel;

    public OrderStatus() {
        setTitle("Order Status");
        setSize(1080, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Map step names to indexes
        stepMap = new HashMap<>();
        for (int i = 0; i < steps.length; i++) stepMap.put(steps[i], i);

        // ---------- Timeline Panel ----------
        timelinePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawTimeline(g);
            }
        };
        timelinePanel.setPreferredSize(new Dimension(800, 100));
        timelinePanel.setBackground(Color.WHITE);

        // Timeline wrapper with padding
        JPanel timelineWrapper = new JPanel(new BorderLayout());
        timelineWrapper.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        timelineWrapper.add(timelinePanel, BorderLayout.CENTER);
        add(timelineWrapper, BorderLayout.NORTH);

        // ---------- Orders Table ----------
        String[] columnNames = {"Order ID", "Steel Type", "Grade", "Width", "Length", "Order Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setFont(new Font("Times New Roman", Font.PLAIN, 16));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Load data from DB
        loadOrdersFromDB(model);

        // Table selection listener
        table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                    String status = table.getValueAt(table.getSelectedRow(), 6).toString();
                    currentStep = stepMap.getOrDefault(status, 0);
                    timelinePanel.repaint();

                    // Update progress bar
                    progressBar.setValue(currentStep + 1);
                    progressLabel.setText("Order Status: " + status);
                }
            }
        });

        // ---------- Progress Bar ----------
        progressLabel = new JLabel("Select an order to see progress");
        progressLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));

        progressBar = new JProgressBar(0, steps.length);
        progressBar.setStringPainted(true);

        JPanel progressPanel = new JPanel(new BorderLayout());
        progressPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        progressPanel.add(progressLabel, BorderLayout.NORTH);
        progressPanel.add(progressBar, BorderLayout.CENTER);

        add(progressPanel, BorderLayout.SOUTH);
    }

    private void drawTimeline(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setStroke(new BasicStroke(4));
        int width = timelinePanel.getWidth();
        int height = timelinePanel.getHeight();
        int gap = width / (steps.length + 1);

        for (int i = 0; i < steps.length; i++) {
            int x = gap * (i + 1);
            int y = height / 2;

            // Draw connecting line
            if (i > 0) {
                int prevX = gap * i;
                g2.setColor(i <= currentStep ? Color.GREEN : Color.GRAY);
                g2.drawLine(prevX, y, x, y);
            }

            // Draw step circle
            if (i < currentStep) g2.setColor(Color.GREEN);
            else if (i == currentStep) g2.setColor(Color.ORANGE);
            else g2.setColor(Color.GRAY);
            g2.fillOval(x - 15, y - 15, 30, 30);

            // Draw step label
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Times New Roman", Font.BOLD, 16));
            int textWidth = g2.getFontMetrics().stringWidth(steps[i]);
            g2.drawString(steps[i], x - textWidth / 2, y + 40);
        }
    }

    private void loadOrdersFromDB(DefaultTableModel model) {
        Connection con = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        // Get current client ID from session
        int clientId = UserSession.getInstance().getUserId();

        try {
            con = DbConnection.getConnection(); // replace with your DB helper
            String query = "SELECT order_id, steel_type, grade, width, length, order_date, order_status " +
                           "FROM orders WHERE client_id = ?";
            pst = con.prepareStatement(query);
            pst.setInt(1, clientId); // filter by current client
            rs = pst.executeQuery();

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("order_id"),
                        rs.getString("steel_type"),
                        rs.getString("grade"),
                        rs.getDouble("width"),
                        rs.getDouble("length"),
                        rs.getDate("order_date"),
                        rs.getString("order_status")
                };
                model.addRow(row);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "DB Error: " + ex.getMessage());
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException ignored) {}
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new OrderStatus().setVisible(true));
    }
}
