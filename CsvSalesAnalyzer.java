import java.io.*;
import java.util.*;

public class CsvSalesAnalyzer extends SalesAnalyzer {

   
    public Map<Product, List<Integer>> loadSales(String file) throws Exception {

        Map<Product, List<Integer>> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String item = parts[0].trim();
                int sale = Integer.parseInt(parts[2].trim());

                Product p = new Product(item);
                map.computeIfAbsent(p, k -> new ArrayList<>()).add(sale);
            }
        }

        return map;
    }
}
