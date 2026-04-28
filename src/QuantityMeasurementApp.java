public class QuantityMeasurementApp {

    // ================= ENUM INSIDE CLASS =================
    public enum LengthUnit {

        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(1.0 / 30.48);

        private final double toFeetFactor;

        LengthUnit(double toFeetFactor) {
            this.toFeetFactor = toFeetFactor;
        }

        public double toFeet(double value) {
            return value * toFeetFactor;
        }

        public double fromFeet(double feetValue) {
            return feetValue / toFeetFactor;
        }
    }

    // ================= INNER CLASS =================
    static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null || !Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        private double toFeet() {
            return unit.toFeet(value);
        }

        // ===== INSTANCE ADD =====
        public QuantityLength add(QuantityLength other) {
            double sumFeet = this.toFeet() + other.toFeet();
            return new QuantityLength(unit.fromFeet(sumFeet), unit);
        }

        // ===== STATIC ADD =====
        public static QuantityLength add(QuantityLength q1,
                                         QuantityLength q2,
                                         LengthUnit targetUnit) {

            double sumFeet = q1.toFeet() + q2.toFeet();
            return new QuantityLength(targetUnit.fromFeet(sumFeet), targetUnit);
        }

        // ===== EQUALITY =====
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (!(obj instanceof QuantityLength other)) return false;

            return Math.abs(this.toFeet() - other.toFeet()) < 1e-6;
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    // ================= API METHODS =================

    public static QuantityLength add(QuantityLength q1, QuantityLength q2) {
        return q1.add(q2);
    }

    public static QuantityLength add(QuantityLength q1,
                                     QuantityLength q2,
                                     LengthUnit unit) {
        return QuantityLength.add(q1, q2, unit);
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        QuantityLength q1 =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength q2 =
                new QuantityLength(12.0, LengthUnit.INCHES);

        System.out.println("Result: " + add(q1, q2));

        System.out.println("Result: " +
                add(q1, q2, LengthUnit.FEET)
        );

        QuantityLength y =
                new QuantityLength(1.0, LengthUnit.YARDS);

        QuantityLength f =
                new QuantityLength(3.0, LengthUnit.FEET);

        System.out.println("Result: " +
                add(y, f, LengthUnit.YARDS)
        );
    }
}