public class Salle {
    protected  int palier;
    protected int etage;

    public Salle(){
        this.palier = 1;
        this.etage = 1;
    }

    public int getPalier(){
        return this.palier;
    }

    public int getEtage() {
        return this.etage;
    }

    public void setPalier(int palier) {
        this.palier = palier;
    }

    public void setEtage(int etage) {
        this.etage = etage;
    }

}