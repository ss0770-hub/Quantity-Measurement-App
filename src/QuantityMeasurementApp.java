public class QuantityMeasurementApp {

    public static void main(String[] args) {

        // ===================== LENGTH =====================
        Quantity<LengthUnit> lengthA =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> lengthB =
                new Quantity<>(12.0, LengthUnit.INCHES);

        System.out.println("Length Equals: " + lengthA.equals(lengthB));

        System.out.println("Length Add (FEET): " +
                lengthA.add(lengthB, LengthUnit.FEET));

        System.out.println("Length Convert: " +
                lengthA.convertTo(LengthUnit.INCHES));


        // ===================== WEIGHT =====================
        Quantity<WeightUnit> weightA =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> weightB =
                new Quantity<>(1000.0, WeightUnit.GRAM);

        System.out.println("Weight Equals: " + weightA.equals(weightB));

        System.out.println("Weight Add (KILOGRAM): " +
                weightA.add(weightB, WeightUnit.KILOGRAM));

        System.out.println("Weight Convert: " +
                weightA.convertTo(WeightUnit.GRAM));
    }
}

// ===================== INTERFACE =====================
interface IMeasurable {
    double convertToBaseUnit(double value);
    double convertFromBaseUnit(double baseValue);
}

// ===================== LENGTH UNIT =====================
enum LengthUnit implements IMeasurable {

    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(1.0 / 30.48);

    private final double factor;

    LengthUnit(double factor) {
        this.factor = factor;
    }

    public double convertToBaseUnit(double value) {
        return value * factor;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }
}

// ===================== WEIGHT UNIT =====================
enum WeightUnit implements IMeasurable {

    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double factor;

    WeightUnit(double factor) {
        this.factor = factor;
    }

    public double convertToBaseUnit(double value) {
        return value * factor;
    }

    public double convertFromBaseUnit(double baseValue) {
        return baseValue / factor;
    }
}

// ===================== GENERIC QUANTITY =====================
class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        if (unit == null || Double.isNaN(value) || Double.isInfinite(value)) {
            throw new IllegalArgumentException("Invalid input");
        }
        this.value = value;
        this.unit = unit;
    }

    public double getBaseValue() {
        return unit.convertToBaseUnit(value);
    }

    public Quantity<U> convertTo(U targetUnit) {
        double base = getBaseValue();
        return new Quantity<>(targetUnit.convertFromBaseUnit(base), targetUnit);
    }

    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }

    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        double sum = this.getBaseValue() + other.getBaseValue();
        return new Quantity<>(targetUnit.convertFromBaseUnit(sum), targetUnit);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof Quantity<?>)) return false;

        Quantity<?> other = (Quantity<?>) obj;

        if (!this.unit.getClass().equals(other.unit.getClass()))
            return false;

        return Double.compare(this.getBaseValue(), other.getBaseValue()) == 0;
    }

    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit + ")";
    }
}