package VIEW;

import java.util.Scanner;
import UTIL.Layout;
import UTIL.Cores;

public class Receitas {

    private Receitas() {}

    public static void contaReceita(Scanner ler) {
        Layout.cabecalhoPequeno("CONTA RECEITA");

        Layout.itemMenu("1", "🥩", "Carne");
        Layout.itemMenu("2", "🍝", "Massa");
        Layout.itemMenu("3", "🦞", "Frutos do Mar");
        Layout.itemMenu("4", "🍗", "Ave");
        Layout.itemMenuSair("0", "↩", "Voltar");
        Layout.prompt("Opção: ");

        int opcao;
        try {
            opcao = Integer.parseInt(ler.nextLine().trim());
        } catch (NumberFormatException e) {
            Layout.erro("Opção inválida.");
            return;
        }

        switch (opcao) {
            case 1:
                System.out.println(receitaCarne());
                break;
            case 2:
                System.out.println(receitaMassa());
                break;
            case 3:
                System.out.println(receitaFrutos());
                break;
            case 4:
                System.out.println(receitaAve());
                break;
            case 0:
                break;
            default:
                Layout.erro("Opção inválida.");
        }
    }

    // -------------------------------------------------------------------------

    private static String bloco(String emoji, String titulo, String harmoniza,
                                 String preparo, String cozimento, String serve,
                                 String[] ingredientes, String[] passos) {
        StringBuilder sb = new StringBuilder();
        String sep = "══════════════════════════════════════════";

        sb.append(Cores.BOLD).append(Cores.AZUL_B)
          .append("\n  ╔").append(sep).append("╗\n")
          .append(String.format("  %-44s%n", "  " + emoji + " " + titulo))
          .append("  ╚").append(sep).append("╝\n")
          .append(Cores.RESET);

        sb.append(Cores.ROXO_B).append("\n  Harmoniza com: ").append(harmoniza).append("\n").append(Cores.RESET);

        sb.append(Cores.AZUL).append("\n  ⏱ Preparo:   ").append(Cores.RESET).append(Cores.ROXO_B).append(preparo).append("\n").append(Cores.RESET);
        sb.append(Cores.AZUL).append("  ⏱ Cozimento: ").append(Cores.RESET).append(Cores.ROXO_B).append(cozimento).append("\n").append(Cores.RESET);
        sb.append(Cores.AZUL).append("  👥 Serve:    ").append(Cores.RESET).append(Cores.ROXO_B).append(serve).append("\n").append(Cores.RESET);

        sb.append(Cores.AZUL).append("\n  Ingredientes:\n").append(Cores.RESET);
        for (String i : ingredientes) {
            sb.append(Cores.ROXO_B).append("  • ").append(i).append("\n").append(Cores.RESET);
        }

        sb.append(Cores.AZUL).append("\n  Modo de preparo:\n").append(Cores.RESET);
        for (int n = 0; n < passos.length; n++) {
            sb.append(Cores.ROXO_B).append("  ").append(n + 1).append(". ").append(passos[n]).append("\n").append(Cores.RESET);
        }

        return sb.toString();
    }

    private static String receitaCarne() {
        return bloco("🥩", "FILÉ AO MOLHO DE VINHO TINTO",
                "Cabernet Sauvignon, Merlot ou Pinot Noir",
                "30 minutos", "15 minutos", "4 pessoas",
                new String[]{
                    "4 medalhões de filé mignon",
                    "1 xícara de vinho tinto seco",
                    "2 colheres de manteiga",
                    "1 cebola picada",
                    "2 dentes de alho",
                    "Sal, pimenta e alecrim a gosto"
                },
                new String[]{
                    "Tempere os medalhões com sal, pimenta e alecrim.",
                    "Sele na frigideira quente com manteiga, 3 min de cada lado.",
                    "Reserve a carne e refogue a cebola e o alho na mesma frigideira.",
                    "Adicione o vinho tinto e deixe reduzir pela metade.",
                    "Finalize com uma colher de manteiga gelada.",
                    "Sirva o molho sobre os medalhões."
                });
    }

    private static String receitaMassa() {
        return bloco("🍝", "ESPAGUETE AO RAGÙ CLÁSSICO",
                "Cabernet Sauvignon, Merlot ou Chardonnay",
                "15 minutos", "45 minutos", "4 pessoas",
                new String[]{
                    "400 g de espaguete",
                    "300 g de carne moída",
                    "1 lata de tomate pelado",
                    "1 cebola e 2 dentes de alho picados",
                    "½ xícara de vinho tinto",
                    "Azeite, sal, pimenta e manjericão"
                },
                new String[]{
                    "Refogue a cebola e o alho no azeite.",
                    "Adicione a carne e doure bem.",
                    "Adicione o vinho e deixe evaporar.",
                    "Junte o tomate pelado, sal e pimenta.",
                    "Cozinhe em fogo baixo por 30 minutos.",
                    "Cozinhe o espaguete al dente e misture ao molho.",
                    "Finalize com manjericão fresco."
                });
    }

    private static String receitaFrutos() {
        return bloco("🦞", "RISOTO DE CAMARÃO",
                "Chandon Brut, Moët & Chandon ou Prosecco Zonin",
                "20 minutos", "35 minutos", "4 pessoas",
                new String[]{
                    "300 g de arroz arbóreo",
                    "400 g de camarão limpo",
                    "1 taça de espumante brut",
                    "1 litro de caldo de peixe quente",
                    "1 cebola picada, 2 dentes de alho",
                    "3 colheres de manteiga e parmesão ralado",
                    "Sal, pimenta e salsinha"
                },
                new String[]{
                    "Refogue a cebola e o alho na manteiga.",
                    "Adicione o arroz e toste por 2 minutos.",
                    "Adicione o espumante e mexa até absorver.",
                    "Vá adicionando o caldo quente concha a concha.",
                    "Na metade do cozimento, junte os camarões.",
                    "Finalize com manteiga, parmesão e salsinha."
                });
    }

    private static String receitaAve() {
        return bloco("🍗", "FRANGO AO VINHO BRANCO COM ERVAS",
                "Chardonnay Reserva ou Sauvignon Blanc",
                "20 min + 2 h de marinada", "35 minutos", "4 a 6 pessoas",
                new String[]{
                    "1 frango inteiro cortado em pedaços",
                    "1 xícara de vinho branco seco",
                    "3 dentes de alho, 1 cebola",
                    "Alecrim, tomilho e sálvia frescos",
                    "Azeite, sal e pimenta-do-reino",
                    "1 limão siciliano"
                },
                new String[]{
                    "Marine o frango com vinho, alho, ervas e limão por 2 h.",
                    "Aqueça o azeite e doure os pedaços de frango.",
                    "Adicione a cebola e refogue.",
                    "Despeje a marinada e tampe a panela.",
                    "Cozinhe em fogo médio por 35 minutos.",
                    "Sirva com o molho reduzido e ervas frescas."
                });
    }
}
