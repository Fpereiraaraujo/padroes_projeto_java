package strategy;

public class MultaProfessor implements EstrategiaMulta {
    @Override
    public double calcularMulta(int diasAtraso) {
        return diasAtraso * 0.5; // R$0,50 por dia
    }
}
