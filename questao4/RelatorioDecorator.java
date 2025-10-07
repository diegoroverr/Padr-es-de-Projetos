// Decorator - classe base para decoradores que adicionam funcionalidades
public abstract class RelatorioDecorator implements Relatorio {
    protected Relatorio relatorioDecorado;
    
    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorioDecorado = relatorio;
    }
    
    @Override
    public String gerar() {
        return relatorioDecorado.gerar();
    }
}
