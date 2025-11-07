package strategy;

public class MainStrategy {
    public static void main(String[] args) {
        CalculadoraMulta calculadora = new CalculadoraMulta();

        calculadora.setEstrategia(new MultaAluno());
        System.out.println("Multa para aluno: R$" + calculadora.calcular(4));

        calculadora.setEstrategia(new MultaProfessor());
        System.out.println("Multa para professor: R$" + calculadora.calcular(4));
    }
}
