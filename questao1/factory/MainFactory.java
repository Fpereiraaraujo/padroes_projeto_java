package factory;

public class MainFactory {
    public static void main(String[] args) {
        UsuarioFactory factoryAluno = new AlunoFactory();
        UsuarioFactory factoryProfessor = new ProfessorFactory();

        UsuarioBiblioteca u1 = factoryAluno.criarUsuario("João");
        UsuarioBiblioteca u2 = factoryProfessor.criarUsuario("Mariana");

        u1.exibirTipo();
        u2.exibirTipo();
    }
}
