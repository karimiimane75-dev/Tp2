package com.garage;

public class Moto extends Vehicule {
    private int cylindree;
    
    public Moto(String marque,String modele,int annee,int cyl) {
  	          super(marque,modele,annee);
  	          this.cylindree=cyl;
     }
    public void afficherDetails() {
	         super.afficherDetails();
	         System.out.println("nbrPortes"+this.cylindree);
    }
    
}

