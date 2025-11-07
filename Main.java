public class Main {
    public static void main(String[] args) {
        System.out.println("===Magazin Pentru Extraterestri===\n");


        Portmoneu portmoneu = new Portmoneu("Portmoneu elegant", 120.0, "piele naturală");
        portmoneu.afiseazaDetalii();
        portmoneu.deschidePortmoneul();
        System.out.println();


        Telefon telefon = new Telefon("Galaxy S25", 20500.0, "Samsung");
        telefon.afiseazaDetalii();
        telefon.apeleaza();
        System.out.println();


        Husa husa = new Husa("Husă transparentă", 45.0, "silicon");
        husa.afiseazaDetalii();
        husa.protejeazaTelefonul();
        System.out.println();


        Incarcator incarcator = new Incarcator("Încărcător rapid", 89.9, 60);
        incarcator.afiseazaDetalii();
        incarcator.incarcaDispozitivul();
        System.out.println();


        Legume legume = new Legume("Legume proaspete", 12.5, "morcovi și cartofi");
        legume.afiseazaDetalii();
        legume.spalaLegumele();
        System.out.println();


        Apa apa = new Apa("Gura Cainarului", 20.0, 2.0);
        apa.afiseazaDetalii();
        apa.beaApa();
        System.out.println();


        Casti casti = new Casti("AirPods Pro", 1299.0, true);
        casti.afiseazaDetalii();
        casti.ascultaMuzica();
        System.out.println();


        Pahar pahar = new Pahar("Pahar Bere", 25.0, "sticlă");
        pahar.afiseazaDetalii();
        pahar.umplePaharul();
        System.out.println();


    }
}
