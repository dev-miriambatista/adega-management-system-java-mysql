package UTIL;

/**
 * Exceção personalizada do projeto Adega.
 * Use para sinalizar erros de regra/entrada e permitir
 * que a aplicação trate tudo de forma padronizada.
 */
public class AdegaException extends RuntimeException {

    public AdegaException(String message) {
        super(message);
    }

    public AdegaException(String message, Throwable cause) {
        super(message, cause);
    }
}
