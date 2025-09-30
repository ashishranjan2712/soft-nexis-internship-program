public class EvenOddChecker {
    public static void main(String[] args) {
        int number = 71;

        if ((number & 1) == 0) {   // using bitwise check instead of modulo
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}
