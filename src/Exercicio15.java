public class Exercicio15 {
    public static void main(String[] args) {
        double imc = calcularIMC(68, 1.72);
        System.out.println(imc);
        System.out.println(classificar(imc));
    }

    static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }

    static String classificar(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 25) {
            return "Peso normal";
        } else if (imc < 30) {
            return "Sobrepeso";
        }
        return "Obesidade";
    }
}
