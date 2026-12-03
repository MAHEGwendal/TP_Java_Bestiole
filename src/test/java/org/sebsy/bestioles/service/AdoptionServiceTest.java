package org.sebsy.bestioles.service;

import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AdoptionServiceTest {

    @Test
    void adopterUtiliseLaDateDeParis() {
        List<String> messages = new ArrayList<>();

        Clock clock = Clock.fixed(Instant.parse("2026-12-31T23:30:00Z"), ZoneId.of("Europe/Paris"));
        AdoptionService service = new AdoptionService((to, msg) -> messages.add(to + " <- " + msg), clock);

        LocalDate date = service.adopter("Médor", "mahegwendal@gmail.com");

        assertEquals(LocalDate.of(2027, 1, 1), date);
        assertEquals(List.of("mahegwendal@gmail.com <- Adoption de Médor confirmée le 01/01/2027"), messages);
    }
}
