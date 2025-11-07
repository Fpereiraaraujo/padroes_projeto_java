package factory;

public abstract class UsuarioBiblioteca {
    protected String nome;

    public UsuarioBiblioteca(String nome) {
        this.nome = nome;
    }

    public abstract void exibirTipo();
}
