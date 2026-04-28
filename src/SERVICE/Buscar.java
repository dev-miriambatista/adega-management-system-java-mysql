package SERVICE;

import java.util.List;
import java.util.Scanner;

import MODEL.Bebida;
import UTIL.Layout;

public class Buscar {

    private Buscar() {}

    public static void buscar(Scanner ler, List<Bebida> bebidas) {
        Layout.cabecalhoPequeno("BUSCAR");
        Layout.prompt("Nome (ou parte): ");
        String termo = ler.nextLine().trim();

        if (termo.isEmpty()) {
            Layout.erro("Digite ao menos um caractere para buscar.");
            return;
        }

        String lower = termo.toLowerCase();
        boolean achou = false;

        for (Bebida b : bebidas) {
            if (b.getNome().toLowerCase().contains(lower)) {
                b.exibir();
                Layout.divisorBebida();
                achou = true;
            }
        }

        if (!achou) {
            Layout.aviso("Nenhuma bebida encontrada para \"" + termo + "\".");
        }
    }
}
