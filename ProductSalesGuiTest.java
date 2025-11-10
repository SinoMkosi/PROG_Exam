import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductSalesGuiTest {
    @Test
    public void getSalesOverLimit_ReturnsNumberOfSales() {
        // Arrange
        int[][] testData = {
                {300, 150, 700}, // 1 over limit (700)
                {250, 200, 600}  // 1 over limit (600)
        };
        ProductSales productSales = new ProductSales(testData);

        // Act
        int result = productSales.getSalesOverLimit();

        // Assert
        assertEquals(2, result, "Should return 2 sales over the limit (500)");
    }

    @Test
    public void getSalesUnderLimit_ReturnsNumberOfSales() {
        // Arrange
        int[][] testData = {
                {300, 150, 700}, // 2 under limit (300, 150)
                {250, 200, 600}  // 2 under limit (250, 200)
        };
        ProductSales productSales = new ProductSales(testData);

        // Act
        int result = productSales.getSalesUnderLimit();

        // Assert
        assertEquals(4, result, "Should return 4 sales under or equal to the limit (500)");
    }

    @Test
    public void getTotalSales_ReturnsCorrectTotal() {
        // Arrange
        int[][] testData = {
                {300, 150, 700},
                {250, 200, 600}
        };
        ProductSales productSales = new ProductSales(testData);

        // Act
        int result = productSales.getTotalSales();

        // Assert
        assertEquals(2200, result, "Total sales should be 2200");
    }

    @Test
    public void getAverageSales_ReturnsCorrectAverage() {
        // Arrange
        int[][] testData = {
                {300, 150, 700},
                {250, 200, 600}
        };
        ProductSales productSales = new ProductSales(testData);

        // Act
        double result = productSales.getAverageSales();

        // Assert
        assertEquals(366.666, result, 0.001, "Average should be approximately 366.666");
    }

    @Test
    public void getProductsProcessed_ReturnsCorrectYears() {
        // Arrange
        int[][] testData = {
                {300, 150, 700},
                {250, 200, 600}
        };
        ProductSales productSales = new ProductSales(testData);

        // Act
        int result = productSales.getProductsProcessed();

        // Assert
        assertEquals(2, result, "Should process 2 years of data");
    }

    private class ProductSales {
        public ProductSales(int[][] testData) {
        }

        public double getAverageSales() {
        }
    }
}

// chatgpt was used to brainstorm imports for testing units only