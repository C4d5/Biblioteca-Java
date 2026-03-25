
import java.util.Scanner;

interface ItemEmprestavel {
    boolean isDisponivel();
    void emprestar();
    void devolver();
}


public class App {
    private Biblioteca biblioteca;
    private Scanner scanner;

    public App(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        int opcao;
        do {
            
    System.out.println("-----Menu -----");
    System.out.println("1. Cadastrar Usuário");
    System.out.println("2. Cadastrar Livro");
    System.out.println("3. Prucurar Livros");
    System.out.println("4. Emprestar Livro");
    System.out.println("5. Devolver livro");
    System.out.println("6. Gerar Relatório");
    System.out.println("7. Sair");
    System.out.print("Escolha uma opcao: ");
    opcao = scanner.nextInt();
    scanner.nextLine(); 

            
    switch (opcao) {
    case 1:
        cadastrarUsuario();
        break;
    case 2:
        cadastrarLivro();
        break;
    case 3:
        pesquisarLivros();
        break;
    case 4:
        emprestarLivro();
        break;
    case 5:
       devolverLivro();
        break;
    case 6:
        gerarRelatorio();
        break;
    case 7:
        System.out.println("Saindo...");
        break;
    default:
        System.out.println("Opcoo invalida! Tente novamente.");
            }
        } while (opcao != 7);
    }

    private void pesquisarLivros() {
        System.out.print("Digite o titulo do livro para pesquisa: ");
        String termo = scanner.nextLine();
    
        boolean encontrado = false;

        for (Livro livro : biblioteca.getLivros()) {
            if (livro.getTitulo().equalsIgnoreCase(termo)) {
                System.out.println("Livro encontrado:");
                System.out.println("Codigo: " + livro.getCodigo());
                System.out.println("Titulo: " + livro.getTitulo());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("Ano de Publicação: " + livro.getAnoPublicacao());
                System.out.println("Exemplares Disponíveis: " + livro.getExemplaresDisponiveis());
                encontrado = true;
            }
        }
    
        if (!encontrado) {
            System.out.println("Nenhum livro encontrado com o titulo \"" + termo + "\".");
        }
    }

    private void emprestarLivro() {
        System.out.println("Digite o nome do livro");
        scanner.nextLine();
    }


    private void devolverLivro() {
        System.out.println("Digite o nome do livro");
        scanner.nextLine();
    }

    private void cadastrarUsuario() {
        System.out.println("======= Cadastrar Usuario =======");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        Usuario novoUsuario = new Usuario(nome, telefone, endereco, email);
        biblioteca.cadastrarUsuario(novoUsuario);
        System.out.println("Usuário cadastrado com sucesso!");
    }

    private void cadastrarLivro() {
        System.out.println("======= Cadastrar Livro =======");
        System.out.print("Código: ");
        int codigo = scanner.nextInt();
        scanner.nextLine(); 
    
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
    
        System.out.print("Autor: ");
        String autor = scanner.nextLine();


    
        System.out.print("Ano de Publicação: ");
        int anoPublicacao = scanner.nextInt();
        scanner.nextLine(); 
        
        System.out.print("Número de Exemplares Disponíveis: ");
        int exemplaresDisponiveis = scanner.nextInt();
        scanner.nextLine(); 
    
        Livro novoLivro = new Livro(codigo, titulo, autor, anoPublicacao, exemplaresDisponiveis);
        biblioteca.cadastrarLivro(novoLivro);
        System.out.println("Livro cadastrado com sucesso!");
    }

    private void gerarRelatorio() {
        
        System.out.println("Gerando relatório... \n ...");
        
    }
    
}


