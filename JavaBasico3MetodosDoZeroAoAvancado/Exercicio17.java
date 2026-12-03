package JavaBasico3MetodosDoZeroAoAvancado;

public class Exercicio17 {
    static int somar(int... valores) {
        int total = 0;
        for (int valor : valores) {
            total += valor;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(somar(10, 20));
        System.out.println(somar(5, 10, 15, 20));
    }
}
