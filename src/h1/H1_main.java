package h1;

public class H1_main {

	public static void main(String[] args) {
	
	int zone = 7;
	double price = 1;
	
	
	switch (zone) { 
	
	case 1:
		price = 2;
		 System.out.println(price + "€ Basispreis (kein weiterer Zuschlag)");
		  break;
	
	case 2:
	
		price = 2.35;
		 System.out.println(price + "€ Basispreis + 0,35€" );
		  break;
		
	case 3:
	case 4:
		price = 2.85;
		 System.out.println(price + "€ Basispreis + 0,50€");
		 break;
		  
	case 5:
		
		price = 3.55;
		 System.out.println(price + "€ Basispreis + 0,70€");
		  break;
		
	case 6:

		price = 4.00;
		 System.out.println(" pauschal" + price + "€ (kein weitere Zuschlag)");
		  break;
		  
	default:
		price = 4.00;
		System.out.println("pauschal " + price + "€");
	 }
	}
}
