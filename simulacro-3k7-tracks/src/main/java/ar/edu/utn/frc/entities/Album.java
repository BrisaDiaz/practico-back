package ar.edu.utn.frc.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Builder;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ALBUMS")
@AllArgsConstructor
@NoArgsConstructor
@Builder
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
    public long getTotalMiliseconds() {
        if (tracks == null) return 0L;
        return tracks.stream()
            .mapToLong(Track::getMiliseconds)
            .sum();
    }

    public String getFormattedDuration() {
        long totalMillis = getTotalMiliseconds();

        if (totalMillis == 0) {
             return "0:00:00.000";
        }
        
        long totalSeconds = totalMillis / 1000;
        
        // Conversión y resto
        long hours = totalSeconds / 3600;
        long minutes = (totalSeconds % 3600) / 60;
        long seconds = totalSeconds % 60;
        long remainingMillis = totalMillis % 1000;

        // Formato H:MM:SS.mmm
        return String.format("%d:%02d:%02d.%03d",
                hours,
                minutes,
                seconds,
                remainingMillis);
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
