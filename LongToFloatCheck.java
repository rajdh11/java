public class LongToFloatCheck {
    public static void main(String[] args) {
        long longValue = 9223372036854775807L; // max long
        float floatValue = longValue;          // implicit conversion

        System.out.println("Long value: " + longValue);
        System.out.println("Converted float value: " + floatValue);

        // Check if values are same
        if (longValue == (long) floatValue) {
            System.out.println("The long value fits in float without loss.");
        } else {
            System.out.println("The long value cannot be stored accurately in float.");
        }
    }
}
