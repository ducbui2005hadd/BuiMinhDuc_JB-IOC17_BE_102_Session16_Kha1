import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Kha1 {
    static class Product {
        private int id;
        private String name;
        private double price;

        public Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Name: " + name + ", Price: " + price;
        }
    }

    public static void main(String[] args) {
        Map<Integer, Product> products = new HashMap<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = Integer.parseInt(scanner.nextLine());

                    if (products.containsKey(id)) {
                        System.out.println("Product ID already exists!");
                    } else {
                        System.out.print("Enter Product Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Product Price: ");
                        double price = Double.parseDouble(scanner.nextLine());

                        Product newProduct = new Product(id, name, price);
                        products.put(id, newProduct);
                        System.out.println("Product added successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID to edit: ");
                    int editId = Integer.parseInt(scanner.nextLine());

                    if (products.containsKey(editId)) {
                        Product productToEdit = products.get(editId);

                        System.out.print("Enter new Product Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter new Product Price: ");
                        double newPrice = Double.parseDouble(scanner.nextLine());

                        productToEdit.setName(newName);
                        productToEdit.setPrice(newPrice);
                        System.out.println("Product updated successfully.");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to delete: ");
                    int deleteId = Integer.parseInt(scanner.nextLine());

                    if (products.containsKey(deleteId)) {
                        products.remove(deleteId);
                        System.out.println("Product deleted successfully.");
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    if (products.isEmpty()) {
                        System.out.println("No products to display.");
                    } else {
                        for (Product p : products.values()) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Products with price greater than 100:");
                    products.values().stream()
                            .filter(p -> p.getPrice() > 100)
                            .forEach(System.out::println);
                    break;

                case 6:
                    double totalValue = products.values().stream()
                            .mapToDouble(Product::getPrice)
                            .sum();
                    System.out.println("Total value of products: " + totalValue);
                    break;

                case 0:
                    System.out.println("Exiting system...");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}