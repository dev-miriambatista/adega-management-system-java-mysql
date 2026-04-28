package UTIL;

import java.util.Scanner;

public class ValidationUtil {

    private ValidationUtil() { /* Classe utilitária, não instanciável */ }

    public static String lerStringNaoVazia(Scanner ler, String prompt, String mensagemErro) {
        String input;
        while (true) {
            Layout.prompt(prompt);
            input = ler.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            } else {
                Layout.erro(mensagemErro);
            }
        }
    }

    public static String lerStringOpcional(Scanner ler, String prompt) {
        Layout.prompt(prompt);
        String input = ler.nextLine().trim();
        return input.isEmpty() ? null : input;
    }

    public static int lerInteiro(Scanner ler, String prompt, int min, int max, String mensagemErro) {
        while (true) {
            Layout.prompt(prompt);
            try {
                int valor = Integer.parseInt(ler.nextLine().trim());
                if (valor >= min && valor <= max) {
                    return valor;
                } else {
                    Layout.erro(mensagemErro);
                }
            } catch (NumberFormatException e) {
                Layout.erro(mensagemErro);
            }
        }
    }

    public static double lerDecimal(Scanner ler, String prompt, double min, String mensagemErro) {
        while (true) {
            Layout.prompt(prompt);
            try {
                double valor = Double.parseDouble(ler.nextLine().trim().replace(",", "."));
                if (valor >= min) {
                    return valor;
                } else {
                    Layout.erro(mensagemErro);
                }
            } catch (NumberFormatException e) {
                Layout.erro(mensagemErro);
            }
        }
    }

    public static String lerHistoria(Scanner ler) {
        Layout.destaque("\n  História (opcional)");
        Layout.destaque("  - Digite cada parágrafo e pressione ENTER.");
        Layout.destaque("  - Máximo de 300 caracteres por parágrafo.");
        Layout.destaque("  - Digite FIM para encerrar ou ENTER em branco para pular.\n");
        Layout.prompt("História: ");

        String primeira = ler.nextLine().trim();
        if (primeira.isEmpty() || primeira.equalsIgnoreCase("FIM")) return null;

        if (primeira.length() > 300) {
            Layout.aviso("Parágrafo truncado para 300 caracteres.");
            primeira = primeira.substring(0, 300);
        }

        StringBuilder sb = new StringBuilder(primeira);
        while (true) {
            Layout.prompt("         ");
            String linha = ler.nextLine();
            if (linha.trim().equalsIgnoreCase("FIM")) break;
            if (linha.trim().isEmpty()) break;
            if (linha.length() > 300) {
                Layout.aviso("Parágrafo truncado para 300 caracteres.");
                linha = linha.substring(0, 300);
            }
            sb.append("\n").append(linha.trim());
        }

        String historia = sb.toString().trim();
        return historia.isEmpty() ? null : historia;
    }
}
