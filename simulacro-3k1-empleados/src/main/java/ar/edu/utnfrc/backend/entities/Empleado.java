package ar.edu.utnfrc.backend.entities;

import java.time.LocalDate;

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

@Entity
@Table(name = "empleado")
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable=false)
    private String nombre;

    @Column(nullable=false)
    private Integer edad;

    @Column(name="fecha_ingreso", nullable=false)
    private LocalDate fechaIngreso;

    @Column(nullable=false)
    private Double salario;

    @Column(name="empleado_fijo", nullable=false)
    private Boolean empleadoFijo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="puesto_id")
    private Puesto puesto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="departamento_id")
    private Departamento departamento;

    public Double calcularSalarioFinal() {
        if (empleadoFijo) {
            return salario + 0.08 * salario;
        }
        return salario;
    }

    @Override
    public String toString() {
        return String.format("- Nombre: %s\n- Edad: %d\n- Fecha de ingreso: %s\n- Salario: %s\n- Emplado fijo: %s\n" + //
            "- Departamento: %s\n- Puesto: %s",
            nombre, edad, fechaIngreso, calcularSalarioFinal(), empleadoFijo ? "SI" : "NO",
            getDepartamento() != null ? getDepartamento().getNombre() : "[Error al Cargar]",
            getPuesto() != null ? getPuesto().getNombre() : "[Error al Cargar]");
    }
}