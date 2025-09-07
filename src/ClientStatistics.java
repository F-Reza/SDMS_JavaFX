import javax.swing.*;
import java.sql.*;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;

@SuppressWarnings("unchecked")
public class ClientStatistics extends JFrame {
    private Connection con;
    private PreparedStatement pst;
    private ResultSet rs;

    public ClientStatistics() {
        setTitle("Client Statistics");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DefaultPieDataset dataset = new DefaultPieDataset();

        int activeCount = 0, inactiveCount = 0, total = 0;

        try {
            con = DbConnection.getConnection();

            // Active Clients
            pst = con.prepareStatement("SELECT COUNT(*) FROM users WHERE user_type = 'client' AND status = 'Active'");
            rs = pst.executeQuery();
            if (rs.next()) activeCount = rs.getInt(1);
            rs.close();
            pst.close();

            // Inactive Clients
            pst = con.prepareStatement("SELECT COUNT(*) FROM users WHERE user_type = 'client' AND status = 'Inactive'");
            rs = pst.executeQuery();
            if (rs.next()) inactiveCount = rs.getInt(1);
            rs.close();
            pst.close();

            // Total Clients
            total = activeCount + inactiveCount;

            // ✅ Add three slices
            dataset.setValue("Active Clients", activeCount);
            dataset.setValue("Inactive Clients", inactiveCount);
            dataset.setValue("Total Clients", total);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage());
            dataset.setValue("Error", 1);
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (con != null) con.close();
            } catch (SQLException ignored) {}
        }

        // Pie Chart
        JFreeChart chart = ChartFactory.createPieChart(
                "Client Distribution", dataset, true, true, false
        );

        // Show labels like: Active Clients (12) - 48%
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setLabelGenerator(new StandardPieSectionLabelGenerator("{0} ({1}) - {2}"));

        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);

        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ClientStatistics::new);
    }
}
