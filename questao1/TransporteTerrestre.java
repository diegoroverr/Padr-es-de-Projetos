// Concrete Strategy - implementa cálculo baseado em distância (km)
public class TransporteTerrestre implements CalculadoraTarifa {
    private static final double TARIFA_POR_KM = 2.5;
    private static final double TAXA_BASE = 10.0;
    
    @Override
    public double calcularTarifa(double distanciaKm) {
        // Fórmula: taxa base + (distância * tarifa por km)
        return TAXA_BASE + (distanciaKm * TARIFA_POR_KM);
    }
}
