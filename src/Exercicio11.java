public class Exercicio11 {
    public static void main(String[] args) {
        double subtotal = calcularSubtotal(12.50, 4);
        double desconto = calcularDesconto(subtotal);
        System.out.println(calcularTotal(subtotal, desconto));
    }

    static double calcularSubtotal(double preco, int quantidade) {
        return preco * quantidade;
    }

    static double calcularDesconto(double subtotal) {
        return subtotal * 0.10;
    }

    static double calcularTotal(double subtotal, double desconto) {
        return subtotal - desconto;
    }
}
