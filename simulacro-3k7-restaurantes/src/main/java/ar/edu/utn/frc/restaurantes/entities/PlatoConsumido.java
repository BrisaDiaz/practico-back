package ar.edu.utn.frc.restaurantes.entities;

import java.math.BigDecimal;
import java.math.RoundingMode;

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
    @Column(nullable = false, precision = 10, scale = 2) 
    private BigDecimal precio;
    private Integer cantidad;

    public BigDecimal getGastoTotal() {
        BigDecimal cantidadBd = new BigDecimal(this.cantidad);

        BigDecimal total = this.precio.multiply(cantidadBd);

        if (this.cantidad > 3) {
            BigDecimal factorDescuento = new BigDecimal("0.10");

            BigDecimal montoDescuento = total.multiply(factorDescuento);

            total = total.subtract(montoDescuento);
        }

        return total.setScale(2, RoundingMode.HALF_UP);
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
