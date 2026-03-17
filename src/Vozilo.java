public abstract class Vozilo {

    private String registracija;
    private String marka;
    private int godinaProizvodnje;

    public Vozilo (String registracija,String marka,int godinaProizvodnje) {
        this.registracija = registracija;
        this.marka = marka;
        this.godinaProizvodnje = godinaProizvodnje;
    }

    public String getRegistracija() {
        return registracija;
    }
    public void setRegistracija(String registracija) {
        this.registracija = registracija;
    }
    public String getMarka() {
        return marka;
    }
    public void setMarka(String marka) {
        this.marka = marka;
    }
    public int getGodinaProizvodnje() {
        return godinaProizvodnje;
    }
    public void setGodinaProizvodnje(int godinaProizvodnje) {
        this.godinaProizvodnje = godinaProizvodnje;
    }
    public abstract String prikaziPodatke();
}
