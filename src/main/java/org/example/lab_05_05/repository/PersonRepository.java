package org.example.lab_05_05.repository;

import org.example.lab_05_05.model.Osoba;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Osoba, Long> {
}
