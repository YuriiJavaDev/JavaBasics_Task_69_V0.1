package com.yurii.pavlenko;

/**
 * CosmicBoundary: Explores the limits of numerical calculations in Java.
 * Demonstrates how the double data type handles division by zero
 * and represents infinity according to IEEE 754.
 */
public class CosmicBoundary {
    public static void main(String[] args) {
        // Simulating a calculation beyond limits by dividing by zero
        double cosmicEvent = 1.0 / 0.0;

        // Displaying the result of the cosmic event
        System.out.println("Cosmic Event value: " + cosmicEvent);

        // Confirming if the result is positive infinity
        boolean isBeyondLimits = Double.isInfinite(cosmicEvent);

        // Displaying the validation result
        System.out.println("Is it infinite? " + isBeyondLimits);
    }
}