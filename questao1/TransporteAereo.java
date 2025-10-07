// Concrete Strategy - implementa cálculo baseado em peso (kg)
public class TransporteAereo implements CalculadoraTarifa {
    private static final double TARIFA_POR_KG = 8.0;
    private static final double TAXA_BASE = 50.0;
    
    @Override
    public double calcularTarifa(double pesoKg) {
        // Fórmula: taxa base + (peso * tarifa por kg)
        // Transporte aéreo tem custo mais alto devido à complexidade logística
        return TAXA_BASE + (pesoKg * TARIFA_POR_KG);
    }
}
