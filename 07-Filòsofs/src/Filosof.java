import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana;
    private Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public int getGana() {
        return gana;
    }

    private void dormir(int min, int max) {
        int temps = min + random.nextInt(max - min + 1);
        try {
            Thread.sleep(temps);
        } catch (InterruptedException e) {
            System.out.println("Filòsof: " + getName() + " interromput");
        }
    }

    public void menjar() {
        boolean haMenjat = false;

        while (!haMenjat) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra "
                        + forquillaEsquerra.getNumero());

                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta "
                            + forquillaDreta.getNumero());

                    System.out.println("Filòsof: " + getName() + " menja");
                    dormir(1000, 2000);
                    forquillaEsquerra.setEnUs(false);
                    forquillaDreta.setEnUs(false);
                    gana = 0;
                    haMenjat = true;
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                } else {
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " deixa l'esquerra("
                            + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
                    dormir(500, 1000);
                    gana++;
                    System.out.println("Filòsof: " + getName() + " gana=" + gana);
                }
            } else {
                dormir(500, 1000);
                gana++;
                System.out.println("Filòsof: " + getName() + " gana=" + gana);
            }
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        dormir(1000, 2000);
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}