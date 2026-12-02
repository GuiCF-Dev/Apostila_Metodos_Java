public class Exercicio12 {
    public static void main(String[] args) {
        double resultado = media(8, 6, 7);
        System.out.println(resultado);
        System.out.println(situacao(resultado));
    }

    static double media(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }

    static String situacao(double media) {
        if (media >= 7) {
            return "Aprovado";
        }
        return "Reprovado";
    }
}
