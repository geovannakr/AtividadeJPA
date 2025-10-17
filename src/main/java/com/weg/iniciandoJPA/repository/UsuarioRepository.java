package com.weg.iniciandoJPA.repository;

import com.weg.iniciandoJPA.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByNome(String nome);
}
