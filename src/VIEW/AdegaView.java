package VIEW;

import MODEL.Bebida;
import UTIL.Layout;
import java.util.List;
import java.util.Scanner;

public class AdegaView {
    private final Scanner scanner;

    public AdegaView() {
        this.scanner = new Scanner(System.in);
    }

    public void exibirMensagemSucesso(String mensagem) {
        Layout.sucesso(mensagem);
    }

    public void exibirMensagemErro(String mensagem) {
        Layout.erro(mensagem);
    }

    public void exibirMensagemAviso(String mensagem) {
        Layout.aviso(mensagem);
    }

    public int exibirMenuPrincipal() {
        Layout.cabecalhoGrande("🍷 ADEGA DO LINDO");
        Layout.itemMenu("1",  "🍷", "Cadastrar");
        Layout.itemMenu("2",  "📋", "Listar");
        Layout.itemMenu("3",  "🍾", "Servir");
        Layout.itemMenu("4",  "🗑", "Remover");
        Layout.itemMenu("5",  "🔍", "Buscar");
        Layout.itemMenu("6",  "💰", "Valor Total");
        Layout.itemMenu("7",  "🏆", "Bebida mais cara");
        Layout.itemMenu("8",  "🍽", "Simular Jantar");
        Layout.itemMenu("9",  "✏", "Editar bebida");
        Layout.itemMenu("10", "💪", "Bebidas Mais Fortes");
        Layout.itemMenu("11", "📖", "Conta História");
        Layout.itemMenu("12", "👨‍🍳", "Conta Receita");
        Layout.itemMenuSair("0", "🚪", "Sair");
        Layout.prompt("=> Digite a opção: ");
        return lerInteiro();
    }

    public int exibirMenuListar() {
        Layout.cabecalhoMedio("📋 LISTAR");
        Layout.itemMenu("1", "🍷", "Vinhos");
        Layout.itemMenu("2", "🥂", "Espumantes");
        Layout.itemMenu("3", "🥃", "Uísques");
        Layout.itemMenu("4", "📄", "Relatório Geral");
        Layout.itemMenuSair("0", "↩", "Voltar");
        Layout.prompt("=> Escolha: ");
        return lerInteiro();
    }

    public int exibirMenuServir() {
        Layout.cabecalhoMedio("🍾 SERVIR");
        Layout.itemMenu("1", "🍷", "Vinhos");
        Layout.itemMenu("2", "🥂", "Espumantes");
        Layout.itemMenu("3", "🥃", "Uísques");
        Layout.itemMenuSair("0", "↩", "Voltar");
        Layout.prompt("=> Escolha: ");
        return lerInteiro();
    }

    public void listarBebidas(String titulo, List<Bebida> bebidas) {
        if (bebidas.isEmpty()) {
            Layout.aviso("Nenhuma bebida encontrada.");
            return;
        }
        Layout.cabecalhoMedio(titulo);
        for (int i = 0; i < bebidas.size(); i++) {
            bebidas.get(i).exibir();
            Layout.divisorBebida();
        }
    }

    public void exibirValorTotal(double total) {
        Layout.cabecalhoMedio("💰 VALOR TOTAL DO ESTOQUE");
        System.out.printf("O valor total investido na adega é: R$ %.2f\n", total);
    }

    public void exibirBebidaMaisCara(Bebida b) {
        Layout.cabecalhoMedio("🏆 BEBIDA MAIS CARA");
        if (b != null) {
            b.exibir();
        } else {
            Layout.aviso("Nenhuma bebida cadastrada.");
        }
    }

    public String lerEntrada(String prompt) {
        Layout.prompt(prompt);
        return scanner.nextLine().trim();
    }

    public int lerInteiro() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public Scanner getScanner() {
        return scanner;
    }
}
