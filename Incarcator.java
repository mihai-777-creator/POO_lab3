public class Incarcator extends Produs {
    protected int putereWati;

    public Incarcator(String nume, double pret, int putereWati) {
        super(nume, pret);
        this.putereWati = putereWati;
    }

    public void incarcaDispozitivul() {
        System.out.println("Încărcătorul de " + putereWati + "W încarcă dispozitivul rapid.");
    }
}