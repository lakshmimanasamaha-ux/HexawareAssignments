public class Task5_AutoboxingIntegerCache {
    public static void main(String[] args) {
        int value = 100;
        Integer object = value;
        int number = object;
        System.out.println("Autoboxing: " + object);
        System.out.println("Unboxing: " + number);

        Integer a = 127, b = 127;
        Integer x = 1000, y = 1000;
        System.out.println("127 using == : " + (a == b));
        System.out.println("127 using equals(): " + a.equals(b));
        System.out.println("1000 using == : " + (x == y));
        System.out.println("1000 using equals(): " + x.equals(y));
    }
}
