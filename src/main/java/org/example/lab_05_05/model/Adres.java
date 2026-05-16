package org.example.lab_05_05.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "adresy")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Adres {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ulica;
    private String miasto;
    private String kodPocztowy;
}
