import java.util.ArrayList;
import java.util.Scanner;

// 1. Classe que define as informações de cada Contato
class Contato {
    private String nome;
    private String telefone;
    private String email;

    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    // Métodos para o sistema acessar os dados (Getters)
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public String getEmail() { return email; }
}

// 2. Classe Principal que controla a Agenda
public class AgendaContatos {
    public static void main(String[] args) {
        ArrayList<Contato> listaContatos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Alguns contatos de teste pré-salvos para você testar a pesquisa logo de cara
        listaContatos.add(new Contato("Carlos Silva", "11 99999-1111", "carlos@email.com"));
        listaContatos.add(new Contato("Ana Souza", "21 98888-2222", "ana.souza@email.com"));
        listaContatos.add(new Contato("Carlos Andrade", "31 97777-3333", "andrade@email.com"));

        while (true) {
            System.out.println("\n======== AGENDA DE CONTATOS ========");
            System.out.println("1 - Adicionar Contato");
            System.out.println("2 - Listar Todos os Contatos");
            System.out.println("3 - Pesquisar Contato por Nome");
            System.out.println("4 - Excluir Contato");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opcao: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado para não pular comandos

            if (opcao == 5) {
                System.out.println("Agenda fechada. Ate mais!");
                break;
            }

            switch (opcao) {
                case 1:
                    // ADICIONAR CONTATO
                    System.out.print("Digite o nome completo: ");
                    String nome = scanner.nextLine();
                    System.out.print("Digite o telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Digite o e-mail: ");
                    String email = scanner.nextLine();

                    listaContatos.add(new Contato(nome, telefone, email));
                    System.out.println("-> Contato adicionado com sucesso!");
                    break;

                case 2:
                    // LISTAR TODOS
                    System.out.println("\n--- TODOS OS CONTATOS ---");
                    if (listaContatos.isEmpty()) {
                        System.out.println("A sua agenda esta vazia.");
                    } else {
                        for (int i = 0; i < listaContatos.size(); i++) {
                            Contato c = listaContatos.get(i);
                            System.out.printf("[%d] Nome: %-18s | Tel: %-14s | E-mail: %s%n", 
                                    i, c.getNome(), c.getTelefone(), c.getEmail());
                        }
                    }
                    break;

                case 3:
                    // PESQUISAR POR NOME
                    System.out.print("Digite o nome (ou parte dele) para buscar: ");
                    String termoBusca = scanner.nextLine().toLowerCase();
                    boolean encontrou = false;

                    System.out.println("\n--- RESULTADOS DA PESQUISA ---");
                    for (Contato c : listaContatos) {
                        if (c.getNome().toLowerCase().contains(termoBusca)) {
                            System.out.printf("Nome: %-18s | Tel: %-14s | E-mail: %s%n", 
                                    c.getNome(), c.getTelefone(), c.getEmail());
                            encontrou = true;
                        }
                    }
                    if (!encontrou) {
                        System.out.println("Nenhum contato corresponde ao nome digitado.");
                    }
                    break;

                case 4:
                    // EXCLUIR CONTATO
                    System.out.println("\n--- EXCLUIR CONTATO ---");
                    if (listaContatos.isEmpty()) {
                        System.out.println("Nao ha contatos para excluir.");
                        break;
                    }
                    
                    // Mostra os contatos com o número do índice do lado para o usuário escolher
                    for (int i = 0; i < listaContatos.size(); i++) {
                        System.out.println("[" + i + "] " + listaContatos.get(i).getNome());
                    }
                    
                    System.out.print("Digite o numero do contato que deseja excluir: ");
                    int indiceExcluir = scanner.nextInt();

                    if (indiceExcluir >= 0 && indiceExcluir < listaContatos.size()) {
                        String nomeRemovido = listaContatos.get(indiceExcluir).getNome();
                        listaContatos.remove(indiceExcluir);
                        System.out.println("-> Contato '" + nomeRemovido + "' removido com sucesso!");
                    } else {
                        System.out.println("-> Numero invalido!");
                    }
                    break;

                default:
                    System.out.println("Opcao invalida! Tente novamente.");
            }
        }
        scanner.close();
    }
}