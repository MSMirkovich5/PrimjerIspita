public class Motocikl extends Vozilo{

    private String tipMotora;

    public Motocikl(String registracija,String marka,int godinaProizvodnje, String tipMotora){
        super(registracija, marka, godinaProizvodnje);
        this.tipMotora=tipMotora;
    }
    public void setTipMotora(String tipMotora) {
        this.tipMotora = tipMotora;
    }
    public String tipMotora() {
        return tipMotora;
    }

    @Override
    public String prikaziPodatke(){
        return "Registracija: "+getRegistracija() + " "+"Marka: "+getMarka()+ " "+"Godina proizvodnje: "+getGodinaProizvodnje()+ " "+"Tip motora: "+ tipMotora + "\n";
    }
}
