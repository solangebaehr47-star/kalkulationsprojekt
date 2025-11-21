package prozentrechnung1;

public class Prozentrechnung {
	
	public static void main (String []args) {
		java.util.Scanner eingabe = new java.util.Scanner (System.in);
		System.out.println("Eingabe Gesamtzahl Kekse (mit und ohne Marmeladenfüllung):");
		double  allekekse = eingabe.nextDouble();
		
		System.out.println("Eingabe Marmeladenkekse (nur die Kekse mit Marmeladenfüllung):");
		double  marmeladenkekse = eingabe.nextDouble();
		eingabe.close ();
	
		
		double ergebnis = proMaKekse (allekekse,marmeladenkekse);
		proErgebnis (ergebnis);
		
		
	} 
	
	private static double proErgebnis(double ergebnis) {
		// TODO Auto-generated method stub
		System.out.println ("Von allen Keksen mit und ohne Marmeladenfüllung sind folgender Prozentsatz mit Marmeladenfüllung: "+ String.valueOf(ergebnis));
		return ergebnis;
	}

	private static double proMaKekse(double allekekse,double marmeladenkekse) {
		// TODO Auto-generated method stub
		double ProMa = (marmeladenkekse/allekekse)*100;
		return ProMa;
	}

}
