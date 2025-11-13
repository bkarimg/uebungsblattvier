package h2;

public class H2_main {
    public static void main(String[] args) {
        
        boolean x, y, a, b, c;
        int input = 10;
        
        if (input == 10 || input == 11) {
            x = true;
        } else {
            x = false;
        }
        
        // y ist true, wenn input 11 oder 1 ist
        if (input == 11 || input == 1) {
            y = true;
        } else {
            y = false;
        }
        
        // E1: x ist wahr/true
        // E2: y ist wahr/true
        // E3: x und y sind unterschiedlich

        boolean E1 = x;
        boolean E2 = y;
        boolean E3 = (x ^ y);
        
        a = (E1 && E2);
        

        b = (E1 || E3);
        

        if (x && y) {
            c = false;
        } else if (x && !y) {
            c = true;
        } else if (!x && y) {
            c = false;
        } else { // !x && !y
            c = true;
        }

        // Ausgabe zur Kontrolle
        System.out.println("input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}