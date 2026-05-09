package com.prb;

import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditoria
public class AuditoriaInterceptor {
    @Inject
    private Instance<AuditoriaInterface> auditorias;

    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {
        System.out.println("Iniciando auditoria...");
        Object[] parameters = context.getParameters();
        if (parameters.length == 2 && parameters[0] instanceof Usuario && parameters[1] instanceof Evento) {
            Usuario usuario = (Usuario) parameters[0];
            Evento evento = (Evento) parameters[1];
            if (evento.getTipoEvento().equals("C") || evento.getTipoEvento().equals("c")) {
                System.out.println(
                        "AuditoriaInterceptor: Usuario " + usuario.getNome() + " ha realizado un evento CRITICO ");

            } else if (evento.getTipoEvento().equals("N") || evento.getTipoEvento().equals("")) {
                System.out.println(
                        "AuditoriaInterceptor: Usuario " + usuario.getNome() + " ha realizado un evento NORMAL");
            }

            for (AuditoriaInterface auditoria : auditorias) {
                auditoria.auditando(usuario, evento);
            }
        }

        Object result = context.proceed();
        System.out.println("Finalizando auditoria...");
        return result;
    }
}
