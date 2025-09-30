public class PrimeChecker {
    public static void main(String[] args) {
        int number = 29;
        boolean primeFlag = true;

        if (number <= 1) {
            primeFlag = false;
        } else {
            int divisor = 2;
            while (divisor * divisor <= number) {
                if (number % divisor == 0) {
                    primeFlag = false;
                    break;
                }
                divisor++;
            }
        }

        if (primeFlag) {
            System.out.println(number + " is a prime number");
        } else {
            System.out.println(number + " is not a prime number");
        }
    }
}
