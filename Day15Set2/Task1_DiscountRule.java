public class Task1_DiscountRule {
    @FunctionalInterface
    interface DiscountRule {
        double apply(double fee);
        default DiscountRule andThenRule(DiscountRule next) {
            return fee -> next.apply(this.apply(fee));
        }
    }
    public static void main(String[] args) {
        DiscountRule earlyBird = fee -> fee * 0.90;
        DiscountRule sibling = fee -> fee * 0.95;
        DiscountRule scholarship = fee -> fee * 0.80;
        double fee = 50000;

        System.out.println("Early bird: " + earlyBird.apply(fee));
        System.out.println("Sibling: " + sibling.apply(fee));
        System.out.println("Scholarship: " + scholarship.apply(fee));
        System.out.println("Combined: " +
                earlyBird.andThenRule(sibling).andThenRule(scholarship).apply(fee));
    }
}
