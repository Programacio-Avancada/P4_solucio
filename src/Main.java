import domini.*;
import domini.estructuraSequencia.NodeSE;


public class Main {
    private static ClubRol club;
    public static void main(String[] args) {
        try {
            club = new ClubRol();
            // --- Afegim Jugadors i els seus Personatges ---
            afegirJugadors();
            // --- Mostrar Personatges d'un jugador concret ---
            mostraJugador("Marc");
            // --- Crear i mostrar una seqüència enllaçada de jugadors que juguen a un determinat joc JdR ---
            mostraJugadorPerJoc("Dungeons & Dragons");

        } catch (Exception e) {
            System.out.println("Error general: " + e.getMessage());
        }
    }

    private static void afegirJugadors(){
        /* TODO: exercici 2
         * No es pot modificar aquest mètode.
         */
        try {
            // --- Crear jugadors ---
            Jugador j1 = new Jugador("Anna");
            Jugador j2 = new Jugador("Marc");
            Jugador j3 = new Jugador("Laura");

            // --- Afegir jugadors al club ---
            Jugador[] jugadors = {j1, j2, j3};
            club.afegirJugadors(jugadors);

            // --- Afegir personatges a cada jugador ---
            club.afegirPersonatgeAJugador("Anna", new Personatge("Artemis", "Dungeons & Dragons"));
            club.afegirPersonatgeAJugador("Anna", new Personatge("Kaelis", "Pathfinder"));

            club.afegirPersonatgeAJugador("Marc", new Personatge("Orion", "Warhammer 40k"));
            club.afegirPersonatgeAJugador("Marc", new Personatge("Thalos", "Infinity"));

            club.afegirPersonatgeAJugador("Laura", new Personatge("Cthura", "La Llamada de Cthulhu"));
            club.afegirPersonatgeAJugador("Laura", new Personatge("Lya", "Dungeons & Dragons"));
        }catch (Exception e){
            System.err.println("Això no hauria de fallar.");
            e.printStackTrace();
        }
    }

    private static void mostraJugador(String nom){
        /* TODO: exercici 3
         * No es pot modificar aquest mètode.
         */
        System.out.println("Personatges de "+ nom+": ");
        System.out.println(club.retornaNomsPersonatgesDunJugador(nom));
    }

    private static void mostraJugadorPerJoc(String JdR){
        /* TODO: exercici 4
         * No es pot modificar aquest mètode.
         */
        System.out.println("\nJugadors que tenen personatges de " + JdR + ": ");
        NodeSE jugadorsJdR = club.buscarTotsPerJoc(JdR);

        System.out.println(jugadorsJdR);
    }
}
