package quizz;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Jugador jugador = new Jugador();

        List<Jugador> prueba = jugador.registrarPartida();

        int jugadorNuevo = 0;

        prueba.add(new Jugador("leo",jugadorNuevo,jugadorNuevo,jugadorNuevo));


        jugador.mostratInformacion(prueba);

    }
}
