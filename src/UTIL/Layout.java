package UTIL;

/**
 * Classe responsável pela formatação e exibição de mensagens no console.
 * Aplica a paleta de 5 cores (#BF613F, #732514, #73473D, #260505, #BF5454) de forma estratégica.
 */
public class Layout {

    private static final String LINHA = "═════════════════════════════════════════════════════════";
    private static final String LINHA_M = "══════════════════════════════════════";
    private static final String LINHA_P = "════════════════";

    // ═══════════════════════════════════════
    // CABEÇALHOS (Usa #732514 para bordas e #BF613F para o texto)
    // ═══════════════════════════════════════

    public static void cabecalhoGrande(String titulo) {
        System.out.println();
        System.out.println(Cores.BOLD + Cores.TIJOLO + "╔" + LINHA + "╗" + Cores.RESET);
        System.out.println(Cores.BOLD + Cores.TERRACOTA + centralizar(titulo, LINHA.length()) + Cores.RESET);
        System.out.println(Cores.BOLD + Cores.TIJOLO + "╚" + LINHA + "╝" + Cores.RESET);
        System.out.println();
    }

    public static void cabecalhoMedio(String titulo) {
        System.out.println();
        System.out.println(Cores.BOLD + Cores.TIJOLO + "╔" + LINHA_M + "╗" + Cores.RESET);
        System.out.println(Cores.BOLD + Cores.TERRACOTA + centralizar(titulo, LINHA_M.length()) + Cores.RESET);
        System.out.println(Cores.BOLD + Cores.TIJOLO + "╚" + LINHA_M + "╝" + Cores.RESET);
    }

    public static void cabecalhoPequeno(String titulo) {
        System.out.println();
        System.out.println(Cores.BOLD + Cores.TIJOLO + "╔" + LINHA_P + "╗" + Cores.RESET);
        System.out.println(Cores.BOLD + Cores.TERRACOTA + centralizar(titulo, LINHA_P.length()) + Cores.RESET);
        System.out.println(Cores.BOLD + Cores.TIJOLO + "╚" + LINHA_P + "╝" + Cores.RESET);
    }

    // ═══════════════════════════════════════
    // ITENS DE MENU (Usa #BF613F para números e #73473D para descrições)
    // ═══════════════════════════════════════

    public static void itemMenu(String numero, String emoji, String descricao) {
        System.out.printf(Cores.TERRACOTA + "  %s  " + Cores.RESET + emoji + "  " + Cores.MARROM_R + "%s" + Cores.RESET + "%n", numero, descricao);
    }

    public static void itemMenuSair(String numero, String emoji, String descricao) {
        System.out.printf(Cores.CORAL + "  %s  " + Cores.RESET + emoji + "  " + Cores.CORAL + "%s" + Cores.RESET + "%n", numero, descricao);
    }

    // ═══════════════════════════════════════
    // DIVISORES (Usa #260505 para divisores sutis e #73473D para divisores de seção)
    // ═══════════════════════════════════════

    public static void divisor() {
        System.out.println(Cores.MARROM_R + "  " + "─".repeat(55) + Cores.RESET);
    }

    public static void divisorBebida() {
        System.out.println(Cores.BORDO_P + "  ╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌" + Cores.RESET);
    }

    // ═══════════════════════════════════════
    // MENSAGENS PADRONIZADAS
    // ═══════════════════════════════════════

    public static void sucesso(String msg) {
        System.out.println(Cores.VERDE_B + "  ✔ " + msg + Cores.RESET);
    }

    public static void erro(String msg) {
        System.out.println(Cores.VERMELHO_B + "  ✘ " + msg + Cores.RESET);
    }

    public static void aviso(String msg) {
        System.out.println(Cores.AMARELO_B + "  ⚠ " + msg + Cores.RESET);
    }

    public static void avisoForte(String msg) {
        System.out.println(Cores.BOLD + Cores.CORAL + "  ⚠ " + msg + Cores.RESET);
    }

    public static void info(String msg) {
        System.out.println(Cores.MARROM_R + "  ℹ " + msg + Cores.RESET);
    }

    public static void destaque(String msg) {
        System.out.println(Cores.TERRACOTA + "  " + msg + Cores.RESET);
    }

    public static void prompt(String msg) {
        System.out.print(Cores.BOLD + Cores.CORAL + "  " + msg + Cores.RESET);
    }

    // ═══════════════════════════════════════
    // RÓTULOS DE CAMPO (Usa #73473D para label e #BF613F para valor)
    // ═══════════════════════════════════════

    public static void campo(String label, String valor) {
        System.out.println(Cores.MARROM_R + "  " + label + ": " + Cores.RESET
                     + Cores.BOLD + Cores.TERRACOTA + valor + Cores.RESET);
    }

    private static String centralizar(String texto, int largura) {
        int espacos = Math.max(0, (largura - texto.length()) / 2);
        return " ".repeat(espacos) + texto;
    }
}
