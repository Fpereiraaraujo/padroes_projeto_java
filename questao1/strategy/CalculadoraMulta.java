package strategy;

public class CalculadoraMulta {
    private EstrategiaMulta estrategia;

    public void setEstrategia(EstrategiaMulta estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(int diasAtraso) {
        if (estrategia == null) {
            throw new IllegalStateException("Estratégia de multa não definida.");
        }
        return estrategia.calcularMulta(diasAtraso);
    }
}
