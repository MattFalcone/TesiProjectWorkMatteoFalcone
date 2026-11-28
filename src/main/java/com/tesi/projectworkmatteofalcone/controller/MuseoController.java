package com.tesi.projectworkmatteofalcone.controller;

import com.tesi.projectworkmatteofalcone.model.Feedback;
import com.tesi.projectworkmatteofalcone.model.Opera;
import com.tesi.projectworkmatteofalcone.model.Prenotazione;
import com.tesi.projectworkmatteofalcone.service.MuseoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api")
public class MuseoController {

    private final MuseoService service;

    public MuseoController(MuseoService service) {
        this.service = service;
    }

    @GetMapping("/opere")
    public List<Opera> opere() {
        return service.getOpere();
    }

    @GetMapping("/eventi")
    public List<Map<String, Object>> eventi() {
        return service.getEventi().stream().map(e -> Map.<String, Object>of(
                "id", e.id(),
                "titolo", e.titolo(),
                "data", e.data(),
                "postiTotali", e.postiTotali(),
                "postiDisponibili", e.postiDisponibili())).toList();
    }

    @PostMapping("/prenotazioni")
    @ResponseStatus(HttpStatus.CREATED)
    public Prenotazione prenota(@RequestBody Prenotazione richiesta) {
        return service.prenota(richiesta);
    }

    @GetMapping("/feedback")
    public List<Feedback> feedback() {
        return service.getFeedback();
    }

    @PostMapping("/feedback")
    @ResponseStatus(HttpStatus.CREATED)
    public Feedback aggiungiFeedback(@RequestBody Feedback f) {
        return service.aggiungiFeedback(f);
    }

    @GetMapping("/statistiche")
    public Map<String, Object> statistiche() {
        return service.statistiche();
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> badRequest(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("errore", e.getMessage()));
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> notFound(NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("errore", e.getMessage()));
    }
}
