package SERVICE;

import java.util.List;

import MODEL.Bebida;
import UTIL.Layout;

public class ValorTotal {

    private ValorTotal() {}

    public static void valorTotal(List<Bebida> bebidas) {
        if (bebidas.isEmpty()) {
            Layout.aviso("Nenhuma bebida cadastrada.");
            return;
        }

        double total = 0;
        for (Bebida b : bebidas) {
            total += b.getPreco() * b.getQuantidade();
        }

        Layout.cabecalhoPequeno("VALOR TOTAL");
        Layout.destaque(String.format("💰 Total em estoque: R$ %.2f", total));
    }
}
