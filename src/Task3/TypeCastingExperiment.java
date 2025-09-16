package Task3;

public class TypeCastingExperiment {
    public static void main(String[] args) {
        System.out.println("=== EKSPERIMEN TYPE CASTING ===");

        // 1. Implicit Casting (Widening)
        int intValue = 100;
        long longValue = intValue; // Automatic conversion
        double doubleValue = longValue; // Automatic conversion

        System.out.println("Implicit Casting:");
        System.out.println("int: " + intValue + " -> long: " + longValue + " -> double: " + doubleValue);

        // 2. Explicit Casting (Narrowing) - Tanpa Data Loss
        double preciseValue = 123.0;
        int convertedInt = (int) preciseValue;

        System.out.println("\\nExplicit Casting (no data loss):");
        System.out.println("double: " + preciseValue + " -> int: " + convertedInt);

        // 3. Explicit Casting - Dengan Data Loss
        double decimalValue = 123.789;
        int truncatedInt = (int) decimalValue;

        System.out.println("\\nExplicit Casting (with data loss):");
        System.out.println("double: " + decimalValue + " -> int: " + truncatedInt);

        // 4. Overflow Example
        int largeInt = 300;
        byte overflowByte = (byte) largeInt;

        System.out.println("\\nOverflow Example:");
        System.out.println("int: " + largeInt + " -> byte: " + overflowByte);

        // 5. Convert long ke int dengan nilai besar
        long longMax = 40_547_000L;
        int  intMax = (int) longMax;

        System.out.println("\nConvert Long to int dengan nilai besar: ");
        System.out.println("long: " + longMax + " -> int: " + intMax );

        // 6. convert float ke int
        float floatMax1 = 780.0f;
        float floatMax2 = 789.123f;

        int intkeFloat1 = (int) floatMax1;
        int intkeFloat2 = (int) floatMax2;

        System.out.println("\nConvert float ke int:");
        System.out.println("float  :" + floatMax1 + " -> int : " + intkeFloat1);
        System.out.println("float  :" + floatMax2 + " -> int : " + intkeFloat2);

        //7.convert double ke float
        double doubleMax = 4567678.12345677;
        float floatKeDouble = (float) doubleMax;

        System.out.println("\nConvert double ke float:");
        System.out.println("double  :" + doubleMax + " -> float : " + floatKeDouble);


    }
}

