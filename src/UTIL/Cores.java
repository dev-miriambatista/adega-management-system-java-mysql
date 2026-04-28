package UTIL;

/** Códigos ANSI de escape para formatação no terminal. */
public final class Cores {

    private Cores() {}

    // Estilos
    public static final String RESET    = "\u001B[0m";
    public static final String BOLD     = "\u001B[1m";

    // Cores normais
    public static final String VERDE    = "\u001B[32m";
    public static final String AZUL     = "\u001B[34m";

    // Cores brilhantes
    public static final String VERMELHO_B = "\u001B[91m";
    public static final String VERDE_B    = "\u001B[92m";
    public static final String AMARELO_B  = "\u001B[93m";
    public static final String AZUL_B     = "\u001B[94m";
    public static final String ROXO_B     = "\u001B[95m";
    public static final String LARANJA_B  = "\u001B[38;5;214m";
}
