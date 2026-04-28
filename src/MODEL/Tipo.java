package MODEL;

public enum Tipo {
    VINHO,
    ESPUMANTE,
    UISQUE;

    public static Tipo fromString(String valor) {
        if (valor == null) return null;
        return Tipo.valueOf(valor.trim().toUpperCase());
    }
}
