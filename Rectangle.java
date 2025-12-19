package com.form;

public class Rectangle extends Form{
	private double largeur;
    private double longeur;
    
    public Rectangle(double lar,double lon) {
   	      this.largeur=lar;
   	      this.longeur=lon;
    }
    
    @Override
    public double  calculerAire() {
   	        return this.largeur*this.longeur;
    }
    
    @Override
    public void afficherType() {
   	        System.out.println("Rectangle");
    }
}

