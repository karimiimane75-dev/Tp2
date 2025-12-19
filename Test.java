package com.company;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Developer d1=new Developer("Ahmed");
         Developer d2=new Developer("Youssef");
         Developer d3=new Developer("Imane");
         Project P1=new Project("Java");
         
         P1.ajouterDev(d1);
         P1.ajouterDev(d2);
         P1.ajouterDev(d3);
         
         P1.afficherEquipe();
         
	}

}