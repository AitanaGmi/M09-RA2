import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {

    private List<Assistent> reserves;
    private int placesDisponibles;

    public Esdeveniment(int placesMaxim) {
        reserves = new ArrayList<>();
        placesDisponibles = placesMaxim;
    }

    public synchronized void ferReserva(Assistent assistent) {
        while (placesDisponibles == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        reserves.add(assistent);
        placesDisponibles--;

        System.out.println(assistent.getName()
                + " ha fet una reserva. Places disponibles: "
                + placesDisponibles);
    }

    public synchronized void cancelaReserva(Assistent assistent) {
        if (reserves.remove(assistent)) {
            placesDisponibles++;

            System.out.println(assistent.getName()
                    + " ha cancel·lat una reserva. Places disponibles: "
                    + placesDisponibles);

            notifyAll();
        } else {
            System.out.println(assistent.getName()
                    + " no ha pogut cancel·lar una reserva inexistent. Places disponibles: "
                    + placesDisponibles);
        }
    }
}