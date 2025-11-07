package observer;

public class MainObserver {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Usuario usuario1 = new Usuario("Alice");
        Usuario usuario2 = new Usuario("Carlos");

        biblioteca.adicionarObservador(usuario1);
        biblioteca.adicionarObservador(usuario2);

        biblioteca.livroDisponivel("O Senhor dos Anéis");
    }
}
