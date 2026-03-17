import java.io.*;
import java.util.ArrayList;

public class EvidencijaVozila {

    private ArrayList<Vozilo> vozila = new ArrayList<>();

    public void dodajVozilo(Vozilo vozilo){
            vozila.add(vozilo);
    }

    public ArrayList<Vozilo> getVozila(){
        return vozila;
    }

    public void spremiPodatkeUDatoteku(String datoteka) throws IOException {
        FileWriter in = new FileWriter(datoteka);
        for (Vozilo vozilo : vozila) {
            in.write(vozilo.prikaziPodatke());
        }
        in.close();
    }

    public void ucitajPodatkeIzDatoteke(String datoteka) throws IOException {
        BufferedReader out = new BufferedReader(new FileReader(datoteka));
        String linija;
            while ((linija = out.readLine()) != null) {
                System.out.println(linija);
            }

    }
}
