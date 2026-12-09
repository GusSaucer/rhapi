package br.senac.rhapi.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Conexao {
    private static final String URL =
            "jdbc:postgresql://aws-0-us-west-2.pooler.supabase.com:5432/postgres?sslmode=require";
    private static final String USUARIO = "postgres.eavujrnsxsozlwruzbfe";
    private static final String SENHA = "aulaBotafogo26";
    public static Connection getConexao() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}