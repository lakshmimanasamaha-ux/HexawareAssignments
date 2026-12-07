public class Task3_InvoiceToString {
    static class InvoiceLine {
        private String item;
        private int quantity;
        private double price;
        InvoiceLine(String item, int quantity, double price) {
            this.item = item; this.quantity = quantity; this.price = price;
        }
        @Override
        public String toString() {
            return item + " | Quantity: " + quantity + " | Amount: ₹" + quantity * price;
        }
    }

    static class Invoice {
        private int number;
        private String customer;
        private InvoiceLine line;
        Invoice(int number, String customer, InvoiceLine line) {
            this.number = number; this.customer = customer; this.line = line;
        }
        @Override
        public String toString() {
            return "Invoice No: " + number + " | Customer: " + customer + " | " + line;
        }
    }

    public static void main(String[] args) {
        InvoiceLine line = new InvoiceLine("Keyboard", 2, 750);
        Invoice invoice = new Invoice(1001, "Asha Stores", line);
        System.out.println(invoice);
        System.out.println("Log entry: " + invoice);
    }
}
