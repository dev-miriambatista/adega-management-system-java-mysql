/**
 * SERVICE — A cozinha do sistema.
 *
 * O Service é responsável por toda a lógica de negócio:
 * carregar dados, filtrar, calcular, buscar.
 *
 * Ele não sabe nada sobre tela (não usa System.out.println)
 * e não é chamado diretamente pelo usuário — só pelo Controller.
 *
 * Pense assim:
 *   Controller = gerente (decide o que fazer)
 *   Service    = cozinha (sabe como fazer)
 *   View       = garçom (apresenta o resultado)
 */
package SERVICE;

import MODEL.*;      // Bebida, Vinho, Espumante, Uisque
import UTIL.Conexao; // verifica e abre conexão com o banco

import java.sql.*;          // Connection, PreparedStatement, ResultSet
import java.util.ArrayList;
import java.util.List;

public class BebidaService {

    // ─────────────────────────────────────────────
    // ATRIBUTO PRINCIPAL: o cache em memória
    //
    // Em vez de ir ao banco a cada consulta (lento),
    // o service mantém uma cópia da lista na memória.
    // Quando os dados mudam (cadastro, remoção, edição),
    // sincronizar() é chamado para recarregar essa lista.
    //
    // "final" = a referência ao ArrayList nunca muda,
    // mas o conteúdo dentro dele pode mudar livremente.
    // ─────────────────────────────────────────────

    private final List<Bebida> bebidas = new ArrayList<>();

    // ─────────────────────────────────────────────
    // INICIALIZAR
    // Chamado uma única vez pelo Controller ao iniciar o sistema.
    // Decide de onde carregar os dados:
    //   → banco disponível: carrega do MySQL
    //   → banco indisponível: carrega dados de teste (DadosTeste)
    //
    // O try/catch aqui é uma proteção extra: se carregarDoBanco()
    // falhar por qualquer motivo inesperado, o sistema não trava —
    // cai no DadosTeste e continua funcionando.
    // ─────────────────────────────────────────────

    public void inicializar() {
        try {
            if (Conexao.configurado()) {
                carregarDoBanco(); // banco online → dados reais
            } else {
                DadosTeste.carregar(bebidas); // banco offline → dados de exemplo
            }
        } catch (Exception e) {
            // Se carregarDoBanco() falhou, avisa e usa dados de teste como fallback.
            // Fallback = plano B automático, evita que o programa trave.
            System.out.println("Erro ao inicializar: " + e.getMessage());
            DadosTeste.carregar(bebidas);
        }
    }

    // ─────────────────────────────────────────────
    // GETTER DA LISTA
    // Retorna a lista de bebidas em memória.
    // O Controller passa essa lista para os serviços
    // que precisam dela (Buscar, Remover, Editar...).
    // ─────────────────────────────────────────────

    public List<Bebida> getBebidas() {
        return bebidas;
    }

    // ─────────────────────────────────────────────
    // CARREGAR DO BANCO
    // "private" porque só este service sabe quando chamar.
    // É aqui que acontece a "tradução" entre banco e Java:
    // cada linha da tabela "bebida" vira um objeto Java.
    //
    // try-with-resources: os objetos Connection, PreparedStatement
    // e ResultSet são fechados automaticamente ao sair do bloco,
    // mesmo se ocorrer uma exceção. Equivale a chamar .close()
    // no finally, mas mais limpo e seguro.
    // ─────────────────────────────────────────────

    private void carregarDoBanco() {

        bebidas.clear(); // limpa a lista antes de recarregar, evita duplicatas

        String sql = "SELECT * FROM bebida"; // busca todos os registros

        try (Connection conn        = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs           = stmt.executeQuery()) {
            //                        ^ executa o SELECT e devolve as linhas

            // rs.next() avança para a próxima linha do resultado.
            // Retorna false quando não há mais linhas — o loop para.
            while (rs.next()) {

                String tipo = rs.getString("tipo"); // lê a coluna "tipo": "VINHO", "ESPUMANTE" ou "UISQUE"
                Bebida bebida; // declarada aqui fora do switch para ser acessível depois dele

                // Cada case lê as colunas do banco e constrói
                // o objeto Java correspondente ao tipo.
                // toUpperCase() garante que "vinho", "Vinho" e "VINHO"
                // funcionem da mesma forma.
                switch (tipo.toUpperCase()) {

                    case "VINHO":
                        bebida = new Vinho(
                            rs.getString("nome"),
                            rs.getString("regiao"),
                            rs.getInt("quantidade_estoque"),
                            rs.getDouble("preco"),
                            rs.getDouble("teor_alcoolico"),
                            rs.getString("subtipo"),  // ex: "tinto", "branco", "rosé"
                            rs.getString("historia")
                        );
                        break;

                    case "ESPUMANTE":
                        bebida = new Espumante(
                            rs.getString("nome"),
                            rs.getString("regiao"),
                            rs.getInt("quantidade_estoque"),
                            rs.getDouble("preco"),
                            rs.getDouble("teor_alcoolico"),
                            rs.getString("subtipo"),  // ex: "brut", "demi-sec", "extra-dry"
                            rs.getString("historia")
                        );
                        break;

                    case "UISQUE":
                        bebida = new Uisque(
                            rs.getString("nome"),
                            rs.getString("regiao"),
                            rs.getInt("quantidade_estoque"),
                            rs.getDouble("preco"),
                            rs.getDouble("teor_alcoolico"),
                            rs.getString("subtipo"),  // ex: "single malt", "blended", "bourbon"
                            rs.getInt("idade"),       // único tipo que tem campo de idade
                            rs.getString("historia")
                        );
                        break;

                    default:
                        // Se o banco tiver um tipo que o sistema não conhece,
                        // lança exceção imediatamente — melhor falhar rápido
                        // do que continuar com dado corrompido.
                        throw new RuntimeException("Tipo inválido: " + tipo);
                }

                // Após criar o objeto, define o ID vindo do banco.
                // O ID não vai no construtor porque ele vem do banco (AUTO_INCREMENT),
                // não é informado pelo usuário na criação.
                bebida.setId(rs.getInt("id"));

                bebidas.add(bebida); // adiciona à lista em memória
            }

        } catch (Exception e) {
            // Relança a exceção com mais contexto para o Controller tratar.
            // O segundo argumento (e) preserva a causa original —
            // útil para debug: você vê o erro completo, não só a mensagem.
            throw new RuntimeException("Erro ao sincronizar com o banco: " + e.getMessage(), e);
        }
    }

