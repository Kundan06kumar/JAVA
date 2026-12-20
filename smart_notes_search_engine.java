public class NotesSearch {
    public static void main(String[] args) {
        String[] notes = {
            "Java supports inheritance",
            "Python is used in machine learning",
            "Java supports multithreading",
            "SQL manages databases"
        };

        String keyword = "java";

        System.out.println("Search Results:");

        for (String note : notes) {
            if (note.toLowerCase().contains(keyword)) {
                System.out.println(note);
            }
        }
    }
}
