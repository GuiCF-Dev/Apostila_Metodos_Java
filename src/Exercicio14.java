public class Exercicio14 {
    public static void main(String[] args) {
        int idade = 16;
        if (podeVotar(idade)) {
            System.out.println("Pode votar");
        } else {
            System.out.println("Não pode votar");
        }
    }

    static boolean podeVotar(int idade) {
        return idade >= 16;
    }
}
