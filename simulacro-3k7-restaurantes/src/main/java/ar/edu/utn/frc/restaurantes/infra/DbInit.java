package ar.edu.utn.frc.restaurantes.infra;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class DbInit {

  // Se corrige la URL para que coincida exactamente con la que usa Hibernate
  private static final String URL = "jdbc:h2:mem:./data/restaurantes;DB_CLOSE_DELAY=-1";
  private static final String USER = "sa";
  private static final String PASS = "";

  private static final String DDL_SCRIPT_PATH = "src/main/resources/sql/script_ddl.sql";

  private DbInit() {
  }

  public static void run() throws SQLException, IOException {
    System.out.println("Iniciando la base de datos H2 en: " + URL);
    try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
      exec(conn, DDL_SCRIPT_PATH);
      System.out.println("Tablas creadas exitosamente.");
    } catch (Exception e) {
      System.err.println("Error durante la inicialización de la base de datos:");
      e.printStackTrace();
      throw e;
    }
  }

  private static void exec(Connection conn, String file) throws IOException, SQLException {
    String sql = Files.readString(Path.of(file), StandardCharsets.UTF_8);
    String[] statements = sql.split(";");

    try (Statement st = conn.createStatement()) {
      for (String statement : statements) {
        String trimmedStatement = statement.trim();
        if (!trimmedStatement.isEmpty()) {
          st.executeUpdate(trimmedStatement);
        }
      }
    }
  }
}
