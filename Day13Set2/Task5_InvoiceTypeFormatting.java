public class Task5_InvoiceTypeFormatting {
    static class Invoice {
        String customer;
        double amount;
        Invoice(String customer, double amount) {
            this.customer = customer; this.amount = amount;
        }
    }
    static class RetailInvoice extends Invoice {
        RetailInvoice(String customer, double amount) { super(customer, amount); }
    }
    static class CorporateInvoice extends Invoice {
        CorporateInvoice(String customer, double amount) { super(customer, amount); }
    }

    static void printInvoice(Object value) {
        if (value instanceof RetailInvoice retail) {
            System.out.println("RETAIL INVOICE");
            System.out.println("Customer: " + retail.customer);
            System.out.println("Amount: ₹" + retail.amount);
        } else if (value instanceof CorporateInvoice corporate) {
            System.out.println("CORPORATE INVOICE");
            System.out.println("Customer: " + corporate.customer);
            System.out.println("Amount: ₹" + corporate.amount);
        }
    }

    public static void main(String[] args) {
        printInvoice(new RetailInvoice("Asha Stores", 12500));
        printInvoice(new CorporateInvoice("ABC Technologies", 85000));
    }
}
