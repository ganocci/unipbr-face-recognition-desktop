package br.gov.mma.facerec.db;

import br.gov.mma.facerec.config.AppConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    public static Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(AppConfig.DB_URL_DATABASE);
        connection.createStatement().execute("PRAGMA foreign_keys = ON");
        return connection;
    }
}
