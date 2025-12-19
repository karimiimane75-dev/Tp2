package com.garage;

public class Voiture extends Vehicule {
    private int nombreDePortes;
    
    public Voiture(String marque,String modele,int annee,int nbrport) {
 	          super(marque,modele,annee);
 	          this.nombreDePortes=nbrport;
    }
    public void afficherDetails() {
 	         super.afficherDetails();
 	         System.out.println("nbrPortes"+this.nombreDePortes);
    }
    
    
}
