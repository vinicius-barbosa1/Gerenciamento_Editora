import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static ControlePublicacoes controlePublicacoes = new ControlePublicacoes();

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n===== MENU DA BIBLIOTECA =====");
            System.out.println("1. Adicionar Publicação");
            System.out.println("2. Remover Publicação (por ID)");
            System.out.println("3. Buscar Publicação (por ID)");
            System.out.println("4. Listar Publicações");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Opção inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = -1;
                continue;
            }

            switch (opcao) {
                case 1:
                    adicionarPublicacao();
                    break;
                case 2:
                    System.out.print("Digite o ID da publicação para remover: ");
                    if (scanner.hasNextInt()) {
                       // biblioteca.removerPublicacao(scanner.nextInt());
                    } else {
                        System.out.println("ID inválido.");
                    }
                    scanner.nextLine();
                    break;
                case 3:
                    System.out.print("Digite o ID da publicação para buscar: ");
                    if (scanner.hasNextInt()) {
                     //   biblioteca.buscarPublicacao(scanner.nextInt());
                    } else {
                        System.out.println("ID inválido.");
                    }
                    scanner.nextLine();
                    break;
                case 4:
                    controlePublicacoes.listarPublicacao();
                    break;
                case 0:
                    System.out.println("Saindo do sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção não reconhecida. Tente novamente.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void adicionarPublicacao(){
        System.out.println("---Adicionar Publicação---");

        System.out.println("Tipo de Publicação (Livro ou Revista): ");
        String tipo = scanner.nextLine().toLowerCase();

        if(!tipo.equalsIgnoreCase("livro") && !tipo.equalsIgnoreCase("revista")){
            System.out.println("Tipo inválido!");
            return;
        }

        System.out.println("Título: ");
        String titulo = scanner.nextLine();

        System.out.println("Autor: ");
        String autor = scanner.nextLine();

        System.out.println("Ano de Publicação: ");
        int anoPublicacao = scanner.nextInt();

        scanner.nextLine();

        if(tipo.equalsIgnoreCase("livro")){
            System.out.println("ISBN: ");
            String isbn = scanner.nextLine();

            System.out.println("Número de páginas: ");
            int numPag = scanner.nextInt();

            scanner.nextLine();

            Livro livro = new Livro(titulo,autor,anoPublicacao,isbn,numPag);
            controlePublicacoes.adicionarPublicacao(livro);

        }else if(tipo.equalsIgnoreCase("revista")){
            System.out.println("Número da Edição: ");
            int edicao = scanner.nextInt();

            scanner.nextLine();

            System.out.println("Mês de Publicação: ");
            String mesPub = scanner.nextLine();


            Revista revista = new Revista(titulo, autor, anoPublicacao, edicao, mesPub);
            controlePublicacoes.adicionarPublicacao(revista);
        }

    }
}