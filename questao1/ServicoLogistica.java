// Context - mantém referência para uma Strategy e delega o cálculo
public class ServicoLogistica {
    private CalculadoraTarifa calculadora;
    
    // Permite configurar a estratégia de cálculo dinamicamente
    public void setCalculadora(CalculadoraTarifa calculadora) {
        this.calculadora = calculadora;
    }
    
    // Método genérico que funciona com qualquer modalidade
    public double calcularCusto(double parametro) {
        if (calculadora == null) {
            throw new IllegalStateException("Calculadora não configurada");
        }
        return calculadora.calcularTarifa(parametro);
    }
}
