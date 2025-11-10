import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ProductSalesGui extends JFrame {

    private JTextArea displayArea;
    private JLabel yearLabel;

    int[][] productSales = {
            {300, 150, 700},
            {250, 200, 600}
    };

    int salesLimit = 500;

    public ProductSalesGui() {
        setTitle("Product Sales Application");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton loadBtn = new JButton("Load Product Data");
        JButton saveBtn = new JButton("Save Product Data");
        displayArea = new JTextArea(10, 30);
        displayArea.setEditable(false);
        yearLabel = new JLabel("Years processed:" + productSales.length);

        loadBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadData();
            }

            private void loadData() {
            }
        });

        add(loadBtn);
        add(saveBtn);
        add(new JScrollPane(displayArea));
        add(yearLabel);

        setVisible(true);
    }

    private <ProductSales> void loadData() {
        ProductSales ps = new ProductSales();
        int total = ps.TotalSales(ProductSales);
        double average = ps.equals(ProductSales);

        int overLimit = 0, underLimit = 0;
        for (int[] year : productSales) {
            for (int sale : year) {
                if (sale > salesLimit) overLimit++;
                else underLimit++;
            }
        }

        displayArea.setText(
                "Total Sales: " + total +
                        "\nAverage Sales: " + Math.round(average) +
                        "\nSales over limit: " + overLimit +
                        "\nSales under limit: " + underLimit
        );
    }

    public static void main(String[] args) {
        new ProductSalesGui();
    }
    }

