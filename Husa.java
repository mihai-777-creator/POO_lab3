public class Husa extends Produs {
    protected String tipMaterial;

    public Husa(String nume, double pret, String tipMaterial) {
        super(nume, pret);
        this.tipMaterial = tipMaterial;
    }

    public void protejeazaTelefonul() {
        System.out.println("Husa din " + tipMaterial + " protejeaza telefonul.");
    }
}