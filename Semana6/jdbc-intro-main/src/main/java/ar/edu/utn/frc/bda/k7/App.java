package ar.edu.utn.frc.bda.k7;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        try {
            Class.forName("org.h2.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver no encontrado");
            System.exit(1);
        }
        String cs = "jdbc:h2:./data/sakila";
        String queryGetAll = "SELECT * FROM FILM";
        String queryGetByID = "SELECT * FROM FILM WHERE FILM_ID = ?"; // "?" significa que requiere de un parámetro
        int idABuscar = 25;
        try (Connection conn = DriverManager.getConnection(cs, "sa", "");// Crea una conección con la BD
                // Statement stmt = conn.createStatement(queryGetAll); // Creamos un objeto statement para ejecutar queries en la BD (no soporta parámetros)
                // ResultSet rs = stmt.executeQuery(queryGetAll); // Ejecuta una query
                PreparedStatement stmt = conn.prepareStatement(queryGetByID); // Creamos un objeto statement para ejecutar queries en la BD con parámetros
        ) {
            conn.setAutoCommit(false); // le indicio que no se ejecute un commit de manera automatica si no que debe de hacerse manualmente
            stmt.setInt(1, idABuscar); // setea la posición del parámetro y su valor
            
            // exacuteUpdate() se utiliza cuando las queries que actualizan datos nos devuelve un entrio indicando cuantas filas fueron afectadas
            try (ResultSet rs = stmt.executeQuery();) {
                // Itero sobre cada fila de la tabla resultado
                while (rs.next()) {
                    int id = rs.getInt("FILM_ID"); // Obtengo el valor de la columna "FILM_ID" de la fila actual
                    String title = rs.getString("TITLE");
                    System.out.println("ID: " + id + " Título: " + title);
                }
                conn.commit(); // hago manualmente el commit
            } 

        } catch (SQLException e) {
            System.out.println("Error en ejecución: " + e.getMessage());
        } 
    }
}
