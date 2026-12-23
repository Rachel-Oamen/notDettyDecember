import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner inputNumber = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int givenNumber = inputNumber.nextInt();

        System.out.println("Prime numbers between 1 and " + givenNumber + ":");

        for (int Count = 1; Count <= givenNumber; Count++) {
            if (primeTest(Count)) {
                System.out.println(Count);
            }
        }
        
        inputNumber.close();
    }

    public static boolean primeTest(int enteredNumber) {
        int counter = 0;

        for (int count = 1; count <= enteredNumber; count++) {
            if (enteredNumber % count == 0) {
                counter++;
            }
        }

        return counter == 2;
    }
}
