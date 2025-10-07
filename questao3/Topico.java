// Subject - interface para gerenciar observers
public interface Topico {
    void inscrever(Leitor leitor);
    void desinscrever(Leitor leitor);
    void notificar(String noticia);
}
