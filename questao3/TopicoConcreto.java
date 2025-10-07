import java.util.ArrayList;
import java.util.List;

// Concrete Subject - mantém lista de observers e os notifica
public class TopicoConcreto implements Topico {
    private String nome;
    private List<Leitor> leitores;
    
    public TopicoConcreto(String nome) {
        this.nome = nome;
        this.leitores = new ArrayList<>();
    }
    
    @Override
    public void inscrever(Leitor leitor) {
        if (!leitores.contains(leitor)) {
            leitores.add(leitor);
            System.out.println(leitor.obterNome() + " inscrito em '" + nome + "'");
        }
    }
    
    @Override
    public void desinscrever(Leitor leitor) {
        if (leitores.remove(leitor)) {
            System.out.println(leitor.obterNome() + " desinscrito de '" + nome + "'");
        }
    }
    
    @Override
    public void notificar(String noticia) {
        // Notifica automaticamente todos os leitores inscritos
        for (Leitor leitor : leitores) {
            leitor.atualizar(nome, noticia);
        }
    }
    
    public String obterNome() {
        return nome;
    }
    
    // Método auxiliar para publicar notícia
    public void publicarNoticia(String noticia) {
        System.out.println("\n>>> Publicando em '" + nome + "': " + noticia);
        notificar(noticia);
    }
}
