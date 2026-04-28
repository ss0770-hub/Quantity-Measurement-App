public class QuantityMeasurementApp {

    /**
     * Inner class representing a measurement in Feet
     */
    static class Feet {
        private final double value;

        // Constructor
        public Feet(double value) {
            this.value = value;
        }

        // Getter (optional, useful for debugging or extensions)
        public double getValue() {
            return value;
        }

        // Overriding equals() method
        @Override
        public boolean equals(Object obj) {
            // Step 1: Check same reference (reflexive)
            if (this == obj) {
                return true;
            }

            // Step 2: Check null and type safety
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }

            // Step 3: Cast safely
            Feet other = (Feet) obj;

            // Step 4: Compare double values safely
            return Double.compare(this.value, other.value) == 0;
        }

        // Recommended when overriding equals()
        @Override
        public int hashCode() {
            return Double.hashCode(value);
        }
    }

    // Main method to test functionality
    public static void main(String[] args) {
        Feet value1 = new Feet(1.0);
        Feet value2 = new Feet(1.0);

        boolean result = value1.equals(value2);

        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + result + ")");
    }
}
