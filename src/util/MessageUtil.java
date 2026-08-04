package util;

public class MessageUtil {

    public static void success(String message) {

        System.out.println("\n==================================================");
        System.out.println("✅ SUCCESS : " + message);
        System.out.println("==================================================");
    }

    public static void error(String message) {

        System.out.println("\n==================================================");
        System.out.println("❌ ERROR : " + message);
        System.out.println("==================================================");
    }

    public static void warning(String message) {

        System.out.println("\n==================================================");
        System.out.println("⚠ WARNING : " + message);
        System.out.println("==================================================");
    }

    public static void info(String message) {

        System.out.println("\n==================================================");
        System.out.println("ℹ INFO : " + message);
        System.out.println("==================================================");
    }

}