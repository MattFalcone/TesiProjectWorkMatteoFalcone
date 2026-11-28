package com.tesi.projectworkmatteofalcone.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "feedback")
@Getter @Setter @NoArgsConstructor
public class FeedbackEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private int voto;
    @Column(columnDefinition = "TEXT")
    private String commento;
}
