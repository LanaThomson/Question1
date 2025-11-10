
package productsales_report1;

public class ProductSales_Report1 {
    public static void main(String[] args) {

  
        String[] sales = {"Year 1", "Year 2"};

        int[][] ProductSales = {
            {300,150,700},
            {250,200,600} 
        };


        ProductSales PS = new ProductSales();
        int[] totalSales = new int[sales.length];

        System.out.println("PRODUCT SALES REPORT\n");
        System.out.printf("%-15s%-15s%-15s%-15s%n", "", "QUARTER 1", "QUARTER 2", "QUARTER #");
        System.out.println("------------------------------------------------------------------------------------");

        for (int i = 0; i < sales.length; i++) {
            System.out.printf("%-15s%-15d%-15d%-15d%n",
                    sales[i],
                    ProductSales[i][0],
                    ProductSales[i][1],
                    ProductSales[i][2]);

            totalSales[i] = PS.TotalSales(ProductSales[i]);
        }

        System.out.println();

     
        System.out.println("Total sales " + PS.TotalSales(ProductSales));
        System.out.println("TAverage sales " + PS.AverageSales(ProductSales));
        System.out.println("Maximum sale" +PS.MaxSale(ProductSales));
        System.out.println("MinimumSales: " + PS.MinSale(ProductSales));
    }
}