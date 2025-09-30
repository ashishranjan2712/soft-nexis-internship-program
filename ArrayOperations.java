public class ArrayOperations {
    public static void main(String[] args) {
        int[] values = {5, 2, 9, 1, 5};
        int total = 0;

        for (int i = 0; i < values.length; i++) {
            total = total + values[i];
        }

        System.out.println("Sum of elements: " + total);
    }
}
