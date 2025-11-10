public class ProductSalesReport {
    public static void main(String[]args) {
        int[][] productSales = {
                {300, 150, 700},
                {250, 200, 600}
        };
        int total = 0;
        int max = productSales[0][0];
        int min = productSales [0][0];
        int count = 0;

        for (int[] year : productSales) {
            for (int sale : year) {
                total+= sale;
                if (sale > max) max = sale;
                if (sale <min) min = sale;
                count++;
            }
        }
        double average = (double)  total/count;
        System.out.println("Product Sales Report - 2025");
        System.out.println("-----------------------------------");
        System.out.println("Total Sales:" + total);
        System.out.println("Average Sales:" + Math.round(average));
        System.out.println("Maximum sale:" + max);
        System.out.println("minimum sale:" + min);
        System.out.println("---------------------------------");

    }
}

