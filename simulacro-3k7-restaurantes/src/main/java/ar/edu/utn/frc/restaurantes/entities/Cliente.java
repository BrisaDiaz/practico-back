package ar.edu.utn.frc.restaurantes.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(unique = true, nullable = false, length = 20)
    private String dni;
    @Column(nullable = false, length = 100)
    private String nombre;
    @Column(nullable = false, length = 150)
    private String email;
    @Column(nullable = false, length = 30)
    private String telefono;
    @Column(nullable = false, length = 200)
    private String direccion;

    @ManyToOne(fetch = FetchType.EAGER)
    @ToString.Exclude
    @JoinColumn(name="sucursal_id", nullable=false)
    private Sucursal sucursal;

    @OneToMany(fetch = FetchType.EAGER, mappedBy = "cliente")
    @ToString.Exclude
    private List<PlatoConsumido> consumos;

    public Double getGastoTotal() {
        return consumos.stream().mapToDouble(PlatoConsumido::getGastoTotal).sum();
    }

    public void addConsumo(PlatoConsumido plato) {
        if (this.consumos == null) {
            this.consumos = new ArrayList<>();
        }
        this.consumos.add(plato); // Añade a la colección de Cliente (lado One)
        plato.setCliente(this);   // Establece el FK en PlatoConsumido (lado Many)
    }

    @Override
    public String toString() {
        return String.format("- Nombre: %s\n- DNI: %s\n- Email: %s\n- Teléfono: %s\n- Dirección: %s",
                nombre, dni, email, telefono, direccion);
    }
}
