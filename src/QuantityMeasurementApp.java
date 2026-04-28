public class QuantityMeasurementApp {

    // ---------------- UNIT INSIDE SAME CLASS ----------------
    public enum LengthUnit {

        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(1.0 / 30.48);

        private final double toFeet;

        LengthUnit(double toFeet) {
            this.toFeet = toFeet;
        }

        public double toBase(double value) {
            return value * toFeet;
        }

        public double fromBase(double baseValue) {
            return baseValue / toFeet;
        }
    }

    // ---------------- VALUE OBJECT INSIDE SAME CLASS ----------------
    public static class QuantityLength {

        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (unit == null || Double.isNaN(value) || Double.isInfinite(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        public QuantityLength convertTo(LengthUnit targetUnit) {
            double base = unit.toBase(value);
            return new QuantityLength(targetUnit.fromBase(base), targetUnit);
        }

        public QuantityLength add(QuantityLength other, LengthUnit resultUnit) {

            double baseSum =
                    this.unit.toBase(this.value) +
                            other.unit.toBase(other.value);

            return new QuantityLength(
                    resultUnit.fromBase(baseSum),
                    resultUnit
            );
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof QuantityLength)) return false;

            QuantityLength other = (QuantityLength) obj;

            double a = this.unit.toBase(this.value);
            double b = other.unit.toBase(other.value);

            return Math.abs(a - b) < 0.000001;
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit + ")";
        }
    }

    // ---------------- UC5 / UC6 / UC7 API ----------------

    public static double convert(double value, LengthUnit from, LengthUnit to) {
        if (from == null || to == null || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }

        double base = from.toBase(value);
        return to.fromBase(base);
    }

    public static QuantityLength add(double v1, LengthUnit u1,
                                     double v2, LengthUnit u2,
                                     LengthUnit resultUnit) {

        QuantityLength q1 = new QuantityLength(v1, u1);
        QuantityLength q2 = new QuantityLength(v2, u2);

        return q1.add(q2, resultUnit);
    }

    public static boolean equals(double v1, LengthUnit u1,
                                 double v2, LengthUnit u2) {

        QuantityLength q1 = new QuantityLength(v1, u1);
        QuantityLength q2 = new QuantityLength(v2, u2);

        return q1.equals(q2);
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        System.out.println(convert(1.0, LengthUnit.FEET, LengthUnit.INCHES));

        System.out.println(add(
                1.0, LengthUnit.FEET,
                12.0, LengthUnit.INCHES,
                LengthUnit.FEET
        ));

        System.out.println(equals(
                1.0, LengthUnit.FEET,
                12.0, LengthUnit.INCHES
        ));
    }
}