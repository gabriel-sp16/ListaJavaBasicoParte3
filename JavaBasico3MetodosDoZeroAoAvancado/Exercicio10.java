package JavaBasico3MetodosDoZeroAoAvancado;

public class Exercicio10 {
    static String parOuImpar(int numero) {
        if (numero % 2 == 0) {
            return "PAR";
        }
        return "IMPAR";
    }

    public static void main(String[] args) {
        System.out.println(parOuImpar(8));
        System.out.println(parOuImpar(7));
    }
}
