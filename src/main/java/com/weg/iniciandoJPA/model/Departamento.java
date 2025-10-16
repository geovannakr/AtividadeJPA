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
@Table(name = "departamento")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_departamento", nullable = false, unique = true)
    private String nomeDepartamento;

    @Column(name = "sigla_departamento", nullable = false, unique = true)
    private String siglaDepartamento;
}
