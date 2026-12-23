import java.util.Random;

public class Filosof extends Thread {

    private long iniciGana;
    private long fiGana;
    private long Gana;

    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;

    private Random random = new Random();

    public Filosof(String nom) {
        super(nom);
        resetGana();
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

    private void dormir() {

        int temps = 1000 + random.nextInt(1001);

        try {
            Thread.sleep(temps);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void agafarForquillaEsquerra() {
        forquillaEsquerra.agafar();
    }

    public void agafarForquillaDreta() {
        forquillaDreta.agafar();
    }

    public void agafarForquilles() {

        agafarForquillaEsquerra();
        agafarForquillaDreta();

        System.out.println(
            getName() + " té forquilles esq("
            + forquillaEsquerra.getNum() + ") dreta("
            + forquillaDreta.getNum() + ")"
        );
    }

    public void dixarForquilles() {

        forquillaDreta.deixar();
        forquillaEsquerra.deixar();

        System.out.println(getName() + " deixa les forquilles");
    }

    public long calcularGana() {

        fiGana = System.currentTimeMillis();

        Gana = (fiGana - iniciGana) / 1000;

        return Gana;
    }

    public void resetGana() {

        iniciGana = System.currentTimeMillis();
        Gana = 0;
    }

    public void menjar() {

        agafarForquilles();

        try {

            System.out.println(
                getName() + " menja amb gana " + calcularGana()
            );

            dormir();

            System.out.println(
                getName() + " ha acabat de menjar"
            );

            resetGana();

        } finally {
            dixarForquilles();
        }
    }

    public void pensar() {

        iniciGana = System.currentTimeMillis();

        System.out.println(getName() + " pensant");

        dormir();
    }

    @Override
    public void run() {

        resetGana();

        while (!isInterrupted()) {
            menjar();
            pensar();
        }
    }
}