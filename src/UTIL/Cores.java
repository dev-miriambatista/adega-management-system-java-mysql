package UTIL;

public final class Cores {
    private Cores() {}
    public static final String RESET    = "\u001B[0m";
    public static final String BOLD     = "\u001B[1m";
    public static final String TERRACOTA = "\u001B[38;2;191;97;63m";
    public static final String TIJOLO    = "\u001B[38;2;115;37;20m";
    public static final String MARROM_R  = "\u001B[38;2;115;71;61m";
    public static final String BORDO_P   = "\u001B[38;2;38;5;5m";
    public static final String CORAL     = "\u001B[38;2;191;84;84m";
    public static final String BORDO    = TIJOLO;
    public static final String BORDO_B  = BOLD + TIJOLO;
    public static final String AZUL_B   = BOLD + TERRACOTA;
    public static final String ROXO_B   = CORAL;
    public static final String AZUL     = MARROM_R;
    public static final String VERDE_B  = "\u001B[92m";
    public static final String VERMELHO_B = "\u001B[91m";
    public static final String AMARELO_B  = "\u001B[93m";
}
