import java.util.*;

public class FileOrganizer {
    public static void main(String[] args) {
        String[] files = {
            "photo.jpg", "notes.pdf",
            "Main.java", "video.mp4", "report.pdf"
        };

        Map<String, List<String>> groups = new HashMap<>();

        for (String file : files) {
            String extension =
                file.substring(file.lastIndexOf('.') + 1);

            groups.computeIfAbsent(extension,
                k -> new ArrayList<>()).add(file);
        }

        groups.forEach((type, names) ->
            System.out.println(type + " : " + names));
    }
}
