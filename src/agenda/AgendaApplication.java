/*
 * ALUNOS:
 * 1. AMANDA SILVINO DE MOURA SILVA
 * 2. CLEYTON ESLEY GOMES FERREIRA
 * 3. DÉBORA POLIANA DA SILVA
 * 4. KEYLLA PRICILA
 * 5. MIRELLA RABELLO BEZERRA
 */

package agenda;

import java.util.Scanner;

public class AgendaApplication {
    private static final String ARQUIVO = "contatos.csv";
    private static AgendaCSV agenda;
    private static Scanner sc;

    public static void main(String[] args) {
        agenda = new AgendaCSV(ARQUIVO);
        sc = new Scanner(System.in);
        agenda.carregarContatosCSV();

        int op;
        do {
            menu();
            op = lerInt();
            switch (op) {
                case 1 -> adicionar();
                case 2 -> buscar();
                case 3 -> remover();
                case 4 -> listar();
                case 5 -> agenda.salvarContatosCSV();
                case 6 -> agenda.carregarContatosCSV();
                case 7 -> { agenda.salvarContatosCSV(); System.out.println("Tchau!"); }
                default -> System.out.println("Opção inválida!");
            }
            if (op != 7) pausa();
        } while (op != 7);
        sc.close();
    }

    private static void menu() {
        System.out.println("\n=== AGENDA ELETRÔNICA ===");
        System.out.println("1. Adicionar Contato");
        System.out.println("2. Buscar Contato");
        System.out.println("3. Remover Contato");
        System.out.println("4. Listar Todos");
        System.out.println("5. Salvar em CSV");
        System.out.println("6. Carregar de CSV");
        System.out.println("7. Sair");
        System.out.print("Opção: ");
    }

    private static int lerInt() {
        try { return Integer.parseInt(sc.nextLine()); }
        catch (Exception e) { return -1; }
    }

    private static void adicionar() {
        System.out.println("\n--- Novo Contato ---");
        String nome = ler("Nome: ");
        String tel = ler("Telefone: ");
        String email = ler("E-mail: ");
        try {
            agenda.adicionarContato(new Contato(nome, tel, email));
            System.out.println("Contato adicionado!");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void buscar() {
        System.out.print("Nome para busca: ");
        try {
            System.out.println(agenda.buscarContato(sc.nextLine()));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void remover() {
        System.out.print("Nome para remover: ");
        try {
            agenda.removerContato(sc.nextLine());
            System.out.println("Removido!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void listar() {
        System.out.println("\n--- Contatos (" + agenda.tamanho() + ") ---");
        if (agenda.tamanho() == 0) System.out.println("Agenda vazia.");
        else agenda.listarTodosContatos().forEach(System.out::println);
    }

    private static String ler(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private static void pausa() {
        System.out.println("\nPressione ENTER para continuar...");
        sc.nextLine();
    }
}