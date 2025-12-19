package com.garage;

public class Vehicule {
    private String marque;
    private String modele;
    private int annee;
    
    public Vehicule(String mar,String mod,int an) {
  	        this.annee=an;
  	        this.marque=mar;
  	        this.modele=mod;
    }
    public void afficherDetails() {
  	        System.out.println("Marque : "+marque+" Modele : "+modele+" Annee : "+annee);
    }
    
    
}

