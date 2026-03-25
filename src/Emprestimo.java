import java.util.Date;


public class Emprestimo {
    private ItemEmprestavel itemEmprestavel;
    private Usuario usuario;
    private Date dataEmprestimo;
    private Date dataDevolucaoPrevista;

    public Emprestimo(ItemEmprestavel itemEmprestavel, Usuario usuario, Date dataEmprestimo, Date dataDevolucaoPrevista) {
        this.itemEmprestavel = itemEmprestavel;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public ItemEmprestavel getItemEmprestavel() {
        return itemEmprestavel;
    }

    public void setItemEmprestavel(ItemEmprestavel itemEmprestavel) {
        this.itemEmprestavel = itemEmprestavel;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Date getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(Date dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public Date getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public void setDataDevolucaoPrevista(Date dataDevolucaoPrevista) {
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }
}
