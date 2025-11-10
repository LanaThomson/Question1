
package productsales_report1;

public class ProductSales implements IProduct {
    
    @Override
    public int TotalSales(int[][] productSales) {
        int total=0;
        for(int sale:productSales){
            total += sale;
        }
        return total;
    }

    @Override
    public double AverageSales(int[][] productSales) {
        for(int i =0;i<productSales.length;i++){
            int sum=0;
                    for(int j =0;j<productSales.length;j++){
                        sum += productSales[i][j];
                    }
                    int average = sum/productSales[i].length;
                    System.out.printf("Total sales: ", productSales[i],average);
        }
    }

    @Override
    public int MaxSale(int[][] productSales) {

    }

    @Override
    public int MinSale(int[][] productSales) {
        
    }
    
}
