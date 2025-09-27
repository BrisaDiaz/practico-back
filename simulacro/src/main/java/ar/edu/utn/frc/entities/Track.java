package ar.edu.utn.frc.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TRACKS")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Track {
    @Id
    @Column(name="track_id")
    private Integer id;
    private String name;
    private Integer miliseconds;
    @ManyToMany(fetch= FetchType.LAZY)
    private List<Artist> artists;
    @ManyToMany(fetch= FetchType.LAZY)
    private List<Composer> composers;
    @ManyToOne(fetch= FetchType.LAZY)
    private Genre genre;
    @ManyToOne(fetch= FetchType.LAZY)
    private MediaType mediaType;

    // Un Track pertenece a un solo Album (ManyToOne)
    @ManyToOne(fetch = FetchType.LAZY)
    private Album album; 

     // Método para obtener los minutos
    public int getMinutes() {
        return miliseconds / 60000;
    }

    // Método para obtener los segundos (sin incluir minutos)
    public int getSeconds() {
        return (miliseconds % 60000) / 1000;
    }

    // Método para obtener las fracciones de segundo (en milisegundos)
    public int getMillis() {
        return miliseconds % 1000;
    }

    // Método para establecer el tiempo usando minutos, segundos y milisegundos
    public void setTime(int minutes, int seconds, int millis) {
        this.miliseconds = (minutes * 60000) + (seconds * 1000) + millis;
    }

    // Método para obtener una representación formateada del tiempo
    public String getFormattedTime() {
        return String.format("%d:%02d.%03d", getMinutes(), getSeconds(), getMillis());
    }

    @Override
    public String toString() {
        return "Track{" +
                "id=" + id +
                ", miliseconds=" + miliseconds +
                '}';
    }
}
