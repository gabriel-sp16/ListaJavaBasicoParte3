package JavaBasico3MetodosDoZeroAoAvancado;

import java.util.Arrays;

public class Exercicio21 {
    static int[] menorEMaior(int[] valores) {
        int menor = valores[0];
        int maior = valores[0];

        for (int valor : valores) {
            if (valor < menor) {
                menor = valor;
            }
            if (valor > maior) {
                maior = valor;
            }
        }

        return new int[]{menor, maior};
    }

    public static void main(String[] args) {
        int[] numeros = {14, 3, 29, 8, 19};
        int[] extremos = menorEMaior(numeros);
        System.out.println(Arrays.toString(extremos));
    }
}
