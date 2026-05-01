package GCD;

import java.util.ArrayList;

public class Gcd {

    public static void main(String[] args) {
        int numb1 = 60;
        int numb2 = 24;

        // Lists to store divisors
        ArrayList<Integer> values = new ArrayList<>();
        ArrayList<Integer> values2 = new ArrayList<>();

        // Find divisors of numb1
        for (int i = 1; i <= numb1; i++) {
            if (numb1 % i == 0) {
                values.add(i);
            }
        }

        // Find divisors of numb2
        for (int i = 1; i <= numb2; i++) {
            if (numb2 % i == 0) {
                values2.add(i);
            }
        }

        // Print divisors
        System.out.println("Divisors of " + numb1 + ": " + values);
        System.out.println("Divisors of " + numb2 + ": " + values2);

        // Find the GCD (largest common divisor)
        int gcd = 1;  // smallest possible gcd
        for (int val : values) {
            if (values2.contains(val)) { // check if val is in second list
                if (val > gcd) {
                    gcd = val; // update gcd
                }
            }
        }

        // Print GCD
        System.out.println("GCD of " + numb1 + " and " + numb2 + " is: " + gcd);
        
     // Compute LCM using formula: LCM = (a * b) / GCD
        int lcm = (numb1 * numb2) / gcd;
        System.out.println("LCM of " + numb1 + " and " + numb2 + " is: " + lcm);
    }
}