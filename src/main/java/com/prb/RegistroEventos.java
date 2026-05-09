package com.prb;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RegistroEventos {

    @Auditoria
    public void registrarEvento(Usuario usuario, Evento evento) {
        System.out.println("Registrando evento...");
        System.out.println("Usuario: " + usuario.getNome() + " ha realizado el evento: " + evento.getTipoEvento());
    }

}
