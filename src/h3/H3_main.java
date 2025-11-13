package h3;

public class H3_main {

	public static void  main(String[] args) {
		
		float celsiusFloat = 1.0F;
		float fahrenheitFloat = 1.0F;
		double celsiusDouble = 1.0;
		double fahrenheitDouble = 1.0;
	
	fahrenheitFloat = celsiusFloat * 9 / 5 + 32;
	fahrenheitDouble = celsiusDouble * 9 / 5 + 32;
	
	 System.out.println("Float: " + celsiusFloat + "°C = " + fahrenheitFloat + "°F");
     System.out.println("Double: " + celsiusDouble + "°C = " + fahrenheitDouble + "°F");

	
	}
}
