package edu.frc.utn.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;



@Data
@AllArgsConstructor
public class RaceResult {
    private Integer id;
    private Integer season;
    private Integer round;
    private String grandPrix;
    private String date;
    private Driver driver;
    private String team;
    private Integer grid;
    private Integer position;
    private Integer laps;
    private Integer timeMs;
    private Integer points;
    private String status;

    public int calculatePositionsGains() {
        if ("DNF".equals(this.status))
            return 0;
        return this.grid - this.position;
    }

    public boolean isPodium() {
        return this.position >= 1 && this.position <= 3;
    }
    public boolean isWinner() {
        return this.position == 1;
    }
}
