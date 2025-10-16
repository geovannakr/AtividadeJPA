package com.weg.iniciandoJPA.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "funcionario")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_funcionario", nullable = false)
    private String nomeFuncionario;

    @Column(name = "cargo_funcionario", nullable = false)
    private String cargoFuncionario;

    @Column(name = "salario_funcionario", precision = 10, scale = 2, nullable = false)
    private BigDecimal salarioFuncionario;

    @Column(name = "esta_ativo", nullable = false)
    private boolean funcionarioEstaAtivo;
}
