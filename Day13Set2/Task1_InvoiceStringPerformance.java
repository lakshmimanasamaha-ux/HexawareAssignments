public class Task1_InvoiceStringPerformance {
    public static void main(String[] args) {
        String[] items = new String[1000];
        for (int i = 0; i < 1000; i++) items[i] = "Product " + (i + 1);

        long start = System.nanoTime();
        String invoice1 = "";
        for (String item : items) invoice1 += item + "\n";
        long concatTime = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuilder invoice2 = new StringBuilder();
        for (String item : items) invoice2.append(item).append("\n");
        long builderTime = System.nanoTime() - start;

        start = System.nanoTime();
        StringBuffer invoice3 = new StringBuffer();
        for (String item : items) invoice3.append(item).append("\n");
        long bufferTime = System.nanoTime() - start;

        System.out.printf("String concatenation: %.3f ms%n", concatTime / 1_000_000.0);
        System.out.printf("StringBuilder: %.3f ms%n", builderTime / 1_000_000.0);
        System.out.printf("StringBuffer: %.3f ms%n", bufferTime / 1_000_000.0);
        System.out.println("Line items: " + items.length);
    }
}
