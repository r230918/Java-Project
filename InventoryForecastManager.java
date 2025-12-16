import java.util.*;

public class InventoryForecastManager {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SalesAnalyzer analyzer = new CsvSalesAnalyzer();
        Forecaster forecaster = new LinearTrendForecaster();

        try {
            System.out.print("Enter item name: ");
            String itemName = sc.nextLine();

            System.out.print("Enter forecast period (e.g., next month = 7): ");
            int nextPeriod = sc.nextInt();

            System.out.print("Enter threshold value: ");
            int threshold = sc.nextInt();

            Map<Product, List<Integer>> data =
                analyzer.loadSales("sales_history.csv");

            Product target = new Product(itemName);

            if (!data.containsKey(target)) {
                System.out.println("Item not found in sales history.");
                return;
            }

            List<Integer> sales = data.get(target);
            double forecast = forecaster.forecast(sales, nextPeriod);

            System.out.println("\nForecast for " + itemName + ": " + forecast);

            if (forecast < threshold) {
                System.out.println("-->ALERT: Forecast below threshold!");
            }

            // write to CSV
            Map<Product, Double> output = new HashMap<>();
            output.put(target, forecast);

            analyzer.writeForecast("forecast.csv", output);

            System.out.println("\nForecast saved to forecast.csv");

        } catch (InsufficientDataException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
        	System.out.println("Thanks Namaste");
        }
        sc.close();
    }
}
