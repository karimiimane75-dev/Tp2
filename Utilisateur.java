package com.notification;

public class Utilisateur implements Notifiable {
	   private String nom;
	   private String email;
	   
	   public Utilisateur(String nom, String email) {
		     this.email=email;
		     this.nom=nom;
	   }
	   
	   @Override
	   public void recevoirNotification(String message) {
		   System.out.println("Utilisateur " + nom + " a reçu une notification : " + message);
	   }
	   
	   public String getNom() {
			return nom;
	   }
	   
	   public void setNom(String nom) {
			this.nom = nom;
	   } 
	   
	   public String getEmail() {
			return email;
	   }
	   
	   public void setEmail(String email) {
			this.email = email;
	   }
	   
	   public String toString() {
		     return "Nom:"+this.nom+"|Email"+this.email;
	   }
}
