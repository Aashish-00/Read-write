# Product Filter (Java)

This simple Java program demonstrates how to work with CSV files using **BufferedReader** and **FileWriter**.  
It reads a list of products from a `products.csv` file, filters out the ones with a price greater than `1000`,  
and writes the matching products to a new file `filtered_products.csv`.

---

## 📂 Project Structure
├── products.csv
├── filtered_products.csv (created after running the program)
└── ProductFilter.java

# How It Works

The program reads each line of products.csv using BufferedReader.
Each line is split by comma into name and price.
The price is converted into a double.
If the price is greater than 1000, the product is written into filtered_products.csv using FileWriter.
A success message is printed.
