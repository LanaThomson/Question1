
package productsales_report;

public interface IProduct {
    int TotalSales(int[][] productSales);
    double AverageSales(int[][]productSales);
    int MaxSale(int[][]productSales);
    int MinSale(int[][]productSales);
}//Interface that was given to us
