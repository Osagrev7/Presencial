package quizz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jugador {

    private String nombre;
    private int puntuacionTotal;
    private int partidasJugadas;
    private int partidasGanadas;

    //constructores

    public Jugador(){

    }

    public Jugador(String nombre, int puntuacionTotal,
                   int partidasJugadas, int partidasGanadas){

        this.nombre = nombre;
        this.puntuacionTotal = puntuacionTotal;
        this.partidasJugadas = partidasJugadas;
        this.partidasGanadas = partidasGanadas;

    }

    //getters y setters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPuntuacionTotal() {
        return puntuacionTotal;
    }

    public void setPuntuacionTotal(int puntuacionTotal) {
        this.puntuacionTotal = puntuacionTotal;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public void setPartidasJugadas(int partidasJugadas) {
        this.partidasJugadas = partidasJugadas;
    }

    public int getPartidasGanadas() {
        return partidasGanadas;
    }

    public void setPartidasGanadas(int partidasGanadas) {
        this.partidasGanadas = partidasGanadas;
    }

    public void sumarPuntos(){



    }

    public List<Jugador> registrarPartida(){

        List<Jugador> jugadores = new ArrayList<>();


        return jugadores;
    }

    public void mostratInformacion(List<Jugador> jugadors){


        for (Jugador mj : jugadors){

            System.out.println(mj.nombre);
            System.out.println(mj.puntuacionTotal);
        }

    }




}
