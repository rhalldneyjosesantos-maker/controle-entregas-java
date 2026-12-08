import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Controle de Entregas — projeto de portfólio em Java.
 * Simula a rotina de um assistente de operações/logística:
 * cadastra entregas, atualiza o status e gera um resumo do dia.
 *
 * Para compilar e rodar:
 *   javac src/Main.java -d out
 *   java -cp out Main
 */
public class Main {

    enum Status {
        PENDENTE, EM_ROTA, ENTREGUE
    }

    static class Entrega {
        String codigo;
        String destinatario;
        String cidade;
        Status status;

        Entrega(String codigo, String destinatario, String cidade) {
            this.codigo = codigo;
            this.destinatario = destinatario;
            this.cidade = cidade;
            this.status = Status.PENDENTE;
        }

        @Override
        public String toString() {
            return codigo + " | " + destinatario + " | " + cidade + " | " + status;
        }
    }

    private static final List<Entrega> entregas = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Dados de exemplo para testar o sistema
        entregas.add(new Entrega("TX-1001", "Maria Silva", "Recife"));
        entregas.add(new Entrega("TX-1002", "João Pedro", "Jaboatão dos Guararapes"));
        entregas.add(new Entrega("TX-1003", "Ana Souza", "Olinda"));

        int opcao;
        do {
            System.out.println("\n=== CONTROLE DE ENTREGAS ===");
            System.out.println("1 - Listar entregas");
            System.out.println("2 - Cadastrar entrega");
            System.out.println("3 - Atualizar status");
            System.out.println("4 - Resumo do dia");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = lerInteiro();

            switch (opcao) {
                case 1 -> listar();
                case 2 -> cadastrar();
                case 3 -> atualizarStatus();
                case 4 -> resumo();
                case 0 -> System.out.println("Saindo... até mais!");
                default -> System.out.println("Opção inválida, tente novamente.");
            }
        } while (opcao != 0);
    }

    private static void listar() {
        if (entregas.isEmpty()) {
            System.out.println("Nenhuma entrega cadastrada.");
            return;
        }
        System.out.println("\n--- Entregas ---");
        entregas.forEach(System.out::println);
    }

    private static void cadastrar() {
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Destinatário: ");
        String destinatario = scanner.nextLine();
        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();
        entregas.add(new Entrega(codigo, destinatario, cidade));
        System.out.println("Entrega cadastrada com sucesso!");
    }

    private static void atualizarStatus() {
        System.out.print("Código da entrega: ");
        String codigo = scanner.nextLine();
        for (Entrega entrega : entregas) {
            if (entrega.codigo.equalsIgnoreCase(codigo)) {
                System.out.println("Status atual: " + entrega.status);
                System.out.println("Novo status: 1-PENDENTE  2-EM_ROTA  3-ENTREGUE");
                System.out.print("Escolha: ");
                int escolha = lerInteiro();
                if (escolha >= 1 && escolha <= 3) {
                    entrega.status = Status.values()[escolha - 1];
                    System.out.println("Status atualizado para " + entrega.status);
                } else {
                    System.out.println("Status inválido.");
                }
                return;
            }
        }
        System.out.println("Entrega não encontrada.");
    }

    private static void resumo() {
        long entregues = entregas.stream().filter(e -> e.status == Status.ENTREGUE).count();
        long emRota = entregas.stream().filter(e -> e.status == Status.EM_ROTA).count();
        long pendentes = entregas.stream().filter(e -> e.status == Status.PENDENTE).count();
        System.out.println("\n--- Resumo do dia ---");
        System.out.println("Total: " + entregas.size());
        System.out.println("Entregues: " + entregues);
        System.out.println("Em rota: " + emRota);
        System.out.println("Pendentes: " + pendentes);
    }

    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número: ");
            scanner.next();
        }
        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;
    }
}
