package JavaBasico3MetodosDoZeroAoAvancado;

import java.util.Optional;

public class Exercicio25 {
    static Optional<String> buscarNome(String[] nomes, String procurado) {
        for (String nome : nomes) {
            if (nome.equals(procurado)) {
                return Optional.of(nome);
            }
        }
        return Optional.empty();
    }

    public static void main(String[] args) {
        String[] turma = {"Ana", "Bruno", "Carla", "Diego"};

        System.out.println(buscarNome(turma, "Carla").orElse("Não encontrado"));
        System.out.println(buscarNome(turma, "Lucas").orElse("Não encontrado"));
    }
}
