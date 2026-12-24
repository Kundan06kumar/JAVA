public class TextCompression {
    public static void main(String[] args) {
        String text = "AAABBCCCCDD";
        StringBuilder compressed = new StringBuilder();

        int count = 1;

        for (int i = 0; i < text.length(); i++) {
            if (i + 1 < text.length() &&
                    text.charAt(i) == text.charAt(i + 1)) {
                count++;
            } else {
                compressed.append(text.charAt(i));
                compressed.append(count);
                count = 1;
            }
        }

        System.out.println("Original: " + text);
        System.out.println("Compressed: " + compressed);
    }
}
