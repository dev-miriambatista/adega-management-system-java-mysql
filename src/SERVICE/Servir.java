package SERVICE;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import REPOSITORY.BebidaDAO;
import MODEL.Bebida;
import UTIL.Layout;

public class Servir {

    private Servir() {}

    public static void servir(Scanner ler, List<Bebida> bebidas, String categoria) {
        Layout.cabecalhoMedio("SERVIR — " + categoria.toUpperCase());

        List<Bebida> filtradas = bebidas.stream()
                .filter(b -> b.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());

        if (filtradas.isEmpty()) {
            Layout.aviso("Nenhum(a) " + categoria.toLowerCase() + " cadastrado(a).");
            return;
        }

        for (Bebida b : filtradas) {
            Layout.destaque(String.format("[%d] %-30s  estoque: %d", b.getId(), b.getNome(), b.getQuantidade()));
        }

        Layout.prompt("=> ID (0 para cancelar): ");
        int id;
        try {
            id = Integer.parseInt(ler.nextLine().trim());
            if (id == 0) return;
        } catch (NumberFormatException e) {
            Layout.erro("ID inválido.");
            return;
        }

        Bebida escolhida = filtradas.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        if (escolhida == null) {
            Layout.erro(categoria + " não encontrado(a).");
            return;
        }

        escolhida.exibir();

        Layout.prompt("Para quantas pessoas? ");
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

        int garrafas = escolhida.calcularGarrafas(pessoas);
        Layout.destaque("Quantidade recomendada: " + garrafas + " garrafa(s) para " + pessoas + " pessoa(s).");
        Layout.prompt("Confirma servir? (s/n): ");

        if (!ler.nextLine().trim().equalsIgnoreCase("s")) {
            Layout.aviso("Operação cancelada.");
            return;
        }

        if (escolhida.getQuantidade() < garrafas) {
            Layout.erro("Estoque insuficiente. Necessário: " + garrafas
                    + " | Disponível: " + escolhida.getQuantidade());
            return;
        }

        int novoEstoque = escolhida.getQuantidade() - garrafas;
        escolhida.setQuantidade(novoEstoque);
        new BebidaDAO().atualizarQuantidade(escolhida.getId(), novoEstoque);

        Layout.sucesso(escolhida.getNome() + " servido para " + pessoas + " pessoa(s)!");
        Layout.destaque("📦 Servidas: " + garrafas + " garrafa(s)  |  Restante: " + novoEstoque);
    }
}
