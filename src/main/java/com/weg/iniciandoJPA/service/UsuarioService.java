package com.weg.iniciandoJPA.service;

import com.weg.iniciandoJPA.exceptions.UsuarioJaExisteException;
import com.weg.iniciandoJPA.exceptions.UsuarioNaoExisteException;
import com.weg.iniciandoJPA.model.Usuario;
import com.weg.iniciandoJPA.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioService {
    private final UsuarioRepository repository;

    public Usuario criarUsuario(Usuario usuario){
        if(repository.existsByNome(usuario.getNome())){
            throw new UsuarioJaExisteException();
        }
        return repository.save(usuario);
    }

    public List<Usuario> obterTodos(){
        return repository.findAll();
    }

    public Usuario obterUsuarioPorId(Long id){
        return repository.findById(id).orElseThrow(() -> { throw new UsuarioNaoExisteException();
        });
    }

    public Usuario atualizarUsuario(Long id, Usuario usuario){
        if(!repository.existsById(id)){
            throw new UsuarioNaoExisteException();
        }
        usuario.setId(id);
        return repository.save(usuario);
    }

    public void deletarUsuario(Long id){
        if(!repository.existsById(id)){
            throw new UsuarioNaoExisteException();
        }
        repository.deleteById(id);
    }
}
