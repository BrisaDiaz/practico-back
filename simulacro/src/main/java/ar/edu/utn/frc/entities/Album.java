package ar.edu.utn.frc.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ALBUMS")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Album {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="album_id")
    private Integer id;
    private String name;
    
    // Un Album tiene muchos Tracks (OneToMany)
    // mappedBy="album" indica que el campo de unión está en la clase Track.
    // Esto hace que la relación sea bidireccional y evita que Hibernate cree una tabla de unión innecesaria.
    @OneToMany(mappedBy = "album", fetch = FetchType.LAZY)
    private List<Track> tracks;

     // Obtener duración total en milisegundos
    public int totalMiliseconds() {
        return tracks.stream().mapToInt(Track::getMiliseconds).sum();
    }

    // Obtener las horas totales
    public int getHours() {
        return totalMiliseconds() / 3600000;
    }

    // Obtener los minutos (sin incluir horas)
    public int getMinutes() {
        return (totalMiliseconds() % 3600000) / 60000;
    }

    // Obtener los segundos (sin incluir horas ni minutos)
    public int getSeconds() {
        return (totalMiliseconds() % 60000) / 1000;
    }

    // Obtener los milisegundos restantes
    public int getMillis() {
        return totalMiliseconds() % 1000;
    }

    // Obtener una representación formateada del tiempo total
    public String getFormattedDuration() {
        return String.format("%d:%02d:%02d.%03d",
                getHours(),
                getMinutes(),
                getSeconds(),
                getMillis());
    }
    
    @Override
    public String toString() {
        return "Album{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", tracks=" + tracks +
                '}';
    }
}
