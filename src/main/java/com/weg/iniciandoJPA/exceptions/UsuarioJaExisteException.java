package com.weg.iniciandoJPA.exceptions;

public class UsuarioJaExisteException extends RuntimeException {

    public UsuarioJaExisteException(){
        super("O usuário já está cadastrado no sistema!");
    }
}
