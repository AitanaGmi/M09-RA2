import java.util.Random;

public class Assistent extends Thread {

    private Esdeveniment esdeveniment;
    private Random random = new Random();

    public Assistent(String nom, Esdeveniment esdeveniment) {
        super(nom);
        this.esdeveniment = esdeveniment;
    }

    @Override
    public void run() {

        while (true) {

            if (random.nextInt(2) == 0) {
                esdeveniment.ferReserva(this);
            } else {
                esdeveniment.cancelaReserva(this);
            }

            try {
                Thread.sleep(random.nextInt(1001));
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}   