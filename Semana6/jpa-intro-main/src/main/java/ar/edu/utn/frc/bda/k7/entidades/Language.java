package ar.edu.utn.frc.bda.k7.entidades;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "LANGUAGE")
@Data @NoArgsConstructor
public class Language {
    @Id
    @Column(name = "LANGUAGE_ID")
    private int id;

    @Column(name = "NAME")
    private String name;
}
