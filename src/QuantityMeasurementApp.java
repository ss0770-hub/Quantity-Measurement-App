public class QuantityMeasurementApp {

    // ================= LENGTH =================
    enum LengthUnit {
        FEET(1.0),
        INCH(1.0 / 12),
        YARD(3.0),
        CENTIMETER(1.0 / 30.48);

        private final double factor;

        LengthUnit(double factor) {
            this.factor = factor;
        }

        double toBase(double value) {
            return value * factor;
        }

        double fromBase(double base) {
            return base / factor;
        }
    }

    // ================= WEIGHT =================
    enum WeightUnit {
        KILOGRAM(1.0),
        GRAM(0.001),
        POUND(0.453592);

        private final double factor;

        WeightUnit(double factor) {
            this.factor = factor;
        }

        double toBase(double value) {
            return value * factor;
        }

        double fromBase(double base) {
            return base / factor;
        }
    }

    // ================= CORE VALUE OBJECT =================
    private final double value;
    private final Object unit; // LengthUnit or WeightUnit
    private final boolean isLength;

    // -------- LENGTH CONSTRUCTOR --------
    public QuantityMeasurementApp(double value, LengthUnit unit) {
        validate(value);
        this.value = value;
        this.unit = unit;
        this.isLength = true;
    }

    // -------- WEIGHT CONSTRUCTOR --------
    public QuantityMeasurementApp(double value, WeightUnit unit) {
        validate(value);
        this.value = value;
        this.unit = unit;
        this.isLength = false;
    }

    private void validate(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Invalid value");
        }
    }

    // ================= BASE CONVERSION =================
    private double toBase() {
        if (isLength) {
            return ((LengthUnit) unit).toBase(value);
        } else {
            return ((WeightUnit) unit).toBase(value);
        }
    }

    // ================= EQUALITY =================
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof QuantityMeasurementApp)) return false;

        QuantityMeasurementApp other = (QuantityMeasurementApp) obj;

        if (this.isLength != other.isLength) return false;

        return Double.compare(this.toBase(), other.toBase()) == 0;
    }

    // ================= ADDITION (UC6 / UC7 / UC9) =================
    public QuantityMeasurementApp add(QuantityMeasurementApp other) {

        if (this.isLength != other.isLength) {
            throw new IllegalArgumentException("Cannot mix categories");
        }

        double sum = this.toBase() + other.toBase();

        if (isLength) {
            LengthUnit u = (LengthUnit) unit;
            return new QuantityMeasurementApp(u.fromBase(sum), u);
        } else {
            WeightUnit u = (WeightUnit) unit;
            return new QuantityMeasurementApp(u.fromBase(sum), u);
        }
    }

    // ================= ADD WITH TARGET UNIT =================
    public QuantityMeasurementApp add(QuantityMeasurementApp other, Object targetUnit) {

        if (this.isLength != other.isLength) {
            throw new IllegalArgumentException("Cannot mix categories");
        }

        double sum = this.toBase() + other.toBase();

        if (targetUnit instanceof LengthUnit) {
            return new QuantityMeasurementApp(
                    ((LengthUnit) targetUnit).fromBase(sum),
                    (LengthUnit) targetUnit
            );
        }

        if (targetUnit instanceof WeightUnit) {
            return new QuantityMeasurementApp(
                    ((WeightUnit) targetUnit).fromBase(sum),
                    (WeightUnit) targetUnit
            );
        }

        throw new IllegalArgumentException("Invalid target unit");
    }

    // ================= DISPLAY =================
    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }

    // ================= MAIN APP =================
    public static void main(String[] args) {

        // ===== LENGTH =====
        QuantityMeasurementApp l1 =
                new QuantityMeasurementApp(1.0, LengthUnit.FEET);

        QuantityMeasurementApp l2 =
                new QuantityMeasurementApp(12.0, LengthUnit.INCH);

        System.out.println(l1.add(l2)); // UC6

        System.out.println(l1.add(l2, LengthUnit.FEET)); // UC7
        System.out.println(l1.add(l2, LengthUnit.INCH));

        // ===== WEIGHT =====
        QuantityMeasurementApp w1 =
                new QuantityMeasurementApp(1.0, WeightUnit.KILOGRAM);

        QuantityMeasurementApp w2 =
                new QuantityMeasurementApp(1000.0, WeightUnit.GRAM);

        System.out.println(w1.add(w2)); // UC9

        System.out.println(w1.add(w2, WeightUnit.GRAM));
    }
}