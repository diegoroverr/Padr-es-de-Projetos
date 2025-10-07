// Concrete Decorator - adiciona funcionalidade de exportação PDF
public class DecoradorPDF extends RelatorioDecorator {
    
    public DecoradorPDF(Relatorio relatorio) {
        super(relatorio);
    }
    
    @Override
    public String gerar() {
        String relatorioOriginal = super.gerar();
        return relatorioOriginal + adicionarExportacaoPDF();
    }
    
    private String adicionarExportacaoPDF() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- EXPORTAÇÃO PDF ---\n");
        sb.append("Arquivo gerado: relatorio_vendas_2025.pdf\n");
        sb.append("Formato: A4\n");
        sb.append("Páginas: 1\n");
        sb.append("Status: Pronto para download\n");
        return sb.toString();
    }
}
