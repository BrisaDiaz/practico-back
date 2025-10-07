package ar.edu.utn.frc.restaurantes.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "plato_consumido")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PlatoConsumido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 100)
    private String nombre;
    @Column(nullable = false, length = 50)
    private CategoriaPlatoEnum categoria;
    @Column(nullable = false)
    private Double precio;
    private Integer cantidad;

    public Double getGastoTotal() {
        Double total = precio * cantidad;

        if (cantidad > 3) {
            return total - (0.1 * total);
        }
        return total;
    }
    
    @Override
    public String toString() {
        return String.format(
            "- Nombre del plato: %s\n- Categoría: %s\n- Precio Unitario: $%.2f\n- Cantidad consumida: %d\n- Gasto Total (con desc.): $%.2f",
            nombre, 
            categoria, 
            precio, 
            cantidad, 
            getGastoTotal()
        );
    }
}
