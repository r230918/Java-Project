import java.util.*;

public abstract class SalesAnalyzer
{
    public abstract Map<Product, List<Integer>> loadSales(String file) throws Exception;

    public void writeForecast(String file, Map<Product, Double> forecastMap) throws Exception
    {
        try (java.io.PrintWriter pw = new java.io.PrintWriter(file)) {
            pw.println("Item,Forecast");
            for (var entry : forecastMap.entrySet()) {
                pw.println(entry.getKey().getName() + "," + entry.getValue());
            }
        }
    }
}
