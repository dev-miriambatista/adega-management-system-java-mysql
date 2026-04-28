package VIEW;

import java.util.List;
import java.util.Scanner;

import MODEL.Bebida;
import UTIL.Layout;

public class Historia {

    private Historia() {}

    public static void contaHistoria(Scanner ler, List<Bebida> bebidas) {
        Layout.cabecalhoPequeno("CONTA HISTÓRIA");

        if (bebidas.isEmpty()) {
            Layout.aviso("Nenhuma bebida cadastrada.");
            return;
        }

        // Lista todas as bebidas agrupadas por categoria
        String categoriaAtual = null;
        for (Bebida b : bebidas) {
            if (!b.getCategoria().equals(categoriaAtual)) {
                categoriaAtual = b.getCategoria();
                String emoji;
                switch (categoriaAtual) {
                    case "Vinho":
                        emoji = "🍷";
                        break;
                    case "Espumante":
                        emoji = "🥂";
                        break;
                    default:
                        emoji = "🥃";
                        break;
                }
                Layout.destaque("\n  " + emoji + " " + categoriaAtual + ":");
            }
            Layout.destaque("    - " + b.getNome());
        }

        System.out.println();
        Layout.prompt("Nome da bebida (ou parte dele): ");
        String termo = ler.nextLine().trim();

        if (termo.isEmpty()) {
            Layout.erro("Digite ao menos um caractere.");
            return;
        }

        Bebida encontrada = bebidas.stream()
                .filter(b -> b.getNome().toLowerCase().contains(termo.toLowerCase()))
                .findFirst()
                .orElse(null);

        if (encontrada == null) {
            Layout.erro("Nenhuma bebida encontrada contendo: \"" + termo + "\".");
            return;
        }

        String historia = encontrada.getHistoria();
        boolean temHistoriaNoBanco = (historia != null && !historia.isBlank());
        
        if (!temHistoriaNoBanco) {
            historia = buscarHistoriaPadrao(encontrada.getNome());
        }

        if (historia == null || historia.isBlank()) {
            Layout.aviso("\"" + encontrada.getNome() + "\" não possui história cadastrada.");
            Layout.info("Dica: ao cadastrar, preencha o campo 'História (opcional)'.");
            return;
        }
        
        if (!temHistoriaNoBanco) {
            Layout.info("Nota: Exibindo história padrão (nenhuma história personalizada encontrada no banco).");
        }

        Layout.cabecalhoMedio("HISTÓRIA — " + encontrada.getNome());
        Layout.divisorBebida();
        for (String linha : historia.split("\\R", -1)) {
            if (linha.isBlank()) System.out.println();
            else {
                String resto = linha;
                while (resto.length() > 55) {
                    int corte = resto.lastIndexOf(' ', 55);
                    if (corte <= 0) corte = 55;
                    Layout.destaque(resto.substring(0, corte).trim());
                    resto = resto.substring(corte).trim();
                }
                if (!resto.isEmpty()) Layout.destaque(resto);
            }
        }
        Layout.divisorBebida();
    }

    public static String buscarHistoriaPadrao(String nome) {
        if (nome == null) return null;
        String n = nome.toLowerCase();

        if (n.contains("cabernet sauvignon"))
            return "🍷 Nascido em Bordeaux no séc. XVII, o Cabernet Sauvignon é um cruzamento acidental entre Cabernet Franc e Sauvignon Blanc. Chegou ao Chile nos anos 1850 e hoje domina o Vale do Maipo. Taninos firmes, notas de cassis e cedro.";

        if (n.contains("chardonnay"))
            return "🍷 A uva branca mais plantada do mundo veio da Borgonha francesa. Em 1976, no Julgamento de Paris, um Chardonnay californiano derrotou os melhores borgonhas — escândalo que mudou a história do vinho para sempre.";

        if (n.contains("rosé de provence") || n.contains("rose de provence"))
            return "🍷 A Provence produz rosés há 2.600 anos — os mais antigos do ocidente. Sua cor rosada pálida é marca registrada. Em 2023, a região exportou 160 milhões de garrafas. É o rosé mais imitado e mais falsificado do mundo.";

        if (n.contains("malbec"))
            return "🍷 O Malbec quase desapareceu da França após a praga da filoxera em 1868. Sobreviveu na Argentina, onde encontrou em Mendoza o terroir perfeito. Hoje, 75% de todo Malbec do mundo vem dos vinhedos andinos argentinos.";

        if (n.contains("chandon brut"))
            return "🥂 A Moët & Chandon instalou sua filial no Brasil em 1973, em Garibaldi, RS. Foi o primeiro espumante francês produzido fora da Europa. O Chandon Brut tornou-se o espumante mais vendido do Brasil por mais de três décadas.";

        if (n.contains("moët") || n.contains("moet"))
            return "🥂 Fundada em 1743, a Moët & Chandon tem Napoleão Bonaparte como seu cliente mais famoso — ele levava caixas para as campanhas militares. Após cada vitória, abria uma garrafa. Após cada derrota, também. 'No triunfo, mereço. Na derrota, preciso.'";

        if (n.contains("prosecco"))
            return "🥂 O Prosecco vem das colinas de Valdobbiadene, no Vêneto, Patrimônio UNESCO desde 2019. Ao contrário do Champagne — fermentado na garrafa — o Prosecco usa o método Charmat, fermentado em tanques. Mais fresco, mais frutado, mais acessível.";

        if (n.contains("moscatel"))
            return "🥂 A Cooperativa Aurora foi fundada em 1931 por 16 famílias de imigrantes italianos em Bento Gonçalves. Hoje reúne mais de 1.100 famílias de viticultores. Seu Moscatel é feito com a uva Moscato Bianco trazida do Piemonte italiano no séc. XIX.";

        if (n.contains("johnnie walker") || n.contains("black label"))
            return "🥃 John Walker era um merceeiro escocês que começou a vender whisky em 1820. Seu neto Alexander criou o Black Label em 1909. O ícone da embalagem — o homem caminhando — foi criado em 1908 pelo caricaturista Tom Browne por apenas 50 libras.";

        if (n.contains("macallan"))
            return "🥃 The Macallan, fundada em 1824 em Speyside, foi uma das primeiras destilarias licenciadas da Escócia. Seus barris de sherry são encomendados na Espanha com anos de antecedência. Uma garrafa de Macallan 1926 foi leiloada em 2023 por 2,7 milhões de dólares.";

        if (n.contains("jack daniel"))
            return "🥃 Jack Daniel aprendeu a destilar com um pastor luterano aos 10 anos. Fundou sua destilaria em 1866 em Lynchburg, Tennessee — cidade 'seca' onde venda de álcool é proibida até hoje. É o whisky mais vendido do mundo, de uma cidade onde não se pode comprá-lo.";

        if (n.contains("hibiki"))
            return "🥃 Lançado pela Suntory em 1989 para celebrar seus 90 anos, o Hibiki (que significa 'harmonia' em japonês) usa ao menos 30 whiskies diferentes no blend. Sua garrafa com 24 facetas representa as estações do calendário lunar japonês.";

        return null;
    }
}
