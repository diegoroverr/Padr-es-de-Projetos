/*
 * QUESTÃO 1 - Sistema de Cálculo de Tarifas
 * 
 * PADRÃO UTILIZADO: Strategy
 * 
 * JUSTIFICATIVA:
 * O padrão Strategy foi escolhido porque permite encapsular diferentes algoritmos
 * de cálculo (terrestre, aéreo, marítimo) em classes separadas, tornando-os
 * intercambiáveis. O cliente (ServicoLogistica) pode trabalhar com qualquer
 * modalidade de forma genérica, sem conhecer os detalhes de implementação.
 * Isso facilita manutenção e adição de novas modalidades sem modificar código existente.
 */

public class Main {
    public static void main(String[] args) {
        ServicoLogistica servico = new ServicoLogistica();
        
        // Transporte terrestre - 100 km
        servico.setCalculadora(new TransporteTerrestre());
        System.out.println("Transporte Terrestre (100 km): R$ " + 
            String.format("%.2f", servico.calcularCusto(100)));
        
        // Transporte aéreo - 25 kg
        servico.setCalculadora(new TransporteAereo());
        System.out.println("Transporte Aéreo (25 kg): R$ " + 
            String.format("%.2f", servico.calcularCusto(25)));
        
        // Transporte marítimo - 10 m³
        servico.setCalculadora(new TransporteMaritimo());
        System.out.println("Transporte Marítimo (10 m³): R$ " + 
            String.format("%.2f", servico.calcularCusto(10)));
    }
}
