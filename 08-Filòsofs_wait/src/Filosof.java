import java.util.Random;

public class Filosof extends Thread {

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int numero;
    private int gana;
    private Random random = new Random();

    public Filosof(int numero) {
        super("Fil" + numero);
        this.numero = numero;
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
            System.out.println(getName() + " interromput");
        }
    }

    public boolean agafarForquillaEsquerra() {
        synchronized (forquillaEsquerra) {

            System.out.println(getName()
                    + " intenta agafar forquilla esquerra");

            if (forquillaEsquerra.getPropietari() == Forquilla.LLIURE) {
                forquillaEsquerra.setPropietari(numero);
                return true;
            }

            return false;
        }
    }

    public boolean agafarForquillaDreta() {
        synchronized (forquillaDreta) {

            if (forquillaDreta.getPropietari() == Forquilla.LLIURE) {
                forquillaDreta.setPropietari(numero);
                return true;
            }

            return false;
        }
    }

    public void agafarForquilles() {
        while (true) {

            Forquilla ocupada = forquillaEsquerra;

            if (agafarForquillaEsquerra()) {

                if (agafarForquillaDreta()) {

                    System.out.println(getName()
                            + " té forquilles esq("
                            + forquillaEsquerra.getNumero()
                            + ") dreta("
                            + forquillaDreta.getNumero()
                            + ") i gana:" + gana);

                    return;
                }

                dixarForquilles();
                ocupada = forquillaDreta;
            }

            synchronized (ocupada) {
                try {
                    if (ocupada.getPropietari() != Forquilla.LLIURE) {

                        System.out.println(getName()
                                + " espera forquilla "
                                + ocupada.getNumero()
                                + " en mans de:"
                                + ocupada.getPropietari());

                        ocupada.wait(500 + random.nextInt(501));
                    }

                } catch (InterruptedException e) {
                    System.out.println(getName() + " interromput");
                }
            }

            gana++;
        }
    }

    public void dixarForquilles() {
        synchronized (forquillaEsquerra) {

            if (forquillaEsquerra.getPropietari() == numero) {
                forquillaEsquerra.setPropietari(Forquilla.LLIURE);
                forquillaEsquerra.notifyAll();
            }
        }

        synchronized (forquillaDreta) {

            if (forquillaDreta.getPropietari() == numero) {
                forquillaDreta.setPropietari(Forquilla.LLIURE);
                forquillaDreta.notifyAll();
            }
        }
    }

    public void menjar() {
        agafarForquilles();

        System.out.println(getName() + " menja");

        dormir(1000, 2000);

        dixarForquilles();
        gana = 0;

        System.out.println(getName() + " ha acabat de menjar");
    }

    public void pensar() {
        System.out.println(getName() + " pensant");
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