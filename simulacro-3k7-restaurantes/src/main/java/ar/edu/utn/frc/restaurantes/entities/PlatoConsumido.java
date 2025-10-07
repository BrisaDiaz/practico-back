package ar.edu.utn.frc.restaurantes.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    private String nombre;
    private CategoriaPlatoEnum categoria;
    private Double precio;
    private Integer cantidad;
    @ManyToOne(fetch=FetchType.LAZY)
    private Cliente cliente;
    @ManyToOne(fetch=FetchType.LAZY)
    private Sucursal sucursal;

    public Double getGastoTotal() {
        Double total = precio * cantidad;

        if (cantidad > 3) {
            return total - (0.1*total);
        }
        return total;
    }

}
