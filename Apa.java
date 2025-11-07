public class Apa extends Produs {
    protected double litri;

    public Apa(String nume, double pret, double litri) {
        super(nume, pret);
        this.litri = litri;
    }

    public void beaApa() {
        System.out.println("Bei " + litri + "L de apă " + nume + ".");
    }
}