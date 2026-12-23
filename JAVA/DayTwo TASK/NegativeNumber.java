public class NegativeNumber {

    public static int countNegative(int[] numbers) {

        int counter = 0;

        for (int count = 0; count < numbers.length; count++) {

            if (numbers[count] < 0) {

                counter++;

            }

        }

        return counter;

    }


    public static void main(String[] args) {

        int[] numbers = {-9, -5, -6, -8, 17, -3};

        System.out.println("how many negative number are there: " + countNegative(numbers));

    }

}
