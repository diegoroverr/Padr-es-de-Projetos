# Soluções - Padrões de Projeto em Java

Este documento apresenta as soluções implementadas para quatro questões sobre padrões de projeto, cada uma aplicando um padrão específico do catálogo GoF (Gang of Four).

## Questão 1: Sistema de Cálculo de Tarifas de Logística

**Padrão Utilizado:** Strategy

**Problema:** Uma empresa de logística precisa calcular tarifas para diferentes modalidades de transporte (terrestre, aéreo, marítimo), cada uma com regras próprias de cálculo.

**Solução:** O padrão Strategy encapsula cada algoritmo de cálculo em classes separadas que implementam uma interface comum (`CalculadoraTarifa`). A classe `ServicoLogistica` atua como contexto e pode trabalhar com qualquer modalidade de forma genérica, permitindo trocar o algoritmo em tempo de execução.

**Estrutura:**
- `CalculadoraTarifa` (interface Strategy)
- `TransporteTerrestre`, `TransporteAereo`, `TransporteMaritimo` (Concrete Strategies)
- `ServicoLogistica` (Context)

**Benefícios:**
- Facilita adição de novas modalidades sem modificar código existente
- Elimina condicionais complexos
- Cada algoritmo fica isolado e testável

---

## Questão 2: Plataforma de Pagamentos

**Padrão Utilizado:** Factory Method

**Problema:** Uma plataforma deve integrar diferentes meios de pagamento (cartão, boleto, PIX) e instanciar dinamicamente o processador correspondente sem que o código principal conheça detalhes de criação.

**Solução:** O padrão Factory Method define uma interface para criação de objetos (`FabricaPagamento`), mas delega às subclasses a decisão de qual classe instanciar. Cada meio de pagamento tem sua própria fábrica concreta que sabe criar o processador apropriado.

**Estrutura:**
- `ProcessadorPagamento` (interface Product)
- `ProcessadorCartaoCredito`, `ProcessadorBoleto`, `ProcessadorPix` (Concrete Products)
- `FabricaPagamento` (Creator abstrato)
- `FabricaCartaoCredito`, `FabricaBoleto`, `FabricaPix` (Concrete Creators)

**Benefícios:**
- Desacopla código cliente dos detalhes de instanciação
- Permite configuração dinâmica do meio de pagamento
- Facilita adição de novos meios de pagamento

---

## Questão 3: Sistema de Notícias com Inscrições

**Padrão Utilizado:** Observer

**Problema:** Um site de notícias precisa notificar automaticamente leitores inscritos em tópicos específicos quando novas notícias são publicadas, sem manter controle manual.

**Solução:** O padrão Observer estabelece uma dependência um-para-muitos entre tópicos (Subject) e leitores (Observers). Quando um tópico publica uma notícia, ele notifica automaticamente todos os leitores inscritos através de um mecanismo de callback.

**Estrutura:**
- `Leitor` (interface Observer)
- `LeitorConcreto` (Concrete Observer)
- `Topico` (interface Subject)
- `TopicoConcreto` (Concrete Subject)

**Benefícios:**
- Notificação automática sem acoplamento direto
- Suporta múltiplos tópicos e múltiplos leitores
- Permite inscrição/desinscrição dinâmica

---

## Questão 4: Sistema de Relatórios Extensível

**Padrão Utilizado:** Decorator

**Problema:** Um sistema de pedidos precisa gerar relatórios com funcionalidades opcionais (estatísticas, gráficos, exportação PDF) que podem ser adicionadas progressivamente sem alterar o código do relatório básico.

**Solução:** O padrão Decorator permite adicionar responsabilidades a objetos dinamicamente. Cada funcionalidade adicional é implementada como um decorador que envolve o relatório e adiciona seu comportamento específico, mantendo a interface comum.

**Estrutura:**
- `Relatorio` (interface Component)
- `RelatorioBasico` (Concrete Component)
- `RelatorioDecorator` (Decorator abstrato)
- `DecoradorEstatisticas`, `DecoradorGraficos`, `DecoradorPDF` (Concrete Decorators)

**Benefícios:**
- Funcionalidades opcionais e compostas dinamicamente
- Não modifica código existente (Open/Closed Principle)
- Permite combinações flexíveis de recursos

---

## Como Executar

Cada questão está em seu próprio diretório com todos os arquivos Java necessários:

```bash
# Questão 1
cd questao1
javac *.java
java Main

# Questão 2
cd questao2
javac *.java
java Main

# Questão 3
cd questao3
javac *.java
java Main

# Questão 4
cd questao4
javac *.java
java Main
```

## Observações

- Todas as implementações seguem princípios SOLID
- Código documentado com comentários explicativos
- Exemplos práticos de uso em cada classe Main
- Não há dependências externas, apenas Java padrão
