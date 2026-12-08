public class MeetingConflict {
    public static void main(String[] args) {
        int start1 = 10, end1 = 12;
        int start2 = 11, end2 = 13;

        if (start1 < end2 && start2 < end1) {
            System.out.println("Meeting Conflict!");
        } else {
            System.out.println("No Conflict!");
        }
    }
}
