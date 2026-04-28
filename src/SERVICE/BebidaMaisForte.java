package SERVICE;

import java.util.List;
import java.util.Comparator;
import java.util.Optional;

import MODEL.Bebida;
import UTIL.Layout;

public class BebidaMaisForte {

    private BebidaMaisForte() {}

    public static void bebidasMaisFortes(List<Bebida> bebidas) {
        Layout.cabecalhoPequeno("MAIS FORTES POR CATEGORIA");

        boolean encontrou = false;
        for (String[] cat : new String[][]{
                {"Vinho",     "🍷"},
                {"Espumante", "🥂"},
                {"Uisque",    "🥃"}
        }) {
            Optional<Bebida> mais = bebidas.stream()
                    .filter(b -> b.getCategoria().equals(cat[0]))
                    .max(Comparator.comparingDouble(Bebida::getTeor));

            if (mais.isPresent()) {
                Bebida b = mais.get();
                Layout.destaque(String.format("%s %-25s  %.1f%%",
                        cat[1], b.getNome(), b.getTeor()));
                encontrou = true;
            }
        }

        if (!encontrou) Layout.aviso("Nenhuma bebida cadastrada.");
    }
}
