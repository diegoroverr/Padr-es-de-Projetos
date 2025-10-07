/*
 * QUESTÃO 3 - Sistema de Notícias com Inscrições
 * 
 * PADRÃO UTILIZADO: Observer
 * 
 * JUSTIFICATIVA:
 * O Observer foi escolhido porque estabelece uma dependência um-para-muitos entre
 * objetos (tópicos e leitores). Quando um tópico publica uma notícia, todos os
 * leitores inscritos são notificados automaticamente, sem que o sistema precise
 * manter controle manual. Isso permite adicionar/remover leitores dinamicamente
 * e suporta múltiplos tópicos independentes, cada um com seus próprios inscritos.
 */

public class Main {
    public static void main(String[] args) {
        // Criar tópicos
        TopicoConcreto politica = new TopicoConcreto("Política");
        TopicoConcreto esportes = new TopicoConcreto("Esportes");
        TopicoConcreto tecnologia = new TopicoConcreto("Tecnologia");
        
        // Criar leitores
        Leitor joao = new LeitorConcreto("João");
        Leitor maria = new LeitorConcreto("Maria");
        Leitor pedro = new LeitorConcreto("Pedro");
        
        System.out.println("=== INSCRIÇÕES ===");
        // João se interessa por política e tecnologia
        politica.inscrever(joao);
        tecnologia.inscrever(joao);
        
        // Maria se interessa por esportes e tecnologia
        esportes.inscrever(maria);
        tecnologia.inscrever(maria);
        
        // Pedro se interessa apenas por política
        politica.inscrever(pedro);
        
        // Publicar notícias - observers são notificados automaticamente
        politica.publicarNoticia("Congresso aprova nova reforma");
        esportes.publicarNoticia("Brasil vence Copa do Mundo");
        tecnologia.publicarNoticia("Nova versão do Java lançada");
        
        System.out.println("\n=== DESINSCRIÇÃO ===");
        // João não quer mais receber notícias de política
        politica.desinscrever(joao);
        
        politica.publicarNoticia("Eleições marcadas para novembro");
    }
}
