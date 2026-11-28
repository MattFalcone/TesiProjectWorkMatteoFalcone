package com.tesi.projectworkmatteofalcone.repository;

import com.tesi.projectworkmatteofalcone.entity.PrenotazioneEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PrenotazioneRepository extends JpaRepository<PrenotazioneEntity, Long> {

    @Query("select coalesce(sum(p.numeroPosti), 0) from PrenotazioneEntity p where p.evento.id = :eventoId")
    int postiPrenotati(@Param("eventoId") Long eventoId);

    @Query("select coalesce(sum(p.numeroPosti), 0) from PrenotazioneEntity p")
    int totalePostiPrenotati();
}
