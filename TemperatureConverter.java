public class TemperatureConverter {
    public static void main(String[] args) {
        double fahrenheit = 91;
        double celsius = (fahrenheit * 9/5) + 32;
        System.out.printf("%.2f°F = %.2f°C\n", fahrenheit, celsius);
    }
}
