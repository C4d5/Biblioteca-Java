public class Livro implements ItemEmprestavel {
    private int codigo;
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private int exemplaresDisponiveis;

    public Livro(int codigo, String titulo, String autor, int anoPublicacao, int exemplaresDisponiveis) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.exemplaresDisponiveis = exemplaresDisponiveis;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public int getExemplaresDisponiveis() {
        return exemplaresDisponiveis;
    }

    public void setExemplaresDisponiveis(int exemplaresDisponiveis) {
        this.exemplaresDisponiveis = exemplaresDisponiveis;
    }

    @Override
    public boolean isDisponivel() {
        return exemplaresDisponiveis > 0;
    }

    @Override
    public void emprestar() {
        if (isDisponivel()) {
            exemplaresDisponiveis--;
            System.out.println("Livro emprestado: " + titulo);
        } else {
            System.out.println("Este livro não está disponível para empréstimo.");
        }
    }

    @Override
    public void devolver() {
        exemplaresDisponiveis++;
        System.out.println("Livro devolvido: " + titulo);
    }
}