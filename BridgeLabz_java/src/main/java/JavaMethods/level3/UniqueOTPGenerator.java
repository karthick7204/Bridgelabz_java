package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: UniqueOTPGenerator
 *
 * Explanation:
 * Generates ten 6-digit OTPs using Math.random(), stores them in an array,
 * and checks uniqueness via a dedicated method[cite: 8].
 */
public class UniqueOTPGenerator {
    // Generate a 6-digit OTP in [100000, 999999]
    public static int generateSixDigitOTP() {
        return 100000 + (int) (Math.random() * 900000);
    }

    // Verify all OTPs in the array are unique
    public static boolean areOTPsUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++) {
            for (int j = i + 1; j < otps.length; j++) {
                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // Store 10 generated OTPs
        int[] otps = new int[10];
        for (int i = 0; i < otps.length; i++) {
            otps[i] = generateSixDigitOTP();
            System.out.println("OTP " + (i + 1) + ": " + otps[i]);
        }

        // Report uniqueness
        System.out.println("All 10 OTPs unique: " + areOTPsUnique(otps));
    }
}
