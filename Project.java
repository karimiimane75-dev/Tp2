package com.company;

public class Project {
    private String nomProjte;
    private Developer[] equipe= new Developer[5];
    private int nbrDev;
    
    public Project(String n) {
 	        this.nomProjte=n;
    }
    
    public void ajouterDev(Developer d) {
 	          if(this.nbrDev<equipe.length) {
 	        	         this.equipe[this.nbrDev++]=d;
 	          }
 	          else {
 	        	      System.out.println("le nombre de developer depasse la capacite");
 	          }
    }
    public void afficherEquipe() {
 	          System.out.println("Project name:"+this.nomProjte);
           for(int i=0;i<this.nbrDev;i++) {
         	      System.out.println("developer name:"+equipe[i].getNom());
           }
    }
    
    
    
}
