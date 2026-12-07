import java.util.Optional;
import java.util.function.Function;

public class Task3_ProceduralToLambda {
    static double oldCalculation(double fee) {
        if (fee > 0) return fee - fee * 0.10;
        return 0;
    }
    static double newCalculation(double fee) {
        Function<Double,Double> discount = amount -> amount * 0.90;
        return Optional.of(fee).filter(amount -> amount > 0)
                .map(discount).orElse(0.0);
    }
    public static void main(String[] args) {
        double fee = 50000;
        System.out.println("Procedural result: " + oldCalculation(fee));
        System.out.println("Lambda result: " + newCalculation(fee));
    }
}
