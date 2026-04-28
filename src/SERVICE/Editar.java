package SERVICE;

import java.util.List;
import java.util.Scanner;

import REPOSITORY.BebidaDAO;
import MODEL.Bebida;
import MODEL.Espumante;
import MODEL.Uisque;
import MODEL.Vinho;
import UTIL.Layout;

public class Editar {

    private Editar() {}

    public static void editar(Scanner ler, List<Bebida> bebidas) {
        Layout.cabecalhoPequeno("EDITAR");

        if (bebidas.isEmpty()) {
            Layout.aviso("Nenhuma bebida cadastrada.");
            return;
        }

        for (Bebida b : bebidas) {
            Layout.destaque("[" + b.getId() + "] " + b.getNome() + " (" + b.getCategoria() + ")");
        }

        Layout.prompt("ID para editar: ");
        int id;
        try {
            id = Integer.parseInt(ler.nextLine().trim());
        } catch (NumberFormatException e) {
            Layout.erro("ID inválido.");
            return;
        }

        Bebida b = bebidas.stream()
                .filter(x -> x.getId() == id)
                .findFirst()
                .orElse(null);

        if (b == null) {
            Layout.aviso("Bebida não encontrada.");
            return;
        }

        Layout.destaque("\nEditando: " + b.getNome());
        b.exibir();

        editarCampoOpcional(ler, "Novo nome [" + b.getNome() + "]: ", 
            valor -> b.setNome(valor), b.getNome());

        editarCampoOpcional(ler, "Nova região [" + b.getRegiao() + "]: ", 
            valor -> b.setRegiao(valor), b.getRegiao());

        editarInteiro(ler, "Nova quantidade [" + b.getQuantidade() + "]: ", 
            valor -> b.setQuantidade(valor), b.getQuantidade());

        editarDecimal(ler, "Novo preço [" + String.format("%.2f", b.getPreco()) + "]: ", 
            valor -> b.setPreco(valor), b.getPreco());

        editarDecimal(ler, "Novo teor alcoólico [" + String.format("%.1f", b.getTeor()) + "]: ", 
            valor -> b.setTeor(valor), b.getTeor());

        editarCamposEspecificos(ler, b);

        new BebidaDAO().atualizar(b);
        Layout.sucesso("Bebida atualizada com sucesso!");
    }

    private static void editarCamposEspecificos(Scanner ler, Bebida b) {
        if (b instanceof Vinho) {
            Vinho v = (Vinho) b;
            editarCampoOpcional(ler, "Tipo do vinho (tinto/branco/rosé) [" + v.getTipo() + "]: ", 
                valor -> v.setTipo(valor), v.getTipo());
        } else if (b instanceof Espumante) {
            Espumante e = (Espumante) b;
            editarCampoOpcional(ler, "Classificação (brut/demi-sec/extra-dry) [" + e.getClassificacao() + "]: ", 
                valor -> e.setClassificacao(valor), e.getClassificacao());
        } else if (b instanceof Uisque) {
            Uisque u = (Uisque) b;
            editarCampoOpcional(ler, "Tipo (single malt/blended/blended malt/bourbon/tennessee) [" + u.getTipo() + "]: ", 
                valor -> u.setTipo(valor), u.getTipo());
            editarInteiro(ler, "Idade em anos [" + u.getIdade() + "]: ", 
                valor -> u.setIdade(valor), u.getIdade());
        }
    }

    private static void editarCampoOpcional(Scanner ler, String prompt, 
                                            java.util.function.Consumer<String> setter, String valorAtual) {
        Layout.prompt(prompt);
        String entrada = ler.nextLine().trim();
        if (!entrada.isEmpty()) {
            try {
                setter.accept(entrada);
            } catch (IllegalArgumentException e) {
                Layout.aviso("Valor ignorado: " + e.getMessage());
            }
        }
    }

    private static void editarInteiro(Scanner ler, String prompt, 
                                       java.util.function.Consumer<Integer> setter, int valorAtual) {
        Layout.prompt(prompt);
        String entrada = ler.nextLine().trim();
        if (!entrada.isEmpty()) {
            try {
                int valor = Integer.parseInt(entrada);
                setter.accept(valor);
            } catch (NumberFormatException e) {
                Layout.aviso("Valor ignorado: entrada inválida.");
            } catch (IllegalArgumentException e) {
                Layout.aviso("Valor ignorado: " + e.getMessage());
            }
        }
    }

    private static void editarDecimal(Scanner ler, String prompt, 
                                       java.util.function.Consumer<Double> setter, double valorAtual) {
        Layout.prompt(prompt);
        String entrada = ler.nextLine().trim().replace(",", ".");
        if (!entrada.isEmpty()) {
            try {
                double valor = Double.parseDouble(entrada);
                setter.accept(valor);
            } catch (NumberFormatException e) {
                Layout.aviso("Valor ignorado: entrada inválida.");
            } catch (IllegalArgumentException e) {
                Layout.aviso("Valor ignorado: " + e.getMessage());
            }
        }
    }
}
