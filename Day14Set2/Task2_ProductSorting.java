import java.util.*;

public class Task2_ProductSorting {
    static class Product implements Comparable<Product> {
        String name, category;
        int stock;
        double price;
        Product(String name, String category, int stock, double price) {
            this.name=name; this.category=category; this.stock=stock; this.price=price;
        }
        public int compareTo(Product p) {
            int result = category.compareTo(p.category);
            if (result == 0) result = Integer.compare(p.stock, stock);
            if (result == 0) result = name.compareTo(p.name);
            return result;
        }
        public String toString() {
            return category + " | " + name + " | Stock: " + stock + " | Price: " + price;
        }
    }
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop","Electronics",10,50000));
        products.add(new Product("Mouse","Electronics",25,500));
        products.add(new Product("Chair","Furniture",8,2000));
        products.add(new Product("Table","Furniture",4,5000));

        Collections.sort(products);
        System.out.println("Comparable: Category, stock descending, name");
        products.forEach(System.out::println);

        products.sort(Comparator.comparingDouble(p -> p.price));
        System.out.println("\nComparator: Price ascending");
        products.forEach(System.out::println);
    }
}
