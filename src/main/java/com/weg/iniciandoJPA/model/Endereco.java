package com.weg.iniciandoJPA.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "endereco")
public class Endereco {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_rua", nullable = false)
    private String nomeRua;

    @Column(name = "nome_cidade", nullable = false)
    private String nomeCidade;

    @Column(name = "nome_estado", nullable = false)
    private String nomeEstado;

    @Column(name = "cep", length = 9,nullable = false)
    private String cep;
}
