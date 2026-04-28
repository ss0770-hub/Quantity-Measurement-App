public class QuantityMeasurementApp {

    // ===================== INTERFACE =====================
    public interface IMeasurable {
        double getConversionFactor();
        double convertToBaseUnit(double value);
        double convertFromBaseUnit(double baseValue);
        String getUnitName();
    }

    // ===================== GENERIC QUANTITY =====================
    public static class Quantity<U extends IMeasurable> {

        private final double value;
        private final U unit;

        public Quantity(double value, U unit) {
            if (unit == null || Double.isNaN(value)) {
                throw new IllegalArgumentException("Invalid input");
            }
            this.value = value;
            this.unit = unit;
        }

        public Quantity<U> convertTo(U targetUnit) {
            double base = unit.convertToBaseUnit(value);
            double result = targetUnit.convertFromBaseUnit(base);
            return new Quantity<>(result, targetUnit);
        }

        public Quantity<U> add(Quantity<U> other, U resultUnit) {
            double sumBase =
                    this.unit.convertToBaseUnit(this.value)
                            + other.unit.convertToBaseUnit(other.value);

            double result = resultUnit.convertFromBaseUnit(sumBase);
            return new Quantity<>(result, resultUnit);
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof Quantity<?> other)) return false;

            if (!this.unit.getClass().equals(other.unit.getClass())) return false;

            double v1 = this.unit.convertToBaseUnit(this.value);
            double v2 = other.unit.convertToBaseUnit(other.value);

            return Math.abs(v1 - v2) < 0.0001;
        }

        @Override
        public String toString() {
            return "Quantity(" + value + ", " + unit.getUnitName() + ")";
        }
    }

    // ===================== VOLUME UNIT (UC11) =====================
    public enum VolumeUnit implements IMeasurable {

        LITRE(1.0),
        MILLILITRE(0.001),
        GALLON(3.78541);

        private final double factor;

        VolumeUnit(double factor) {
            this.factor = factor;
        }

        public double getConversionFactor() {
            return factor;
        }

        public double convertToBaseUnit(double value) {
            return value * factor;
        }

        public double convertFromBaseUnit(double baseValue) {
            return baseValue / factor;
        }

        public String getUnitName() {
            return name();
        }
    }

    // ===================== GENERIC METHODS =====================

    public static <U extends IMeasurable> boolean compare(
            double v1, U u1,
            double v2, U u2) {

        return new Quantity<>(v1, u1)
                .equals(new Quantity<>(v2, u2));
    }

    public static <U extends IMeasurable> Quantity<U> convert(
            double value, U from, U to) {

        return new Quantity<>(value, from).convertTo(to);
    }

    public static <U extends IMeasurable> Quantity<U> add(
            double v1, U u1,
            double v2, U u2,
            U resultUnit) {

        return new Quantity<>(v1, u1)
                .add(new Quantity<>(v2, u2), resultUnit);
    }

    // ===================== MAIN =====================
    public static void main(String[] args) {

        System.out.println("=== VOLUME OPERATIONS ===");

        System.out.println(compare(
                1.0, VolumeUnit.LITRE,
                1000.0, VolumeUnit.MILLILITRE));

        System.out.println(convert(
                1.0, VolumeUnit.LITRE,
                VolumeUnit.GALLON));

        System.out.println(add(
                1.0, VolumeUnit.LITRE,
                1000.0, VolumeUnit.MILLILITRE,
                VolumeUnit.LITRE));

    }
}