package com.form;

public class TestForm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cercle c1=new Cercle(4);
		Rectangle r1=new Rectangle(3,5);
        Form[] form= {c1,r1};
        
//        for(int i=0;i<form.length;i++) {
//        	    System.out.print(form[i].calculerAire());
//        	    System.out.print(" ");
//        	    form[i].afficherType();
//        }
        
        for(Form f:form) {
        	   if(f instanceof Cercle cer) {
        		 System.out.print(cer.calculerAire());
  	    	     System.out.print(" ");
      	     cer.afficherType();
        	   }
        	   if(f instanceof Rectangle rec) {
        		   System.out.print(rec.calculerAire());
	    	       System.out.print(" ");
	    	       rec.afficherType();
        	   }
        }
        
        testerCast();
          
	}
	
	public static void testerCast() {
	      Form f1=(Form) new Cercle(3);//upcast
	      System.out.println("Upcast effectue : Cercle est vu comme Forme.");
	      if (f1 instanceof Cercle) {
	          System.out.println("Downcast reussi !");
	      }
	      else {
	          System.out.println("Downcast impossible !");
	      }
	      
	      
	      Form f = new Cercle(3);
	      if (f instanceof Rectangle) {
	          Rectangle r = (Rectangle) f;
	          System.out.println("Downcast reussi");
	      } else {
	          System.out.println("Downcast impossible : ce n’est pas un Rectangle");
	      }

	      
	}
	
	      

}
