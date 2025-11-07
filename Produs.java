public class Produs {
    protected String nume;
    protected double pret;

    public Produs(String nume, double pret) {
        this.nume = nume;
        this.pret = pret;
    }

    public void afiseazaDetalii() {
        System.out.println("Produs: " + nume + " | Pret: " + pret + " lei");
    }
}