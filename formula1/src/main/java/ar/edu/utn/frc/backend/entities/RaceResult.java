package ar.edu.utn.frc.backend.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
@Table(name = "RACE_RESULTS")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RaceResult {
    @Id
    private Integer id;
    private Integer season;
    private Integer round;
    @JoinColumn(name="grand_prix")
    @ManyToOne(fetch= FetchType.LAZY)
    private GrandPrix grandPrix;
    private LocalDate date;
    @ManyToOne(fetch= FetchType.LAZY)
    private Driver driver;
    @ManyToOne(fetch= FetchType.LAZY)
    private Team team;
    private Integer grid;
    private Integer position;
    private Integer laps;
    @Column(name="time_ms")
    private Integer timeMs;
    private Integer points;
    private String status;

    public int getPositionsGains() {
        if (isNotFinish())
            return 0;
        return this.grid - this.position;
    }

    public boolean isPodium() {
        if (isNotFinish())
            return false;
        return this.position >= 1 && this.position <= 3;
    }

    public boolean isWinner() {
        if (isNotFinish())
            return false;
        return this.position == 1;
    }

    public boolean isFinish() {
        return "Finished".equals(this.status);
    }
    public boolean isNotFinish() {
        return "DNF".equals(this.status);
    }
}
