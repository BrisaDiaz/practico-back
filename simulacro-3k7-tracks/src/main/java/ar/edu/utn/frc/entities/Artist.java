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
@Table(name = "ARTISTS")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Artist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="artist_id")
    private Integer id;
    private String name;
    
    // Relación Bidireccional 1: Tracks donde el artista es el intérprete
    // mappedBy="artists" apunta al campo 'artists' en la entidad Track.
    @ManyToMany(mappedBy = "artists", fetch = FetchType.LAZY)
    private List<Track> performedTracks;

    @Override
    public String toString() {
        return "Artist{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
