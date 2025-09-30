public class MultiplicationTable {
    public static void main(String[] args) {
        int num = 7;
        int limit = 10;
        int counter = 1;

        while (counter <= limit) {
            System.out.println(num + " × " + counter + " = " + (num * counter));
            counter++;
        }
    }
}
