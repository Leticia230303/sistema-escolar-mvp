package br.com.escola.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {

    private static final String URL = "jdbc:postgresql://localhost:5432/sistema_escolar";
    private static final String USUARIO = "postgres";
    private static final String SENHA = "postgres123";

    public Connection abrirConexao() throws SQLException, ClassNotFoundException {
    	Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}