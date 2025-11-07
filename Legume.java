public class Legume extends Produs {
    protected String tipLeguma;

    public Legume(String nume, double pret, String tipLeguma) {
        super(nume, pret);
        this.tipLeguma = tipLeguma;
    }

    public void spalaLegumele() {
        System.out.println("Legumele de tip " + tipLeguma + " sunt spălate pentru vânzare.");
    }
}