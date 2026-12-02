public class Exercicio13 {
    public static void main(String[] args) {
        System.out.println(25 + " °C equivalem a " + converterCelsius(25) + " °F");
    }

    static double converterCelsius(double celsius) {
        return celsius * 9 / 5 + 32;
    }
}
