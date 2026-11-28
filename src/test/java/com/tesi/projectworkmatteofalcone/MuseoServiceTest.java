package com.tesi.projectworkmatteofalcone;

import com.tesi.projectworkmatteofalcone.model.Evento;
import com.tesi.projectworkmatteofalcone.model.Feedback;
import com.tesi.projectworkmatteofalcone.model.Prenotazione;
import com.tesi.projectworkmatteofalcone.service.MuseoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class MuseoServiceTest {

    @Autowired
    MuseoService service;

    @Test
    void datiInizialiCaricati() {
        assertEquals(3, service.getOpere().size());
        assertEquals(2, service.getEventi().size());
    }

    @Test
    void prenotazioneRiduceIPostiDisponibili() {
        Prenotazione p = service.prenota(new Prenotazione(null, 1L, "Mario", "mario@test.it", 3));
        assertNotNull(p.id());
        Evento e = service.getEventi().stream().filter(x -> x.id() == 1L).findFirst().orElseThrow();
        assertEquals(17, e.postiDisponibili());
        assertEquals(1L, service.statistiche().get("totalePrenotazioni"));
    }

    @Test
    void postiEsauritiRifiutati() {
        assertThrows(IllegalArgumentException.class,
                () -> service.prenota(new Prenotazione(null, 1L, "Mario", "mario@test.it", 21)));
    }

    @Test
    void votoNonValidoRifiutato() {
        assertThrows(IllegalArgumentException.class,
                () -> service.aggiungiFeedback(new Feedback(null, "Anna", 6, "x")));
    }
}
