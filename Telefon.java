public class Telefon extends Produs {
    protected String brand;

    public Telefon(String nume, double pret, String brand) {
        super(nume, pret);
        this.brand = brand;
    }

    public void apeleaza() {
        System.out.println("Suni de pe telefonul " + brand + " (" + nume + ").");
    }
}