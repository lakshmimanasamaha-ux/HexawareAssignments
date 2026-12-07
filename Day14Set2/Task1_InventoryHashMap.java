import java.util.*;

public class Task1_InventoryHashMap {
    static class Product {
        String sku, name, category;
        int stock;
        double price;
        Product(String sku, String name, String category, int stock, double price) {
            this.sku=sku; this.name=name; this.category=category; this.stock=stock; this.price=price;
        }
        public String toString() {
            return sku + " " + name + " " + category + " Stock: " + stock + " Price: " + price;
        }
    }
    static class InventoryManager {
        HashMap<String, Product> inventory = new HashMap<>();
        void add(Product p) {
            inventory.put(p.sku, p);
        }
        void update(String sku, int stock) {
            Product p = inventory.get(sku);
            if (p != null) p.stock = stock;
        }
        void remove(String sku) { inventory.remove(sku); }
        void lowStock(int limit) {
            for (Product p : inventory.values())
                if (p.stock < limit) System.out.println(p);
        }
    }
    public static void main(String[] args) {
        InventoryManager manager = new InventoryManager();
        manager.add(new Product("P101","Laptop","Electronics",10,50000));
        manager.add(new Product("P102","Mouse","Electronics",3,500));
        manager.add(new Product("P103","Chair","Furniture",8,2000));
        manager.update("P102", 6);
        manager.remove("P103");
        System.out.println("Inventory:");
        manager.inventory.values().forEach(System.out::println);
        System.out.println("Low stock products:");
        manager.lowStock(5);
    }
}
