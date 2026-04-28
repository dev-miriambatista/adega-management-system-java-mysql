/**
 * CONTROLLER — O gerente do sistema.
 *
 * Ele não faz nada com as mãos: não imprime, não lê teclado,
 * não acessa banco. Só coordena quem faz cada coisa.
 *
 * Regra de ouro do MVC:
 *   VIEW  → mostra coisas na tela e lê o teclado
 *   SERVICE → executa a lógica de negócio
 *   CONTROLLER → decide quem chamar, em que ordem
 */
package CONTROLLER;

import MODEL.Bebida;
import SERVICE.*;   // importa todos os serviços de uma vez (Cadastrar, Buscar, etc.)
import VIEW.*;      // importa todas as views de uma vez
import UTIL.AdegaException; // nosso erro personalizado
import UTIL.Conexao;        // verifica se o banco está disponível
import java.util.List;

public class AdegaController {

    // ─────────────────────────────────────────────
    // ATRIBUTOS
    // "final" significa que essas referências nunca
    // vão apontar para outro objeto depois de criadas.
    // É uma garantia: service e view não mudam.
    // ─────────────────────────────────────────────

    private final BebidaService service; // camada de lógica e dados
    private final AdegaView view;        // camada de interface com o usuário

    // ─────────────────────────────────────────────
    // CONSTRUTOR
    // Chamado quando a MAIN faz: new AdegaController()
    // Aqui o controller "contrata" seus dois funcionários:
    // o service (cozinha) e a view (garçom).
    // ─────────────────────────────────────────────

    public AdegaController() {
        this.service = new BebidaService(); // cria a camada de lógica
        this.view    = new AdegaView();     // cria a camada de interface
    }

    // ─────────────────────────────────────────────
    // MÉTODO PRINCIPAL
    // É o primeiro método chamado após o construtor.
    // Contém o ciclo de vida inteiro do programa:
    // inicializar → mostrar menu → processar escolha → repetir → encerrar
    // ─────────────────────────────────────────────

    public void iniciar() {

        try {

            // 1. Prepara os dados (carrega do banco ou usa dados de teste)
            service.inicializar();

            // 2. Informa o usuário se está conectado ao banco ou não
            if (Conexao.configurado()) {
                view.exibirMensagemSucesso("Conectado ao MySQL com sucesso!");
            } else {
                view.exibirMensagemAviso("MySQL indisponível. Rodando com dados de demonstração.");
            }

            int opcao; // variável que guarda o número que o usuário digitou

            // 3. LOOP PRINCIPAL — repete enquanto o usuário não digitar 0
            //    do/while garante que o menu aparece pelo menos uma vez
            //    antes de verificar a condição de saída
            do {
                opcao = view.exibirMenuPrincipal(); // VIEW mostra o menu e devolve o número escolhido
                processarOpcao(opcao);              // CONTROLLER decide o que fazer com esse número
            } while (opcao != 0); // para quando o usuário escolher "Sair"

            view.exibirMensagemAviso("Saindo... Até logo!"); // mensagem de despedida

        } finally {
            // "finally" executa SEMPRE — mesmo se der uma exceção inesperada.
            // Fecha o Scanner (leitor de teclado) para liberar o recurso.
            // É como apagar a luz ao sair: boa prática, evita vazamento de recurso.
            view.getScanner().close();
        }
    }

    // ─────────────────────────────────────────────
    // DESPACHANTE DE OPÇÕES
    // Recebe o número digitado e chama o serviço certo.
    // "private" porque só o próprio controller usa esse método.
    //
    // Perceba o padrão em cada case:
    //   → passa view.getScanner() quando precisa ler algo do usuário
    //   → passa service.getBebidas() quando precisa da lista atual
    //   → chama service.sincronizar() depois de operações que alteram dados
    //     (cadastrar, remover, editar) para atualizar a lista em memória
    // ─────────────────────────────────────────────

