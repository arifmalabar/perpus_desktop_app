/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpus_app.config;
import java.sql.*;
import org.postgresql.ds.PGSimpleDataSource;

/**
 *
 * @author arif
 */
public class ConnectDB {
    public static Connection koneksi() throws Exception
    {
        PGSimpleDataSource psql = new PGSimpleDataSource();
        psql.setUser("postgres");
        psql.setPassword("arif");
        psql.setUrl("jdbc:postgresql://localhost:5432/perpus_app");
        return psql.getConnection();
    }
}
