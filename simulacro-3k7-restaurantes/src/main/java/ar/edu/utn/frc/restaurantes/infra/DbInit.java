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

  // Configuraciones de la base de datos H2 en memoria
  private static final String URL = "jdbc:h2:mem:restaurantes;DB_CLOSE_DELAY=-1";
  private static final String USER = "sa";
  private static final String PASS = "";

  // Directorio y nombre del script SQL
  // Nota: Asegúrate de que este archivo exista en la ruta especificada.
  private static final String DDL_SCRIPT_PATH = "src/main/resources/sql/script_ddl.sql";

  private DbInit() {
    // Constructor privado para evitar instanciación (clase utilitaria)
  }

  /**
   * Inicializa la base de datos: establece la conexión y ejecuta el script DDL.
   * @throws SQLException Si ocurre un error de base de datos.
   * @throws IOException Si ocurre un error al leer el archivo SQL.
   */
  public static void run() throws SQLException, IOException {
    System.out.println("Iniciando la base de datos H2...");
    try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
      // Ejecutar el script DDL para crear tablas.
      exec(conn, DDL_SCRIPT_PATH);
      System.out.println("Tablas creadas exitosamente.");

    } catch (Exception e) {
      System.err.println("Error durante la inicialización de la base de datos:");
      e.printStackTrace();
      throw e;
    }
  }

  /**
   * Lee y ejecuta el contenido de un archivo SQL.
   * @param conn Conexión activa a la base de datos.
   * @param file Ruta al archivo SQL.
   * @throws IOException Si no se puede leer el archivo.
   * @throws SQLException Si falla la ejecución del SQL.
   */
  private static void exec(Connection conn, String file) throws IOException, SQLException {
    // 1. Leer todo el contenido del archivo como una sola cadena.
    String sql = Files.readString(Path.of(file), StandardCharsets.UTF_8);
    
    // 2. Ejecutar la cadena SQL.
    // H2 permite ejecutar múltiples comandos DDL separados por punto y coma (;) en un solo Statement.
    try (Statement st = conn.createStatement()) { 
      st.execute(sql); 
    }
  }
}
