package SERVICE;

import java.util.Scanner;

import REPOSITORY.BebidaDAO;
import MODEL.Bebida;
import UTIL.AdegaException;
import UTIL.Layout;
import UTIL.ValidationUtil;

public class Cadastrar {

    private Cadastrar() {}

    public static void cadastrar(Scanner ler) {
        BebidaDAO dao = new BebidaDAO();

        Layout.cabecalhoMedio("CADASTRAR BEBIDA");
        Layout.itemMenu("1", "🍷", "Vinho");
        Layout.itemMenu("2", "🥂", "Espumante");
        Layout.itemMenu("3", "🥃", "Uísque");
        Layout.itemMenuSair("0", "↩", "Voltar");
        Layout.prompt("Opção: ");

        int opcao = lerOpcao(ler, 0, 3);
        if (opcao == 0) return;

        String nome    = ValidationUtil.lerStringNaoVazia(ler, "Nome: ", "Nome não pode ser vazio.");
        String regiao  = ValidationUtil.lerStringNaoVazia(ler, "Região: ", "Região não pode ser vazia.");
        String historia = ValidationUtil.lerHistoria(ler);
        int quantidade = ValidationUtil.lerInteiro(ler, "Quantidade: ", 0, Integer.MAX_VALUE, "Quantidade inválida.");
        double preco   = ValidationUtil.lerDecimal(ler, "Preço: ", 0, "Preço inválido.");
        double teor    = ValidationUtil.lerDecimal(ler, "Teor Alcoólico (%): ", 0, "Teor inválido.");

        try {
            Bebida bebida;
            switch (opcao) {
                case 1:
                    bebida = cadastrarVinho(ler, nome, regiao, quantidade, preco, teor, historia);
                    break;
                case 2:
                    bebida = cadastrarEspumante(ler, nome, regiao, quantidade, preco, teor, historia);
                    break;
                case 3:
                    bebida = cadastrarUisque(ler, nome, regiao, quantidade, preco, teor, historia);
                    break;
                default:
                    throw new AdegaException("Opção inválida.");
            }

            dao.salvar(bebida);
            Layout.sucesso(bebida.getCategoria() + " cadastrado com sucesso!");

        } catch (IllegalArgumentException e) {
            throw new AdegaException(e.getMessage());
        }
    }

    private static Bebida cadastrarVinho(Scanner ler, String nome, String regiao,
                                          int quantidade, double preco, double teor, String historia) {
        Layout.prompt("Tipo (tinto / branco / rosé): ");
        String tipo = ler.nextLine().trim().toLowerCase();
        return BebidaFactory.criarVinho(nome, regiao, quantidade, preco, teor, tipo, historia);
    }

    private static Bebida cadastrarEspumante(Scanner ler, String nome, String regiao,
                                              int quantidade, double preco, double teor, String historia) {
        Layout.prompt("Classificação (brut / demi-sec / extra-dry): ");
        String classificacao = ler.nextLine().trim().toLowerCase();
        return BebidaFactory.criarEspumante(nome, regiao, quantidade, preco, teor, classificacao, historia);
    }

    private static Bebida cadastrarUisque(Scanner ler, String nome, String regiao,
                                           int quantidade, double preco, double teor, String historia) {
        Layout.prompt("Tipo (single malt / blended / blended malt / bourbon / tennessee): ");
        String tipo = ler.nextLine().trim().toLowerCase();
        int idade = ValidationUtil.lerInteiro(ler, "Idade (anos): ", 0, Integer.MAX_VALUE, "Idade inválida.");
        return BebidaFactory.criarUisque(nome, regiao, quantidade, preco, teor, tipo, idade, historia);
    }

    private static int lerOpcao(Scanner ler, int min, int max) {
        while (true) {
            try {
                int opcao = Integer.parseInt(ler.nextLine().trim());
                if (opcao >= min && opcao <= max) {
                    return opcao;
                } else {
                    Layout.erro("Opção inválida.");
                }
            } catch (NumberFormatException e) {
                Layout.erro("Opção inválida.");
            }
        }
    }
}
