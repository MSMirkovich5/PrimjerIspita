public class Automobil extends Vozilo{

    private int brojVrata;

    public Automobil(String registracija,String marka,int godinaProizvodnje, int brojVrata){
        super(registracija, marka, godinaProizvodnje);
        this.brojVrata=brojVrata;
    }
    public void setBrojVrata(int brojVrata) {
        this.brojVrata = brojVrata;
    }
    public int getBrojVrata() {
        return brojVrata;
    }

    @Override
    public String prikaziPodatke(){
        return "Registracija: "+getRegistracija() + " "+"Marka: "+getMarka()+ " "+"Godina proizvodnje: "+getGodinaProizvodnje()+ " "+"Broj vrata: "+brojVrata + "\n";
    }
}
