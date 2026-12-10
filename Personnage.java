//Marc bonnin

import java.util.UUID;

public class Personnage{
    private final UUID id;
    protected int pv;
    protected int pvMax;
    protected int bouclier = 0;
    private int force = 0;
    private int dexterite = 0;
    private boolean affaibli = false ;
    private boolean vulnerable = false;
    protected boolean mort = false;

    public Personnage(int p_pvMax){
        this.id = UUID.randomUUID();
        this.pvMax = p_pvMax;
        this.pv = this.pvMax;
    }

    public UUID getId(){
        return this.id;
    }

    public int getPv(){
        return this.pv;
    }

    public int getPvMax(){
        return this.pvMax;
    }

    public void setPv(int p_pv){
        this.pv = p_pv;
    }

    public int getBouclier(){
        return this.bouclier;
    }

    public void setBouclier(int p_bouclier){
        this.bouclier = p_bouclier;
    }

    public int getForce(){
        return this.force;
    }

    public void setForce(int p_force){
        this.force = p_force;
    }

    public int getDexterite() {
        return dexterite;
    }

    public void setDexterite(int p_dexterite){
        this.dexterite = p_dexterite;
    }

    public boolean getAffaibli(){
        return this.affaibli;
    }

    public void setAffaibli(boolean p_affaibli){
        this.affaibli = p_affaibli;
    }

    public boolean getVulnerable(){
        return this.vulnerable;
    }

    public void setVulnerable(boolean p_vulnerable){
        this.vulnerable = p_vulnerable;
    }

    public void attaquer (Personnage p_personnage){

    }

    public void recoitDegats(int p_degats) {
    if (this.vulnerable) {
        p_degats = (int) Math.round(p_degats * 1.5);
    }
    int degatsSubis = p_degats - this.bouclier;
    if (degatsSubis > 0) {
        this.bouclier=0;
        this.pv = Math.max(0, this.pv - degatsSubis);
    } else {
        this.bouclier = this.bouclier-p_degats;
        System.out.println("Bloqué");
        System.out.println("Bouclier restant : "+this.bouclier);
    }
}

public void remiseAZero(){
    setVulnerable(false);
    setBouclier(0);
}

public void remiseAZeroAffaibli(){
    setAffaibli(false);
}

    @Override 
    public String toString(){
        if (this.affaibli == false && this.vulnerable == false){
        return ("pv : "+this.pv+"/"+this.pvMax+"\nbouclier actuel : "+this.bouclier+"\nforce actuelle : "+this.force+"\ndexterité : "+this.dexterite);
        }
        else if (this.affaibli == true && this.vulnerable == false) {
            return ("pv : "+this.pv+"/"+this.pvMax+"\nbouclier actuel : "+this.bouclier+"\nforce actuelle : "+this.force+"\ndexterité : "+this.dexterite+"\naffaibli");
        }
        else if (this.affaibli == false && this.vulnerable == true){
             return ("pv : "+this.pv+"/"+this.pvMax+"\nbouclier actuel : "+this.bouclier+"\nforce actuelle : "+this.force+"\ndexterité : "+this.dexterite+"\nvulnerable");
        }
        else {
            return ("pv : "+this.pv+"/"+this.pvMax+"\nbouclier actuel : "+this.bouclier+"\nforce actuelle : "+this.force+"\ndexterité : "+this.dexterite+"\naffaibli"+"\nvulnerable");
        }
    }
}