package VIEW;

import java.util.List;
import java.util.Scanner;

import MODEL.Bebida;
import UTIL.Layout;

public class Jantar {

    private Jantar() {}

    private static final String[] PRATOS = {"carne", "massa", "frutos do mar", "ave", "churrasco"};

    public static void simularJantar(Scanner ler, List<Bebida> bebidas) {
        Layout.cabecalhoMedio("SIMULAÇÃO DE JANTAR");

        if (bebidas.isEmpty()) {
            Layout.aviso("Nenhuma bebida cadastrada no estoque.");
            return;
        }

        Layout.prompt("Quantas pessoas? ");
        int pessoas;
        try {
            pessoas = Integer.parseInt(ler.nextLine().trim());
            if (pessoas <= 0) {
                Layout.erro("O número de pessoas deve ser maior que zero.");
                return;
            }
        } catch (NumberFormatException e) {
            Layout.erro("Entrada inválida.");
            return;
        }

        Layout.destaque("\n  Qual o prato principal?");
        for (int i = 0; i < PRATOS.length; i++) {
            Layout.destaque("  " + (i + 1) + " - " + PRATOS[i]);
        }
        Layout.prompt("=> Digite o número: ");

        int opcao;
        try {
            opcao = Integer.parseInt(ler.nextLine().trim());
            if (opcao < 1 || opcao > PRATOS.length) {
                Layout.erro("Opção inválida.");
                return;
            }
        } catch (NumberFormatException e) {
            Layout.erro("Entrada inválida.");
            return;
        }

        String prato = PRATOS[opcao - 1];

        Layout.destaque("\n  Pessoas: " + pessoas + "  |  Prato: " + prato);
        Layout.destaque("  Sugestões de harmonização:\n");

        boolean encontrou = false;
        for (Bebida b : bebidas) {
            if (!b.harmonizaCom(prato)) continue;

            // Cálculo de garrafas conforme tabela de harmonização:
            // Carne       → Vinho Tinto     → 1 garrafa / 2 pessoas
            // Massa       → Vinho T/B       → 1 garrafa / 1 pessoa
            // Frutos do Mar → Espumante     → 1 garrafa / 3 pessoas
            // Ave         → Vinho Branco    → 1 garrafa / 1 pessoa
            // Churrasco   → Uísque          → 1 garrafa / 6 pessoas
            int garrafas;
            switch (prato) {
                case "carne":       garrafas = Math.max(1, (int) Math.ceil(pessoas / 2.0)); break;
                case "massa":       garrafas = pessoas; break;
                case "frutos do mar": garrafas = Math.max(1, (int) Math.ceil(pessoas / 3.0)); break;
                case "ave":         garrafas = pessoas; break;
                case "churrasco":   garrafas = Math.max(1, (int) Math.ceil(pessoas / 6.0)); break;
                default:            garrafas = b.calcularGarrafas(pessoas);
            }

            encontrou = true;

            Layout.divisor();
            b.exibir();
            Layout.campo("Garrafas recomendadas", garrafas + " garrafa(s) para " + pessoas + " pessoa(s)");
            Layout.campo("Em estoque",            b.getQuantidade() + " garrafa(s)");

            if (garrafas > b.getQuantidade()) {
                Layout.avisoForte("Estoque insuficiente para a quantidade recomendada.");
            }
        }

        if (!encontrou) {
            Layout.aviso("Nenhuma bebida disponível para esse prato.");
        }
    }
}
