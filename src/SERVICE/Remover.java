package SERVICE;

import java.util.List;
import java.util.Scanner;

import REPOSITORY.BebidaDAO;
import MODEL.Bebida;
import UTIL.Layout;

public class Remover {

    private Remover() {}

    public static void remover(Scanner ler, List<Bebida> bebidas) {
        Layout.cabecalhoPequeno("REMOVER");

        if (bebidas.isEmpty()) {
            Layout.aviso("Nenhuma bebida cadastrada.");
            return;
        }

        for (Bebida b : bebidas) {
            Layout.destaque("[" + b.getId() + "] " + b.getNome() + " (" + b.getCategoria() + ")");
        }

        Layout.prompt("ID para remover (0 para cancelar): ");
        int id;
        try {
            id = Integer.parseInt(ler.nextLine().trim());
            if (id == 0) return;
        } catch (NumberFormatException e) {
            Layout.erro("ID inválido.");
            return;
        }

        Bebida alvo = bebidas.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        if (alvo == null) {
            Layout.aviso("Bebida não encontrada.");
            return;
        }

        Layout.prompt("Confirma remover \"" + alvo.getNome() + "\"? (s/n): ");
        if (!ler.nextLine().trim().equalsIgnoreCase("s")) {
            Layout.aviso("Remoção cancelada.");
            return;
        }

        new BebidaDAO().deletar(id);
        bebidas.remove(alvo);
        Layout.sucesso("\"" + alvo.getNome() + "\" removido com sucesso!");
    }
}
