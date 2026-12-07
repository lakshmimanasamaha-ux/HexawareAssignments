import java.util.*;

public class Task4_GenericRepository {
    interface Identifiable { String getId(); }

    static class Product implements Identifiable {
        String sku, name;
        Product(String sku, String name) { this.sku=sku; this.name=name; }
        public String getId() { return sku; }
        public String toString() { return sku + " - " + name; }
    }
    static class Supplier implements Identifiable {
        String supplierId, name;
        Supplier(String id, String name) { supplierId=id; this.name=name; }
        public String getId() { return supplierId; }
        public String toString() { return supplierId + " - " + name; }
    }
    static class Repository<T extends Identifiable> {
        HashMap<String,T> data = new HashMap<>();
        void add(T item) { data.put(item.getId(), item); }
        T find(String id) { return data.get(id); }
        void remove(String id) { data.remove(id); }
        void display() { for (T item : data.values()) System.out.println(item); }
    }
    public static void main(String[] args) {
        Repository<Product> productRepo = new Repository<>();
        productRepo.add(new Product("P101","Laptop"));
        productRepo.add(new Product("P102","Mouse"));
        System.out.println("Product Repository:");
        productRepo.display();

        Repository<Supplier> supplierRepo = new Repository<>();
        supplierRepo.add(new Supplier("S101","ABC Suppliers"));
        supplierRepo.add(new Supplier("S102","XYZ Suppliers"));
        System.out.println("Supplier Repository:");
        supplierRepo.display();
    }
}
