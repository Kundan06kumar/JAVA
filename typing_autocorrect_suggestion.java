public class AutoCorrect {
    public static void main(String[] args) {
        String[] dictionary = {
            "java", "javascript", "python", "database"
        };

        String input = "jav";

        System.out.println("Suggestions:");

        for (String word : dictionary) {
            if (word.startsWith(input)) {
                System.out.println(word);
            }
        }
    }
}