    // ─────────────────────────────────────────────
    // SINCRONIZAR
    // Chamado pelo Controller sempre que os dados mudam:
    // após cadastrar, remover ou editar uma bebida.
    //
    // Por que recarregar tudo em vez de só adicionar/remover um item?
    // Porque o banco é a fonte da verdade. Recarregar garante que
    // a lista em memória está idêntica ao banco — sem inconsistências.
    // ─────────────────────────────────────────────

    public void sincronizar() {
        if (Conexao.configurado()) {
            carregarDoBanco(); // recarrega tudo do banco
        }
        // Se o banco não está disponível, não faz nada —
        // a lista em memória já reflete as operações feitas localmente.
    }

    // ─────────────────────────────────────────────
    // FILTRAR POR CATEGORIA
    // Retorna uma sublista contendo só o tipo pedido.
    //
    // categoria == null → retorna todas (relatório geral)
    // categoria == "Vinho" → retorna só vinhos
    //
    // new ArrayList<>(bebidas) cria uma CÓPIA da lista completa.
    // Importante: se retornássemos a lista original, quem recebesse
    // poderia modificá-la acidentalmente.
    //
    // equalsIgnoreCase: "Vinho", "vinho" e "VINHO" são tratados igual.
    // ─────────────────────────────────────────────

    public List<Bebida> filtrarPorCategoria(String categoria) {
        if (categoria == null) return new ArrayList<>(bebidas); // cópia de tudo
        List<Bebida> lista = new ArrayList<>();
        for (Bebida b : bebidas) {
            if (b.getCategoria().equalsIgnoreCase(categoria)) lista.add(b);
        }
        return lista;
    }

    // ─────────────────────────────────────────────
    // CALCULAR VALOR TOTAL
    // Soma preço × quantidade de cada bebida no estoque.
    // Retorna um double — o Controller passa para a VIEW exibir.
    // ─────────────────────────────────────────────

    public double calcularValorTotal() {
        double total = 0;
        for (Bebida b : bebidas) {
            total += b.getPreco() * b.getQuantidade(); // valor daquela bebida no estoque
        }
        return total;
    }

    // ─────────────────────────────────────────────
    // BUSCAR MAIS CARA
    // Percorre a lista guardando sempre a bebida com maior preço.
    // Começa assumindo que a primeira é a mais cara,
    // depois compara com cada uma das outras.
    //
    // Retorna null se a lista estiver vazia — o Controller
    // ou a VIEW devem verificar isso antes de usar o resultado.
    // ─────────────────────────────────────────────

    public Bebida buscarMaisCara() {
        if (bebidas.isEmpty()) return null;

        Bebida maisCara = bebidas.get(0); // hipótese inicial: a primeira é a mais cara

        for (Bebida b : bebidas) {
            if (b.getPreco() > maisCara.getPreco()) {
                maisCara = b; // encontrou uma mais cara — atualiza
            }
        }
        return maisCara;
    }

    // ─────────────────────────────────────────────
    // BUSCAR MAIS FORTES
    // Retorna todas as bebidas com teor alcoólico >= 40%.
    // Esse limite (40) é uma regra de negócio:
    // bebidas "fortes" no contexto desta adega são as acima de 40%.
    // Uísques quase sempre entram aqui; vinhos e espumantes raramente.
    // ─────────────────────────────────────────────

    public List<Bebida> buscarMaisFortes() {
        List<Bebida> fortes = new ArrayList<>();
        for (Bebida b : bebidas) {
            if (b.getTeor() >= 40) fortes.add(b); // 40% é o critério de "forte"
        }
        return fortes;
    }
}