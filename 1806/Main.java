import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Evento[] eventos = new Evento[3];

        // Loop de cadastro dos eventos, pra n ter que digitar os inputs tres vezes, e deixar o codigo menor e mais simples
        for (int i = 0; i < 3; i++) {

            System.out.println("\n=== Cadastro do Evento " + (i + 1) + " ===");

            System.out.print("Código do evento: ");
            int codigo = sc.nextInt();
            sc.nextLine();

            System.out.print("Nome do evento: ");
            String nome = sc.nextLine();

            System.out.print("Local do evento: ");
            String local = sc.nextLine();

            System.out.print("Valor da inscrição: ");
            double valor = sc.nextDouble();

            System.out.print("Quantidade de vagas disponíveis: ");
            int vagas = sc.nextInt();

            System.out.print("Carga horária (em horas): ");
            int cargaHoraria = sc.nextInt();

            eventos[i] = new Evento(
                    codigo,
                    nome,
                    local,
                    valor,
                    vagas,
                    cargaHoraria
            );
        }

        // Exibe as informações
        System.out.println("\n===== EVENTOS CADASTRADOS =====");

        for (Evento evento : eventos) {

            System.out.println("\n-------------------------");

            evento.exibirInformacoes();

            if (evento.verificarVagas()) {
                System.out.println("Há vagas disponíveis.");
            } else {
                System.out.println("Não há vagas disponíveis.");
            }

            System.out.println("Situação das vagas: "
                    + evento.situacaoVagas());

            double valorFinal = evento.calcularDesconto();

            System.out.println("Valor final da inscrição: R$ " + valorFinal);

            evento.alertaVagas();
        }

        sc.close();
    }
}