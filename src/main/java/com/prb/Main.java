package com.prb;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private RegistroEventos registroEventos;

        @Override
        public int run(String... args) throws Exception {
            Usuario usuario = new Usuario("Anderson Chancusi", "andersonjoelchancusi@gmail.com");
            Usuario usuario1 = new Usuario("Joel Pilataxi", "joelpilataxi@gmail.com");
            Evento evento = new Evento("C");
            Evento evento1 = new Evento("N");
            System.out.println("-----------------------------------------------------------------------------------");
            registroEventos.registrarEvento(usuario, evento);
            System.out.println("-----------------------------------------------------------------------------------");
            registroEventos.registrarEvento(usuario, evento1);
            System.out.println("-----------------------------------------------------------------------------------");
            registroEventos.registrarEvento(usuario1, evento);
            System.out.println("-----------------------------------------------------------------------------------");
            registroEventos.registrarEvento(usuario1, evento1);
            System.out.println("-----------------------------------------------------------------------------------");
            return 0;
        }
    }
}
