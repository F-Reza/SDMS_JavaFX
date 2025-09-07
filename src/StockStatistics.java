import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.labels.CategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.chart.ui.TextAnchor;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.category.CategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class StockStatistics extends JFrame {

    public StockStatistics() {
        setTitle("Stock Statistics");
        setSize(1080, 740);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Map<String, String> gradeMap = new HashMap<>();

        // ✅ Use your DbConnection class instead of DriverManager
        try (Connection con = DbConnection.getConnection();
             PreparedStatement pst = con.prepareStatement("SELECT stock_id, steel_type, grade, tonnes_available FROM stocks");
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                String type = rs.getString("steel_type");
                String grade = rs.getString("grade");
                int qty = rs.getInt("tonnes_available");

                dataset.addValue(qty, "Stock", type);
                gradeMap.put(type, grade);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage());
        }

        // ✅ Create chart
        JFreeChart chart = ChartFactory.createBarChart(
                "Stock Levels",
                "Type of Steel",
                "Tonnes Available",
                dataset
        );

        // ✅ Rotate X-axis labels
        CategoryPlot plot = chart.getCategoryPlot();
        CategoryAxis domainAxis = plot.getDomainAxis();
        domainAxis.setCategoryLabelPositions(
                CategoryLabelPositions.createUpRotationLabelPositions(Math.PI / 4)
        );

        // ✅ Customize bars
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, new Color(30, 144, 255));
        renderer.setBarPainter(new StandardBarPainter());

        // ✅ Show grade labels on bars
        renderer.setDefaultItemLabelGenerator(new CategoryItemLabelGenerator() {
            @Override
            public String generateLabel(CategoryDataset dataset, int row, int column) {
                String type = (String) dataset.getColumnKey(column);
                return gradeMap.getOrDefault(type, "");
            }

            @Override
            public String generateRowLabel(CategoryDataset dataset, int row) {
                return null;
            }

            @Override
            public String generateColumnLabel(CategoryDataset dataset, int column) {
                return null;
            }
        });

        renderer.setDefaultItemLabelsVisible(true);
        renderer.setDefaultPositiveItemLabelPosition(new ItemLabelPosition(
                org.jfree.chart.labels.ItemLabelAnchor.OUTSIDE12,
                TextAnchor.BASELINE_CENTER
        ));

        // ✅ Add chart to panel
        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StockStatistics::new);
    }
}