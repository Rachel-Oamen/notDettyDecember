public class stringConversion {
    public static void main(String[] args) {

        String conversion = "The lord is good";

        char[] letters = conversion.toCharArray();

        for (int index = 0; index < letters.length; index++) {
            letters[index] = Character.toUpperCase(letters[index]);
        }

        String words = new String(letters);

        System.out.println(words);
    }
}
