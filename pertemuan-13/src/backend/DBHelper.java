package backend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Konfigurasi terpusat koneksi PostgreSQL lokal. */
public final class DBHelper {
    private static final String URL = "jdbc:postgresql://localhost:5432/dbperpuspbo";
    private static final String USER = "postgres";
    private static final String PASSWORD = "farhanlah"; // Ganti sesuai password PostgreSQL lokal.

    private DBHelper() { }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
