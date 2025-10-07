/*
 * QUESTÃO 4 - Sistema de Relatórios Extensível
 * 
 * PADRÃO UTILIZADO: Decorator
 * 
 * JUSTIFICATIVA:
 * O Decorator foi escolhido porque permite adicionar funcionalidades a objetos
 * de forma flexível e dinâmica, sem modificar o código existente. O relatório
 * básico permanece inalterado, e funcionalidades como estatísticas, gráficos
 * e exportação PDF podem ser adicionadas opcionalmente através de decoradores.
 * Isso permite composição progressiva de recursos e facilita manutenção.
 */

public class Main {
    public static void main(String[] args) {
        // Relatório básico
        System.out.println("1. RELATÓRIO BÁSICO:");
        System.out.println("=".repeat(50));
        Relatorio relatorio = new RelatorioBasico();
        System.out.println(relatorio.gerar());
        
        // Relatório com estatísticas
        System.out.println("\n2. RELATÓRIO COM ESTATÍSTICAS:");
        System.out.println("=".repeat(50));
        relatorio = new RelatorioBasico();
        relatorio = new DecoradorEstatisticas(relatorio);
        System.out.println(relatorio.gerar());
        
        // Relatório com estatísticas e gráficos
        System.out.println("\n3. RELATÓRIO COM ESTATÍSTICAS E GRÁFICOS:");
        System.out.println("=".repeat(50));
        relatorio = new RelatorioBasico();
        relatorio = new DecoradorEstatisticas(relatorio);
        relatorio = new DecoradorGraficos(relatorio);
        System.out.println(relatorio.gerar());
        
        // Relatório completo: estatísticas + gráficos + PDF
        System.out.println("\n4. RELATÓRIO COMPLETO (TODOS OS RECURSOS):");
        System.out.println("=".repeat(50));
        relatorio = new RelatorioBasico();
        relatorio = new DecoradorEstatisticas(relatorio);
        relatorio = new DecoradorGraficos(relatorio);
        relatorio = new DecoradorPDF(relatorio);
        System.out.println(relatorio.gerar());
    }
}
