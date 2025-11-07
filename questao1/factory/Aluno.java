package factory;

public class Aluno extends UsuarioBiblioteca {
    public Aluno(String nome) {
        super(nome);
    }

    @Override
    public void exibirTipo() {
        System.out.println("Usuário do tipo Aluno: " + nome);
    }
}
