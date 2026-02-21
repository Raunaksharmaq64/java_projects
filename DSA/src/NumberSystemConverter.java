import java.util.Scanner;

public class NumberSystemConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Number System Converter =====");
            System.out.println("1. Decimal to Binary");
            System.out.println("2. Decimal to Octal");
            System.out.println("3. Decimal to Hexadecimal");
            System.out.println("4. Binary to Decimal");
            System.out.println("5. Octal to Decimal");
            System.out.println("6. Hexadecimal to Decimal");
            System.out.println("7. Binary to Octal");
            System.out.println("8. Binary to Hexadecimal");
            System.out.println("9. Hexadecimal to Binary");
            System.out.println("10. Hexadecimal to Octal");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:
                        System.out.print("Enter decimal number: ");
                        int dec1 = sc.nextInt();
                        System.out.println("Binary: " + Integer.toBinaryString(dec1));
                        break;

                    case 2:
                        System.out.print("Enter decimal number: ");
                        int dec2 = sc.nextInt();
                        System.out.println("Octal: " + Integer.toOctalString(dec2));
                        break;

                    case 3:
                        System.out.print("Enter decimal number: ");
                        int dec3 = sc.nextInt();
                        System.out.println("Hexadecimal: " + Integer.toHexString(dec3).toUpperCase());
                        break;

                    case 4:
                        System.out.print("Enter binary number: ");
                        String bin1 = sc.next();
                        System.out.println("Decimal: " + Integer.parseInt(bin1, 2));
                        break;

                    case 5:
                        System.out.print("Enter octal number: ");
                        String oct = sc.next();
                        System.out.println("Decimal: " + Integer.parseInt(oct, 8));
                        break;

                    case 6:
                        System.out.print("Enter hexadecimal number: ");
                        String hex1 = sc.next();
                        System.out.println("Decimal: " + Integer.parseInt(hex1, 16));
                        break;

                    case 7:
                        System.out.print("Enter binary number: ");
                        String bin2 = sc.next();
                        int decimalFromBin = Integer.parseInt(bin2, 2);
                        System.out.println("Octal: " + Integer.toOctalString(decimalFromBin));
                        break;

                    case 8:
                        System.out.print("Enter binary number: ");
                        String bin3 = sc.next();
                        int decimalFromBin2 = Integer.parseInt(bin3, 2);
                        System.out.println("Hexadecimal: " +
                                Integer.toHexString(decimalFromBin2).toUpperCase());
                        break;

                    case 9:
                        System.out.print("Enter hexadecimal number: ");
                        String hex2 = sc.next();
                        int decimalFromHex = Integer.parseInt(hex2, 16);
                        System.out.println("Binary: " +
                                Integer.toBinaryString(decimalFromHex));
                        break;

                    case 10:
                        System.out.print("Enter hexadecimal number: ");
                        String hex3 = sc.next();
                        int decimalFromHex2 = Integer.parseInt(hex3, 16);
                        System.out.println("Octal: " +
                                Integer.toOctalString(decimalFromHex2));
                        break;

                    case 11:
                        System.out.println("Exiting program...");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input for selected number system!");
            }
        }
    }
}