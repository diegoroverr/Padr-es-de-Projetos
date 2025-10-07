// Concrete Observer - implementação de um leitor específico
public class LeitorConcreto implements Leitor {
    private String nome;
    
    public LeitorConcreto(String nome) {
        this.nome = nome;
    }
    
    @Override
    public void atualizar(String topico, String noticia) {
        // Recebe notificação automática quando nova notícia é publicada
        System.out.println("[" + nome + "] Nova notícia em '" + topico + "': " + noticia);
    }
    
    @Override
    public String obterNome() {
        return nome;
    }
}
