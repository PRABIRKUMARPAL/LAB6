public class BankMain {

    public static void main(String[] args) {

        double si = Bank.InterestCalculator.calculate(1000, 2, 5);
        System.out.println("Simple Interest = " + si);
    }
}

class Bank {

    int rate = 10;

    static class InterestCalculator {

        static double calculate(double p, double t, double r) {

            return (p * t * r) / 100;
        }
    }
}
