public class Task4_StaticFinal {
    static int invoiceCounter;
    static {
        invoiceCounter = 1000;
        System.out.println("Static block executed");
    }

    static final double TAX_RATE = 0.18;
    private final int invoiceNumber;

    Task4_StaticFinal() {
        invoiceNumber = ++invoiceCounter;
    }

    final void displayInvoice() {
        System.out.println("Invoice Number: " + invoiceNumber);
        System.out.println("Tax Rate: " + TAX_RATE);
    }

    public static void main(String[] args) {
        Task4_StaticFinal invoice1 = new Task4_StaticFinal();
        Task4_StaticFinal invoice2 = new Task4_StaticFinal();
        invoice1.displayInvoice();
        invoice2.displayInvoice();

        // final variable cannot be reassigned.
        // final method cannot be overridden.
        // final class cannot be inherited.
    }
}
