package com.garage;

public class GarageTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Voiture v1=new Voiture("BMW","serie7",2025,4);
         Moto m1=new Moto("yamaha","R6",2006,4);
         v1.afficherDetails();
         m1.afficherDetails();
         
         Vehicule v2=new Voiture("BMW","serie7",2025,4);
         Vehicule m2=new Moto("yamaha","R6",2006,4);
         System.out.println("affichage en utilisant reference Vehicule");
         v2.afficherDetails();
         m2.afficherDetails();
         
         Vehicule v3=new Vehicule("BMW","serie7",2025);
         Vehicule m3=new Vehicule("yamaha","R6",2006);
         System.out.println("affichage en utilisant reference Vehicule et instance vehicule");
         v3.afficherDetails();
         m3.afficherDetails();
         
	}

}

