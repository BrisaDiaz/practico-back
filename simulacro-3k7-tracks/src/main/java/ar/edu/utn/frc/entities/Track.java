package ar.edu.utn.frc.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TRACKS")
@AllArgsConstructor
@NoArgsConstructor
@Builder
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
    @ManyToOne(fetch = FetchType.LAZY)
    private Album album; 

    public String getFormattedDuration() {
        if (miliseconds == 0) {
             return "0:00:00.000";
        }
        
        Integer totalSeconds = miliseconds / 1000;
        
        // Conversión y resto
        Integer hours = totalSeconds / 3600;
        Integer minutes = (totalSeconds % 3600) / 60;
        Integer seconds = totalSeconds % 60;
        Integer remainingMillis = miliseconds % 1000;

        // Formato H:MM:SS.mmm
        return String.format("%d:%02d:%02d.%03d",
                hours,
                minutes,
                seconds,
                remainingMillis);
    }

    @Override
    public String toString() {
        return "Track{" +
                "id=" + id +
                ", miliseconds=" + miliseconds +
                '}';
    }
}
