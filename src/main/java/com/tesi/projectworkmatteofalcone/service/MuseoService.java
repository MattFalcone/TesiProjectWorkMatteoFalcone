package com.tesi.projectworkmatteofalcone.service;

import com.tesi.projectworkmatteofalcone.entity.EventoEntity;
import com.tesi.projectworkmatteofalcone.entity.FeedbackEntity;
import com.tesi.projectworkmatteofalcone.entity.PrenotazioneEntity;
import com.tesi.projectworkmatteofalcone.entity.UtenteEntity;
import com.tesi.projectworkmatteofalcone.model.Evento;
import com.tesi.projectworkmatteofalcone.model.Feedback;
import com.tesi.projectworkmatteofalcone.model.Opera;
import com.tesi.projectworkmatteofalcone.model.Prenotazione;
import com.tesi.projectworkmatteofalcone.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class MuseoService {

    private final OperaRepository operaRepo;
    private final EventoRepository eventoRepo;
    private final PrenotazioneRepository prenotazioneRepo;
    private final FeedbackRepository feedbackRepo;
    private final UtenteRepository utenteRepo;

    public MuseoService(OperaRepository operaRepo, EventoRepository eventoRepo,
                        PrenotazioneRepository prenotazioneRepo, FeedbackRepository feedbackRepo,
                        UtenteRepository utenteRepo) {
        this.operaRepo = operaRepo;
        this.eventoRepo = eventoRepo;
        this.prenotazioneRepo = prenotazioneRepo;
        this.feedbackRepo = feedbackRepo;
        this.utenteRepo = utenteRepo;
    }

    @Transactional(readOnly = true)
    public List<Opera> getOpere() {
        return operaRepo.findAll().stream()
                .map(o -> new Opera(o.getId(), o.getTitolo(), o.getAutore(), o.getAnno(), o.getDescrizione()))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Evento> getEventi() {
        return eventoRepo.findAll().stream()
                .map(e -> toDto(e, prenotazioneRepo.postiPrenotati(e.getId())))
                .toList();
    }

    @Transactional
    public Prenotazione prenota(Prenotazione richiesta) {
        if (richiesta.eventoId() == null) {
            throw new IllegalArgumentException("Evento non specificato");
        }
        EventoEntity evento = eventoRepo.findByIdForUpdate(richiesta.eventoId())
                .orElseThrow(() -> new NoSuchElementException("Evento non trovato"));
        if (richiesta.nome() == null || richiesta.nome().isBlank()
                || richiesta.email() == null || !richiesta.email().contains("@")) {
            throw new IllegalArgumentException("Nome o email non validi");
        }
        int disponibili = evento.getPostiTotali() - prenotazioneRepo.postiPrenotati(evento.getId());
        if (richiesta.numeroPosti() < 1 || richiesta.numeroPosti() > disponibili) {
            throw new IllegalArgumentException("Posti non disponibili");
        }
        UtenteEntity utente = utenteRepo.findByEmail(richiesta.email()).orElseGet(() -> {
            UtenteEntity nuovo = new UtenteEntity();
            nuovo.setNome(richiesta.nome());
            nuovo.setEmail(richiesta.email());
            return utenteRepo.save(nuovo);
        });
        PrenotazioneEntity p = new PrenotazioneEntity();
        p.setEvento(evento);
        p.setUtente(utente);
        p.setNumeroPosti(richiesta.numeroPosti());
        p = prenotazioneRepo.save(p);
        return new Prenotazione(p.getId(), evento.getId(), utente.getNome(), utente.getEmail(), p.getNumeroPosti());
    }

    @Transactional(readOnly = true)
    public List<Feedback> getFeedback() {
        return feedbackRepo.findAll().stream().map(this::toDto).toList();
    }

    @Transactional
    public Feedback aggiungiFeedback(Feedback f) {
        if (f.voto() < 1 || f.voto() > 5) {
            throw new IllegalArgumentException("Il voto deve essere tra 1 e 5");
        }
        if (f.nome() == null || f.nome().isBlank()) {
            throw new IllegalArgumentException("Nome non valido");
        }
        FeedbackEntity e = new FeedbackEntity();
        e.setNome(f.nome());
        e.setVoto(f.voto());
        e.setCommento(f.commento());
        return toDto(feedbackRepo.save(e));
    }

    /** Indicatori per la dashboard, calcolati con query aggregate sul database. */
    @Transactional(readOnly = true)
    public Map<String, Object> statistiche() {
        Map<String, Object> s = new LinkedHashMap<>();
        s.put("totaleOpere", operaRepo.count());
        s.put("totalePrenotazioni", prenotazioneRepo.count());
        s.put("totalePostiPrenotati", prenotazioneRepo.totalePostiPrenotati());
        s.put("totaleFeedback", feedbackRepo.count());
        s.put("votoMedio", Math.round(feedbackRepo.votoMedio() * 10) / 10.0);
        return s;
    }

    private Evento toDto(EventoEntity e, int prenotati) {
        return new Evento(e.getId(), e.getTitolo(), e.getDataEvento().toString(), e.getPostiTotali(), prenotati);
    }

    private Feedback toDto(FeedbackEntity e) {
        return new Feedback(e.getId(), e.getNome(), e.getVoto(), e.getCommento());
    }
}
