import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        EvidencijaVozila vozila = new EvidencijaVozila();
        Automobil a1 = new Automobil("8668", "Hyundai", 1999, 4);
        Automobil a2 = new Automobil("7227", "Toyota", 1989, 4);
        Motocikl m1 = new Motocikl("1999", "Kawasaki", 2001, "Sport");
        Motocikl m2 = new Motocikl("5673", "Suzuki", 2007, "Dirt");

        vozila.dodajVozilo(a1);
        vozila.dodajVozilo(a2);
        vozila.dodajVozilo(m1);
        vozila.dodajVozilo(m2);

        vozila.spremiPodatkeUDatoteku("C:\\Users\\Marko\\Desktop\\Vozila.txt");
        vozila.ucitajPodatkeIzDatoteke("C:\\Users\\Marko\\Desktop\\Vozila.txt");
    }
}
