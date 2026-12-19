public class DownloadTime {
    public static void main(String[] args) {
        double fileSizeMB = 500;
        double speedMbps = 20;

        double seconds = (fileSizeMB * 8) / speedMbps;

        System.out.println("Download Time: " + seconds + " seconds");
        System.out.println("Minutes: " + seconds / 60);
    }
}
