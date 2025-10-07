package ar.edu.utn.frc.restaurantes.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String dni;
    private String nombre;
    private String email;
    private String telefono;
    private String direccion;
    @ManyToOne(fetch = FetchType.LAZY)
    private Sucursal sucursal;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cliente")
    private List<PlatoConsumido> consumos;

    public Double getGastoTotal() {
        return consumos.stream().mapToDouble(PlatoConsumido::getGastoTotal).sum();
    }

    @Override
    public String toString() {
        return String.format("- Nombre: %s\n- DNI: %s\n- Email: %s\n- Teléfono: %s\n- Dirección: %s",
                nombre, dni, email, telefono, direccion);
    }
}
