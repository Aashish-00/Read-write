import java.io.*;

public class Productfilter {
    public static void main(String[] args) {
        String inputFile = "products.csv";
        String outputFile = "filtered_products.csv";


        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
                FileWriter fw = new FileWriter(outputFile)) {

            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String name = parts[0];
                double price = Double.parseDouble(parts[1]);

                if (price > 1000) {
                    fw.write(name + "," + price + "\n");
                }
            }

            System.out.println("Filtering complete. Check " + outputFile);

        } catch (IOException e) {
            System.out.println("Error processing files: " + e.getMessage());
        }
    }
}
