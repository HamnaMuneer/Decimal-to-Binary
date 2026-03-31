import java.util.Scanner;

public class decimaltobinary {

    // Part (b): Function returning binary in array form
    public static int[] decimalToBinaryArray(int num) {
        int temp = num;
        int count = 0;

        // Count number of bits
        while (temp > 0) {
            temp = temp / 2;
            count++;
        }

        int[] binary = new int[count];
        int index = count - 1;

        while (num > 0) {
            binary[index] = num % 2;
            num = num / 2;
            index--;
        }

        return binary;
    }

    // Part (c): Function returning binary in String form
    public static String decimalToBinaryString(int num) {
        String binary = "";

        while (num > 0) {
            binary = (num % 2) + binary;
            num = num / 2;
        }

        return binary;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Part (a): Taking input
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Calling function for array
        int[] binaryArray = decimalToBinaryArray(number);

        // Printing array output
        System.out.print("Binary (Array): ");
        for (int bit : binaryArray) {
            System.out.print(bit);
        }

        // Calling function for string
        String binaryString = decimalToBinaryString(number);

        // Printing string output
        System.out.println("\nBinary (String): " + binaryString);
    }
}