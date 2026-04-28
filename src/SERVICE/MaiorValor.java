package SERVICE;

import java.util.List;
import java.util.Comparator;

import MODEL.Bebida;
import UTIL.Layout;

public class MaiorValor {

    private MaiorValor() {}

    public static void maisCaro(List<Bebida> bebidas) {
        if (bebidas.isEmpty()) {
            Layout.aviso("Nenhuma bebida cadastrada.");
            return;
        }

        Bebida maisCara = bebidas.stream()
                .max(Comparator.comparingDouble(Bebida::getPreco))
                .orElseThrow();

        Layout.cabecalhoPequeno("BEBIDA MAIS CARA");
        maisCara.exibir();
    }
}
