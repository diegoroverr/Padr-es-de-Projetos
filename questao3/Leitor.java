// Observer - interface para objetos que devem ser notificados
public interface Leitor {
    void atualizar(String topico, String noticia);
    String obterNome();
}
