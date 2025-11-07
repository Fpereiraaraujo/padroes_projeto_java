package factory;

public class Professor extends UsuarioBiblioteca {
    public Professor(String nome) {
        super(nome);
    }

    @Override
    public void exibirTipo() {
        System.out.println("Usuário do tipo Professor: " + nome);
    }
}
