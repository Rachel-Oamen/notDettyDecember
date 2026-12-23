import java.util.Scanner;

public class LoveTest {
	public static void main(String[] args) {
		
        Scanner inputPetals = new Scanner(System.in);

        System.out.print("Enter the flowerone petals number: ");
        int partnerOne = inputPetals.nextInt();

        System.out.print("Enter the flowertwo petals number: ");
        int partnerTwo = inputPetals.nextInt();

        boolean result = inLove(partnerOne, partnerTwo);
        
        if (result) {
            System.out.println("Partnerone  & partnertwo are in love.");
        }
        else {
            System.out.println("Partnerone & partnertwo are not in love.");
        }
        
	}
    public static boolean inLove(int numberOne, int numberTwo) {
        boolean loveTest;

        if (numberOne % 2 == 0 && numberTwo % 2 != 0) {
            loveTest= true;
        }
        else if (numberOne % 2 != 0 && numberTwo % 2 == 0) {
            loveTest = true;
        } 
        else {
            loveTest = false;       
        }

        return loveTest;

    }

}
