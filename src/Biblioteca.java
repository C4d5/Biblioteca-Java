import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimos;

    public Biblioteca() {
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
        emprestimos = new ArrayList<>();
    }

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void emprestarLivro(Livro livro, Usuario usuario) {
        boolean encontrado = false;

        for (Livro l : livros) {
            if (l.getCodigo() == livro.getCodigo()) {
                encontrado = true;
                if (l.isDisponivel()) {
                    l.emprestar();
                    emprestimos.add(new Emprestimo(l, usuario, new Date(), null));
                    System.out.println("Livro emprestado com sucesso!");
                } else {
                    System.out.println("Este livro não está disponível para empréstimo.");
                }
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Livro não encontrado na biblioteca.");
        }
    }

    public void devolverLivro(Emprestimo emprestimo) {
        ItemEmprestavel itemEmprestavel = emprestimo.getItemEmprestavel();
        itemEmprestavel.devolver();
        emprestimos.remove(emprestimo);
    }

    public List<Livro> getLivros() {
        return livros;
    }
}