public class Portmoneu extends Produs {
    protected String material;

    public Portmoneu(String nume, double pret, String material) {
        super(nume, pret);
        this.material = material;
    }

    public void deschidePortmoneul() {
        System.out.println("Ai deschis portmoneul din " + material + ".");
    }
}