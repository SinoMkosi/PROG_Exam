import org.testng.annotations.Test;
import static org.junit.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductSalesTest {
    int[][] productSales = {
            {300, 150, 700},
            {250, 200, 600}
    };
    productSales ps = new productSales();

    @Test
public void CalculateTotalSales_ReturnsTotalSales() {
    int expected = 2200;
    assertEquals(expected, ps.TotalSales(productSales));

    }
    @Test
public void AverageSales_ReturnsAverageProductSales () {
        double expected = 366.67;
        assertEquals(expected, ps.AverageSales(productSales), 0.01);
    }
    @Test
 public void MaxSale_ReturnsMaximumSale() {
        assertEquals(700, ps.MaxSale(productSales));
    }

    @Test
 public void  MinSale_ReturnsMinimumSale() {
        assertEquals(150, ps.MinSale(productSales));
    }
}
// chatgpt was used to brainstorm imports for testing units
