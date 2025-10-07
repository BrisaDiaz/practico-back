package ar.edu.utn.frc.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "COMPOSERS")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Composer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="composer_id")
    private Integer id;
    private String name;
    // Relación Bidireccional 2: Tracks donde el artista es el compositor
    // Mapeamos a la colección 'composers' en la entidad Track.
    @ManyToMany(mappedBy = "composers", fetch = FetchType.LAZY)
    private List<Track> composedTracks;

    @Override
    public String toString() {
        return "Composer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
