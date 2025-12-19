package com.form;

public class Cercle extends Form{
    private double rayon;
    private final double pi=3.14;
    
    public Cercle(double r) {
   	      this.rayon=r;
    }
    
    @Override
    public double  calculerAire() {
   	        return pi*this.rayon*this.rayon;
    }
    
    @Override
    public void afficherType() {
   	        System.out.println("Cercle");
    }
    
    
}

