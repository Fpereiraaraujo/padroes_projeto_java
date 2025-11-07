package factory;

public class AlunoFactory extends UsuarioFactory {
    @Override
    public UsuarioBiblioteca criarUsuario(String nome) {
        return new Aluno(nome);
    }
}
