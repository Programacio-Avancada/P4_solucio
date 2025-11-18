package domini;

import domini.estructuraArbre.AcbEnll;
import domini.estructuraSequencia.NodeSE;

public class ClubRol {
    private final AcbEnll jugadors;

    public ClubRol() {
        this.jugadors = new AcbEnll();
    }


    public void afegirJugadors(Jugador[] arr) {
        for (Jugador j : arr) {
            try {
                jugadors.Inserir(j);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public void afegirPersonatgeAJugador(String nomJugador, Personatge p) {
        if( nomJugador == null || nomJugador.isEmpty() || p == null)
            throw new IllegalArgumentException("paràmetres incorrectes");
        Jugador trobat = (Jugador) jugadors.buscarPerNom(nomJugador);
        if (trobat == null)
            throw new RuntimeException("Jugador no trobat: " + nomJugador);
        trobat.getPersonatges().afegir(p);
    }

    public String retornaNomsPersonatgesDunJugador(String nomJugador) {
        if( nomJugador == null || nomJugador.isEmpty())
            throw new IllegalArgumentException("Cal indicar un nom de jugador");
        Jugador trobat = (Jugador) jugadors.buscarPerNom(nomJugador);
        if (trobat == null)
            throw new RuntimeException("Jugador no trobat: " + nomJugador);
        return trobat.getPersonatges().toString();
    }

    public NodeSE buscarTotsPerJoc(String joc) {
        if( joc == null || joc.isEmpty())
            throw new IllegalArgumentException("Cal indicar un nom de joc");
        return jugadors.buscarTotsPerJoc(joc);
    }
}

