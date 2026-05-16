package org.example.lab_05_05.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "osoby")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Osoba {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String imie;
    private String nazwisko;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "adres_id", referencedColumnName = "id")
    private Adres adres;
}
