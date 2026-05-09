package com.prb;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class AuditoriaMemorando implements AuditoriaInterface {

    @Override
    public void auditando(Usuario usuario, Evento evento) {
        System.out.println("AuditoriaMemorando: Usuario " + usuario.getNome() + " ha realizado el evento: "
                + evento.getTipoEvento());
    }

}
