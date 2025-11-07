public class Casti extends Produs {
    protected boolean wireless;

    public Casti(String nume, double pret, boolean wireless) {
        super(nume, pret);
        this.wireless = wireless;
    }

    public void ascultaMuzica() {
        String tip = wireless ? "wireless" : "cu fir";
        System.out.println("Asculți muzică la căști " + tip + " (" + nume + ").");
    }
}