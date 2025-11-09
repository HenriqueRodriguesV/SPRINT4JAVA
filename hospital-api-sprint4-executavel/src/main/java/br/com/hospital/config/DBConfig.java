package br.com.hospital.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DBConfig {

    // Configuração para H2 (Banco de dados em memória para testes)
    private static final String DB_URL_H2 = "jdbc:h2:mem:hospital;DB_CLOSE_DELAY=-1";
    private static final String DB_USER_H2 = "sa";
    private static final String DB_PASSWORD_H2 = "";

    // Configuração para Oracle DB
    private static final String DB_URL_ORACLE = "jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl";
    private static final String DB_USER_ORACLE = "rm562917";
    private static final String DB_PASSWORD_ORACLE = "180906";

    // Variável para alternar entre os bancos de dados
    private static final boolean USE_ORACLE = true; // Mude para 'true' para usar Oracle

    private static final String DB_URL = USE_ORACLE ? DB_URL_ORACLE : DB_URL_H2;
    private static final String DB_USER = USE_ORACLE ? DB_USER_ORACLE : DB_USER_H2;
    private static final String DB_PASSWORD = USE_ORACLE ? DB_PASSWORD_ORACLE : DB_PASSWORD_H2;
    private static boolean initialized = false;

    public static Connection getConnection() throws SQLException {
        if (USE_ORACLE) {
            // Carrega o driver Oracle
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver JDBC do Oracle não encontrado. Certifique-se de que o JAR está no classpath.", e);
            }
        } else {
            // Carrega o driver H2
            try {
                Class.forName("org.h2.Driver");
            } catch (ClassNotFoundException e) {
                throw new SQLException("Driver JDBC do H2 não encontrado.", e);
            }
        }

        Connection conexao = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

        if (!initialized && !USE_ORACLE) {
            // Apenas inicializa o banco de dados H2 (em memória)
            initializeDatabase(conexao);
            initialized = true;
        }

        return conexao;
    }

    private static void initializeDatabase(Connection conexao) {
        try (java.sql.Statement stmt = conexao.createStatement()) {
            // Leitura do script SQL para inicialização
            String sql = new String(Files.readAllBytes(Paths.get("src/main/resources/init.sql")));
            stmt.execute(sql);
            System.out.println("Banco de dados H2 inicializado com sucesso.");
        } catch (Exception e) {
            System.err.println("Erro ao inicializar o banco de dados: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