    private void processarOpcao(int opcao) {

        try {
            switch (opcao) {

                case 1:
                    // Chama o serviço de cadastro passando o leitor de teclado.
                    // Depois sincroniza: recarrega a lista do banco para refletir o novo item.
                    Cadastrar.cadastrar(view.getScanner());
                    service.sincronizar();
                    break;

                case 2:
                    // Sub-menu de listagem (vinhos, espumantes, uísques ou geral).
                    // A lógica está separada em menuListar() para não poluir este switch.
                    menuListar();
                    break;

                case 3:
                    // Sub-menu de servir bebidas (dá baixa no estoque).
                    menuServir();
                    break;

                case 4:
                    // Remove uma bebida. Recebe a lista atual para o usuário escolher qual.
                    // Sincroniza depois para refletir a remoção.
                    Remover.remover(view.getScanner(), service.getBebidas());
                    service.sincronizar();
                    break;

                case 5:
                    // Busca por nome. Não altera dados, então não precisa sincronizar.
                    Buscar.buscar(view.getScanner(), service.getBebidas());
                    break;

                case 6:
                    // Calcula o valor total do estoque e pede à VIEW para exibir.
                    // O controller não formata nem imprime — só passa o resultado.
                    view.exibirValorTotal(service.calcularValorTotal());
                    break;

                case 7:
                    // Busca a bebida mais cara e pede à VIEW para exibir.
                    view.exibirBebidaMaisCara(service.buscarMaisCara());
                    break;

                case 8:
                    // Simula um jantar com sugestão de harmonização.
                    Jantar.simularJantar(view.getScanner(), service.getBebidas());
                    break;

                case 9:
                    // Edita uma bebida existente.
                    // Sincroniza depois para refletir a alteração.
                    Editar.editar(view.getScanner(), service.getBebidas());
                    service.sincronizar();
                    break;

                case 10:
                    // Lista bebidas com teor acima de 40%.
                    // buscarMaisFortes() retorna uma lista filtrada;
                    // listarBebidas() exibe com o título passado.
                    view.listarBebidas("BEBIDAS MAIS FORTES", service.buscarMaisFortes());
                    break;

                case 11:
                    // Conta a história de uma bebida específica.
                    Historia.contaHistoria(view.getScanner(), service.getBebidas());
                    break;

                case 12:
                    // Exibe receitas de pratos harmonizados.
                    // Não precisa da lista de bebidas, só do leitor de teclado.
                    Receitas.contaReceita(view.getScanner());
                    break;

                case 0:
                    // Usuário escolheu sair. Não faz nada aqui —
                    // o loop do/while vai parar porque opcao == 0.
                    break;

                default:
                    // Qualquer número fora de 0–12 cai aqui.
                    view.exibirMensagemErro("Opção inválida.");
            }

        } catch (AdegaException e) {
            // AdegaException é nosso erro personalizado — erros previstos do sistema.
            // Ex: "bebida não encontrada", "estoque insuficiente".
            // Capturamos aqui para mostrar a mensagem ao usuário sem derrubar o programa.
            view.exibirMensagemErro(e.getMessage());

        } catch (Exception e) {
            // Captura qualquer outro erro inesperado (ex: NullPointerException).
            // O programa não trava — mostra o erro e volta ao menu.
            // Em produção, aqui também se registraria o erro em um log.
            view.exibirMensagemErro("Erro inesperado: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────
    // SUB-MENU: LISTAR
    // Separado do switch principal porque tem lógica própria:
    // precisa de dois arrays paralelos para mapear número → título e categoria.
    // ─────────────────────────────────────────────

    private void menuListar() {

        int sub = view.exibirMenuListar(); // VIEW mostra as opções e devolve o número
        if (sub == 0) return;             // usuário quer voltar — sai do método imediatamente

        // Arrays paralelos: o índice é a opção do usuário.
        // titulos[2]   == "ESPUMANTES"
        // categorias[2] == "Espumante"
        // Assim não precisamos de outro switch apenas para isso.
        String[] titulos    = {"", "VINHOS", "ESPUMANTES", "UÍSQUES", "RELATÓRIO GERAL"};
        String[] categorias = {"", "Vinho",  "Espumante",  "Uisque",  null};
        //                      ^
        //                      índice 0 existe mas fica vazio — opção 0 já foi tratada acima.
        //                      null em categorias[4] significa "sem filtro — lista tudo".

        if (sub >= 1 && sub <= 4) {
            // filtrarPorCategoria(null) retorna todas as bebidas (relatório geral).
            // filtrarPorCategoria("Vinho") retorna só vinhos, e assim por diante.
            List<Bebida> filtradas = service.filtrarPorCategoria(categorias[sub]);
            view.listarBebidas(titulos[sub], filtradas);
        } else {
            view.exibirMensagemErro("Opção inválida.");
        }
    }

    // ─────────────────────────────────────────────
    // SUB-MENU: SERVIR
    // Separado porque também precisa de lógica própria:
    // passar a categoria correta para o serviço de servir.
    // ─────────────────────────────────────────────

    private void menuServir() {

        int escolha = view.exibirMenuServir(); // VIEW mostra as opções e devolve o número

        // Array de categorias: índice 1 = Vinho, 2 = Espumante, 3 = Uisque.
        // Índice 0 existe mas não é usado (opção 0 = voltar, tratada no else if).
        String[] categorias = {"", "Vinho", "Espumante", "Uisque"};

        if (escolha >= 1 && escolha <= 3) {
            // Chama o serviço de servir com a categoria correta.
            // Sincroniza depois porque servir diminui o estoque.
            Servir.servir(view.getScanner(), service.getBebidas(), categorias[escolha]);
            service.sincronizar();

        } else if (escolha != 0) {
            // Só exibe erro se não for 0 (0 = voltar, que é válido e silencioso).
            view.exibirMensagemErro("Opção inválida.");
        }
    }
}