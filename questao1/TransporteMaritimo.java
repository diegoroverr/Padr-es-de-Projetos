// Concrete Strategy - implementa cálculo baseado em volume (m³)
public class TransporteMaritimo implements CalculadoraTarifa {
    private static final double TARIFA_POR_M3 = 15.0;
    private static final double TAXA_BASE = 100.0;
    
    @Override
    public double calcularTarifa(double volumeM3) {
        // Fórmula: taxa base + (volume * tarifa por m³)
        // Marítimo considera volume devido à capacidade de containers
        return TAXA_BASE + (volumeM3 * TARIFA_POR_M3);
    }
}
