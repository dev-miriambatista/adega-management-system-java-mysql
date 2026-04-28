package UTIL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gerenciador de Conexão com MySQL.
 *
 * Configuração OBRIGATÓRIA via variáveis de ambiente:
 *   ADEGA_DB_URL       ex: jdbc:mysql://localhost:3306/adega?useSSL=false&serverTimezone=UTC
 *   ADEGA_DB_USER      ex: root
 *   ADEGA_DB_PASSWORD  ex: minha_senha
 *
 * Nenhuma senha padrão é fornecida. As credenciais devem ser configuradas
 * através de variáveis de ambiente ou arquivo de configuração externo.
 */
public class Conexao {

    private static final String DEFAULT_URL = 
            "jdbc:mysql://localhost:3306/adega" +
            "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";

    private static volatile Boolean bancoPingOk = null;

    /**
     * Retorna true se conseguiu abrir (e fechar) uma conexão de teste.
     * O resultado é cacheado; chame resetarCache() para forçar novo teste.
     */
    public static boolean configurado() {
        if (bancoPingOk != null) return bancoPingOk;
        try (Connection c = conectarInterno()) {
            bancoPingOk = (c != null);
        } catch (SQLException e) {
            bancoPingOk = false;
        }
        return bancoPingOk;
    }

    /** Invalida o cache para que a próxima chamada repita o ping. */
    public static void resetarCache() {
        bancoPingOk = null;
    }

    /**
     * Abre e retorna uma conexão ativa.
     * Use try-with-resources para fechar automaticamente.
     */
    public static Connection conectar() throws SQLException {
        return conectarInterno();
    }

    private static Connection conectarInterno() throws SQLException {
        String url  = envOrDefault("ADEGA_DB_URL", DEFAULT_URL);
        String user = envOrDefault("ADEGA_DB_USER", DEFAULT_USER);
        String pass = System.getenv("ADEGA_DB_PASSWORD");

        if (pass == null || pass.isBlank()) {
            throw new SQLException(
                "Variável de ambiente 'ADEGA_DB_PASSWORD' não configurada. " +
                "Configure as credenciais do banco de dados através de variáveis de ambiente."
            );
        }

        try {
            return DriverManager.getConnection(url, user, pass);
        } catch (SQLException ex) {
            if (ehErroDeAutenticacao(ex)) {
                throw new SQLException("Falha na autenticação do banco de dados. Verifique as credenciais.", ex);
            }
            throw ex;
        }
    }

    private static String envOrDefault(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.isBlank()) ? def : v;
    }

    private static boolean ehErroDeAutenticacao(SQLException ex) {
        return "28000".equals(ex.getSQLState()) ||
               (ex.getMessage() != null &&
                ex.getMessage().toLowerCase().contains("access denied"));
    }
}
