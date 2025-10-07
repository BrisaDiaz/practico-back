package utnfc.isi.back.app;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Persona {
    private String documento;
    private String nombre;
    private String apellido;
    private Integer edad;
    private String ciudad;

    @Override
    public String toString() {
        return String.format("[Doc: %s] %s %s (%d años) - Ciudad: %s",
                documento, nombre, apellido, edad, ciudad);
    }
}
