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
@Table(name = "produto_detalhe")
public class ProdutoDetalhe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Lob
    @Column(name = "descricao", nullable = false)
    private String descricao;

    @Column(name = "peso", nullable = false)
    private double peso;

    @Column(name = "fabricante", nullable = false)
    private String fabricante;
}
