package com.notification;

public class TestSystemeNotification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Utilisateur Imane = new Utilisateur("Imane", "Imane@example.com");
		Utilisateur Meryem = new Utilisateur("Meryem", "Meryem@example.com");
		
		ServiceNotification service1= new ServiceNotification("EmailSender");
		ServiceNotification service2= new ServiceNotification("SMSSender");
		
		SystemeSurveillance systemeSecurite= new SystemeSurveillance("SystemeSecuritePrincipale");
		systemeSecurite.ajouterObservateur(service1);
		systemeSecurite.ajouterObservateur(service2);
		
		systemeSecurite.notifierObservateurs("alerteCritique", Imane);
		systemeSecurite.notifierObservateurs("nouvelleCommande",Meryem);
		
	}

}
