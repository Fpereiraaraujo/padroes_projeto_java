package factory;

public class ProfessorFactory extends UsuarioFactory {
    @Override
    public UsuarioBiblioteca criarUsuario(String nome) {
        return new Professor(nome);
    }
}
