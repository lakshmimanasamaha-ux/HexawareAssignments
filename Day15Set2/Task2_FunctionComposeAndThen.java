import java.util.function.Function;

public class Task2_FunctionComposeAndThen {
    public static void main(String[] args) {
        Function<Double,Double> earlyBird = fee -> fee * 0.90;
        Function<Double,Double> sibling = fee -> fee * 0.95;
        Function<Double,Double> scholarship = fee -> fee * 0.80;

        Function<Double,Double> andThen = earlyBird.andThen(sibling).andThen(scholarship);
        Function<Double,Double> compose = scholarship.compose(sibling).compose(earlyBird);

        double fee = 50000;
        System.out.println("andThen result: " + andThen.apply(fee));
        System.out.println("compose result: " + compose.apply(fee));
    }
}
