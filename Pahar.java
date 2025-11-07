public class Pahar extends Produs {
    protected String material;

    public Pahar(String nume, double pret, String material) {
        super(nume, pret);
        this.material = material;
    }

    public void umplePaharul() {
        System.out.println("Paharul din " + material + " a fost umplut.");
    }
}