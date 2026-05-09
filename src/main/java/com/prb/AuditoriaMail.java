package com.prb;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(3)
public class AuditoriaMail implements AuditoriaInterface {

    @Override
    public void auditando(Usuario usuario, Evento evento) {
        System.out.println(
                "AuditoriaMail: Usuario " + usuario.getNome() + " ha realizado el evento: " + evento.getTipoEvento());
    }

}
