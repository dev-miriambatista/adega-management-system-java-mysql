package UTIL;

/**
 * Classe responsável pela formatação e exibição de mensagens no console.
 * Utiliza cores ANSI para melhorar a apresentação visual.
 */
public class Layout {

    private static final String LINHA = "═════════════════════════════════════════════════════════";
    private static final String LINHA_M = "══════════════════════════════════════";
    private static final String LINHA_P = "════════════════";

    private static OutputWriter writer = new SystemOutWriter();

    /**
     * Define um OutputWriter customizado para testes ou redirecionamento de saída.
     */
    public static void setOutputWriter(OutputWriter customWriter) {
        writer = customWriter;
    }

    /**
     * Restaura o OutputWriter padrão (System.out).
     */
    public static void resetOutputWriter() {
        writer = new SystemOutWriter();
    }

    // ═══════════════════════════════════════
    // CABEÇALHOS
    // ═══════════════════════════════════════

    public static void cabecalhoGrande(String titulo) {
        writer.println();
        writer.println(Cores.BOLD + Cores.AZUL_B + "╔" + LINHA + "╗" + Cores.RESET);
        writer.println(Cores.BOLD + Cores.AZUL_B + centralizar(titulo, LINHA.length()) + Cores.RESET);
        writer.println(Cores.BOLD + Cores.AZUL_B + "╚" + LINHA + "╝" + Cores.RESET);
        writer.println();
    }

    public static void cabecalhoMedio(String titulo) {
        writer.println();
        writer.println(Cores.BOLD + Cores.AZUL_B + "╔" + LINHA_M + "╗" + Cores.RESET);
        writer.println(Cores.BOLD + Cores.AZUL_B + centralizar(titulo, LINHA_M.length()) + Cores.RESET);
        writer.println(Cores.BOLD + Cores.AZUL_B + "╚" + LINHA_M + "╝" + Cores.RESET);
    }

    public static void cabecalhoPequeno(String titulo) {
        writer.println();
        writer.println(Cores.BOLD + Cores.AZUL_B + "╔" + LINHA_P + "╗" + Cores.RESET);
        writer.println(Cores.BOLD + Cores.AZUL_B + centralizar(titulo, LINHA_P.length()) + Cores.RESET);
        writer.println(Cores.BOLD + Cores.AZUL_B + "╚" + LINHA_P + "╝" + Cores.RESET);
    }

    // ═══════════════════════════════════════
    // ITENS DE MENU
    // ═══════════════════════════════════════

    public static void itemMenu(String numero, String emoji, String descricao) {
        writer.printf(Cores.ROXO_B + "  %s  %s  %s" + Cores.RESET + "%n", numero, emoji, descricao);
    }

    public static void itemMenuSair(String numero, String emoji, String descricao) {
        writer.printf(Cores.VERMELHO_B + "  %s  %s  %s" + Cores.RESET + "%n", numero, emoji, descricao);
    }

    // ═══════════════════════════════════════
    // DIVISORES
    // ═══════════════════════════════════════

    public static void divisor() {
        writer.println(Cores.VERDE + "  " + "─".repeat(55) + Cores.RESET);
    }

    public static void divisorBebida() {
        writer.println(Cores.ROXO_B + "  ╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌╌" + Cores.RESET);
    }

    // ═══════════════════════════════════════
    // MENSAGENS PADRONIZADAS
    // ═══════════════════════════════════════

    public static void sucesso(String msg) {
        writer.println(Cores.VERDE_B + "  ✔ " + msg + Cores.RESET);
    }

    public static void erro(String msg) {
        writer.println(Cores.VERMELHO_B + "  ✘ " + msg + Cores.RESET);
    }

    public static void aviso(String msg) {
        writer.println(Cores.AMARELO_B + "  ⚠ " + msg + Cores.RESET);
    }

    public static void avisoForte(String msg) {
        writer.println(Cores.BOLD + Cores.LARANJA_B + "  ⚠ " + msg + Cores.RESET);
    }

    public static void info(String msg) {
        writer.println(Cores.AZUL_B + "  ℹ " + msg + Cores.RESET);
    }

    public static void destaque(String msg) {
        writer.println(Cores.ROXO_B + "  " + msg + Cores.RESET);
    }

    public static void prompt(String msg) {
        writer.print(Cores.AZUL + "  " + msg + Cores.RESET);
    }

    // ═══════════════════════════════════════
    // RÓTULOS DE CAMPO
    // ═══════════════════════════════════════

    public static void campo(String label, String valor) {
        writer.println(Cores.AZUL_B + "  " + label + ": " + Cores.RESET
                     + Cores.ROXO_B + valor + Cores.RESET);
    }

    // ═══════════════════════════════════════
    // AUXILIARES
    // ═══════════════════════════════════════

    private static String centralizar(String texto, int largura) {
        int espacos = Math.max(0, (largura - texto.length()) / 2);
        return " ".repeat(espacos) + texto;
    }

    // ═══════════════════════════════════════
    // INTERFACE DE SAÍDA (ABSTRAÇÃO)
    // ═══════════════════════════════════════

    public interface OutputWriter {
        void println();
        void println(String msg);
        void print(String msg);
        void printf(String format, Object... args);
    }

    /**
     * Implementação padrão que usa System.out.
     */
    public static class SystemOutWriter implements OutputWriter {
        @Override
        public void println() {
            System.out.println();
        }

        @Override
        public void println(String msg) {
            System.out.println(msg);
        }

        @Override
        public void print(String msg) {
            System.out.print(msg);
        }

        @Override
        public void printf(String format, Object... args) {
            System.out.printf(format, args);
        }
    }
}
