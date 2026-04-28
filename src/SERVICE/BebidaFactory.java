/**
 * FACTORY — A fábrica de bebidas.
 *
 * O padrão Factory (Fábrica) resolve um problema simples:
 * quem precisa criar uma bebida não precisa saber COMO ela é criada.
 *
 * Sem factory, o Cadastrar.java faria assim:
 *   new Vinho(nome, regiao, quantidade, preco, teor, tipo, historia)
 *
 * Com factory, fica assim:
 *   BebidaFactory.criarVinho(nome, regiao, quantidade, preco, teor, tipo, historia)
 *
 * A diferença parece pequena agora, mas se amanhã o construtor de Vinho
 * mudar (ganhar um campo novo, por exemplo), você corrige só aqui
 * na factory — e não em todo lugar que cria um Vinho.
 *
 * Pense numa fábrica de carros: você pede "quero um Gol vermelho"
 * e a fábrica se vira para montar. Você não precisa saber soldar.
 */
package SERVICE;

import MODEL.*;         // importa Bebida, Vinho, Espumante, Uisque
import UTIL.AdegaException; // nosso erro personalizado

public class BebidaFactory {

    // ─────────────────────────────────────────────
    // CONSTRUTOR PRIVADO
    // Impede que alguém faça: new BebidaFactory()
    // Faz sentido porque essa classe não guarda estado —
    // todos os métodos são estáticos (pertencem à classe, não a instâncias).
    // É como uma caixa de ferramentas: você usa as ferramentas,
    // não cria uma instância da caixa.
    // ─────────────────────────────────────────────

    private BebidaFactory() {}

    // ─────────────────────────────────────────────
    // ENUM: TipoBebida
    //
    // Um enum é uma lista fechada de valores válidos.
    // Em vez de trabalhar com Strings soltas como "vinho" ou "VINHO"
    // (que podem vir escritas de mil formas diferentes e causar bugs),
    // usamos um tipo seguro: TipoBebida.VINHO, TipoBebida.ESPUMANTE, etc.
    //
    // Cada valor do enum carrega uma descrição legível ("Vinho", "Espumante")
    // usada para exibir na tela.
    // ─────────────────────────────────────────────

    public enum TipoBebida {

        VINHO("Vinho"),       // TipoBebida.VINHO → descrição "Vinho"
        ESPUMANTE("Espumante"),
        UISQUE("Uísque");

        // Cada constante do enum guarda sua própria descrição.
        // "final" porque a descrição nunca muda após ser atribuída.
        private final String descricao;

        // Construtor do enum — chamado automaticamente para cada constante.
        // VINHO("Vinho") chama este construtor passando "Vinho" como argumento.
        TipoBebida(String descricao) {
            this.descricao = descricao;
        }

        // Getter simples — permite ler a descrição de fora.
        // Ex: TipoBebida.VINHO.getDescricao() retorna "Vinho"
        public String getDescricao() {
            return descricao;
        }

        // ─────────────────────────────────────────
        // CONVERSOR: String → TipoBebida
        //
        // Recebe o que o usuário digitou ("vinho", "VINHO", " Vinho ")
        // e tenta converter para o enum correspondente.
        //
        // trim()       → remove espaços nas bordas: " vinho " → "vinho"
        // toUpperCase() → converte para maiúsculas: "vinho" → "VINHO"
        // valueOf()    → converte "VINHO" para TipoBebida.VINHO
        //
        // Se o texto não corresponder a nenhuma constante,
        // valueOf() lança IllegalArgumentException, que capturamos
        // e transformamos no nosso erro personalizado AdegaException.
        // ─────────────────────────────────────────

        public static TipoBebida fromString(String tipo) {
            try {
                return TipoBebida.valueOf(tipo.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                // IllegalArgumentException = o texto não existe no enum.
                // Transformamos em AdegaException para o Controller
                // capturar e mostrar uma mensagem amigável ao usuário.
                throw new AdegaException("Tipo de bebida inválido: " + tipo);
            }
        }
    }

    // ─────────────────────────────────────────────
    // MÉTODOS DE CRIAÇÃO
    //
    // Cada método é responsável por criar um tipo específico de bebida.
    // Todos retornam o tipo BASE "Bebida" — não "Vinho", não "Espumante".
    //
    // Por que retornar Bebida e não Vinho?
    // Porque quem chama não precisa saber o tipo específico.
    // Quer só uma Bebida para adicionar na lista. Isso é polimorfismo:
    // a lista aceita qualquer coisa que seja uma Bebida.
    //
    // "static" porque não precisamos de uma instância da fábrica para usar.
    // Chamamos direto: BebidaFactory.criarVinho(...)
    // ─────────────────────────────────────────────

    /**
     * Cria um Vinho com todos os seus dados.
     * O tipo aqui é "tinto", "branco" ou "rosé".
     */
    public static Bebida criarVinho(
            String nome,
            String regiao,
            int    quantidade,
            double preco,
            double teor,
            String tipo,      // ex: "tinto", "branco", "rosé"
            String historia) {

        // Delega a criação real para o construtor de Vinho.
        // A factory só centraliza essa chamada em um lugar.
        return new Vinho(nome, regiao, quantidade, preco, teor, tipo, historia);
    }

    /**
     * Cria um Espumante com todos os seus dados.
     * A classificação aqui é "brut", "demi-sec" ou "extra-dry".
     */
    public static Bebida criarEspumante(
            String nome,
            String regiao,
            int    quantidade,
            double preco,
            double teor,
            String classificacao, // ex: "brut", "demi-sec", "extra-dry"
            String historia) {

        return new Espumante(nome, regiao, quantidade, preco, teor, classificacao, historia);
    }

    /**
     * Cria um Uísque com todos os seus dados.
     * Único tipo que recebe "idade" — atributo exclusivo do Uísque.
     * O tipo aqui é "single malt", "blended", "bourbon", etc.
     */
    public static Bebida criarUisque(
            String nome,
            String regiao,
            int    quantidade,
            double preco,
            double teor,
            String tipo,   // ex: "single malt", "blended", "bourbon"
            int    idade,  // anos de envelhecimento — só faz sentido para uísque
            String historia) {

        return new Uisque(nome, regiao, quantidade, preco, teor, tipo, idade, historia);
    }
}