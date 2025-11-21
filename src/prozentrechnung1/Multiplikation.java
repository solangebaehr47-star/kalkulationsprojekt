package prozentrechnung1;

public class Multiplikation {
	public static void main (String []args) {
		java.util.Scanner eingabe =new java.util.Scanner (System.in);
		System.out.println ("Bitte gib eine ganze Zahl ein für die Variable n. Aus n wird dann folgende Summenformel berechnet:  Σ ((1 : (1x2)) + (1:(2x3)) +...+ (1 : (nx (n+1))). Eingabe n: ");
		double n = eingabe.nextDouble ();
		eingabe.close();
		
		double i = 1.0;
		double j = rechnung (i,n);
		ausgabe (j);
	}
	public static double rechnung (double i, double n) {
		double j = 0.5;
		i++;
		
		while (i<=n) {
			j = j+(1/(i*(i+1)));
			i++;
		}
		return j;
	}
	public static void ausgabe (double Wert) {
		System.out.println ("Das Ergebnis der Summenformel mit deiner angegebenen, ganzen Zahl n ist: " + Wert);
	}

}
