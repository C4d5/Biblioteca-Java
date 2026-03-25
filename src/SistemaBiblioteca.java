public class SistemaBiblioteca {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        App menu = new App(biblioteca);
        menu.exibirMenu();
    }
}