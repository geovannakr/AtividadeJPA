package com.weg.iniciandoJPA.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "estoque")
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long i;

    @Column(name = "quantidade", nullable = false)
    private int quantidade;

    @Temporal(TemporalType.DATE)
    @Column(name = "data_atualizacao", nullable = false)
    private Date ataAtualizacao;
}
