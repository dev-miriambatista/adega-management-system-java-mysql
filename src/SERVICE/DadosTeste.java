package SERVICE;

import java.util.List;

import MODEL.Bebida;
import MODEL.Espumante;
import MODEL.Uisque;
import MODEL.Vinho;
import VIEW.Historia;

/** Dados de demonstração carregados quando o banco não está disponível. */
public class DadosTeste {

    private DadosTeste() {}

    public static void carregar(List<Bebida> bebidas) {

        // --- VINHOS ---
        Vinho v1 = new Vinho("Cabernet Sauvignon", "Chile",     10,  89.90, 13.5, "tinto");
        Vinho v2 = new Vinho("Chardonnay Reserva", "Argentina",  5, 120.00, 12.0, "branco");
        Vinho v3 = new Vinho("Malbec Premium",     "Argentina",  8, 150.00, 14.5, "tinto");
        Vinho v4 = new Vinho("Rosé de Provence",   "França",     6, 180.00, 12.5, "rosé");

        // --- ESPUMANTES ---
        Espumante e1 = new Espumante("Chandon Brut",   "Brasil",  8,  95.00, 11.5, "brut");
        Espumante e2 = new Espumante("Moscatel Aurora", "Brasil", 12,  45.00,  7.5, "demi-sec");
        Espumante e3 = new Espumante("Moët & Chandon", "França",  3, 450.00, 12.0, "brut");
        Espumante e4 = new Espumante("Prosecco Zonin", "Itália", 10, 110.00, 11.0, "extra-dry");

        // --- UÍSQUES ---
        Uisque u1 = new Uisque("Johnnie Walker Black",   "Escócia",  4,  180.00, 40.0, "blended",      12);
        Uisque u2 = new Uisque("Macallan Sherry Oak",    "Escócia",  2,  950.00, 43.0, "single malt",  18);
        Uisque u3 = new Uisque("Jack Daniel's Old No.7", "EUA",     15,  160.00, 40.0, "tennessee",     4);
        Uisque u4 = new Uisque("Hibiki Harmony",         "Japão",    1, 1200.00, 43.0, "blended malt", 15);

        for (Bebida b : new Bebida[]{v1, v2, v3, v4, e1, e2, e3, e4, u1, u2, u3, u4}) {
            b.setHistoria(Historia.buscarHistoriaPadrao(b.getNome()));
            bebidas.add(b);
        }
    }
}
