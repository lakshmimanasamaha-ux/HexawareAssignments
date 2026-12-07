import java.util.Locale;

public class Task2_InvoiceFormatting {
    public static void main(String[] args) {
        System.out.println("STRING.FORMAT");
        System.out.printf("%-20s %8s %12s%n", "Product", "Quantity", "Amount");
        System.out.printf(Locale.US, "%-20s %8d ₹%11.2f%n", "Laptop", 1, 50000.0);
        System.out.printf(Locale.US, "%-20s %8d ₹%11.2f%n", "Mouse", 2, 1000.0);

        String invoice = """
                INVOICE
                ----------------------------------------
                Customer : %s
                Invoice  : %d
                Subtotal : ₹%.2f
                Tax      : ₹%.2f
                Total    : ₹%.2f
                ----------------------------------------
                """.formatted("Asha Stores", 1001, 51000.0, 9180.0, 60180.0);
        System.out.println("\nTEXT BLOCK TEMPLATE");
        System.out.println(invoice);
    }
}
