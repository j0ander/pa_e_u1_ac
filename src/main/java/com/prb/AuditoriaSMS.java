package com.prb;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(1)
public class AuditoriaSMS implements AuditoriaInterface {

    @Override
    public void auditando(Usuario usuario, Evento evento) {
        System.out.println(
                "AuditoriaSMS: Usuario " + usuario.getNome() + " ha realizado el evento: " + evento.getTipoEvento());
    }

}
