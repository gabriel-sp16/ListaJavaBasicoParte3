package JavaBasico3MetodosDoZeroAoAvancado;

public class Exercicio42 {
    static int somarDigitos(int n) {
        int valorAbsoluto = Math.abs(n);
        if (valorAbsoluto < 10) {
            return valorAbsoluto;
        }
        return (valorAbsoluto % 10) + somarDigitos(valorAbsoluto / 10);
    }

    public static void main(String[] args) {
        System.out.println(somarDigitos(482));
    }
}