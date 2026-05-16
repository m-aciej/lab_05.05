package org.example.lab_05_05.data;

import org.example.lab_05_05.model.Adres;
import org.example.lab_05_05.model.Osoba;
import org.example.lab_05_05.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class SampleDataLoader implements CommandLineRunner {
    private final PersonRepository personRepository;

    public SampleDataLoader(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Adres adres1 = new Adres();
        adres1.setUlica("Mickiewicza 10");
        adres1.setMiasto("Katowice");
        adres1.setKodPocztowy("40-001");

        Osoba osoba1 = new Osoba();
        osoba1.setImie("Jan");
        osoba1.setNazwisko("Kowalski");
        osoba1.setAdres(adres1);

        Adres adres2 = new Adres();
        adres2.setUlica("Kościuszki 25");
        adres2.setMiasto("Kraków");
        adres2.setKodPocztowy("30-105");

        Osoba osoba2 = new Osoba();
        osoba2.setImie("Anna");
        osoba2.setNazwisko("Nowak");
        osoba2.setAdres(adres2);

        Adres adres3 = new Adres();
        adres3.setUlica("Słoneczna 7");
        adres3.setMiasto("Wrocław");
        adres3.setKodPocztowy("50-002");

        Osoba osoba3 = new Osoba();
        osoba3.setImie("Piotr");
        osoba3.setNazwisko("Wiśniewski");
        osoba3.setAdres(adres3);

        personRepository.save(osoba1);
        personRepository.save(osoba2);
        personRepository.save(osoba3);
    }
}
