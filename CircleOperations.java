public class CircleOperations {
    public static void main(String[] args) {
        double rad = 8.5;

        double peri = circumference(rad);
        double areaVal = area(rad);

        System.out.println("Perimeter of circle: " + String.format("%.2f", peri));
        System.out.println("Circle area is: " + String.format("%.2f", areaVal));
    }

    static double circumference(double radiusValue) {
        return 2.0 * Math.PI * radiusValue;
    }

    static double area(double radiusValue) {
        return Math.PI * Math.pow(radiusValue, 2);
    }
}
