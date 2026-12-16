import java.util.*;

public class MazeBFS {
    public static void main(String[] args) {
        int[][] maze = {
            {0, 0, 1},
            {1, 0, 1},
            {0, 0, 0}
        };

        int[][] distance = new int[3][3];

        for (int[] row : distance) {
            Arrays.fill(row, -1);
        }

        Queue<int[]> queue = new LinkedList<>();

        queue.add(new int[]{0, 0});
        distance[0][0] = 0;

        int[][] directions = {
            {0, 1}, {1, 0}, {0, -1}, {-1, 0}
        };

        while (!queue.isEmpty()) {
            int[] current = queue.poll();

            for (int[] d : directions) {
                int r = current[0] + d[0];
                int c = current[1] + d[1];

                if (r >= 0 && r < 3 && c >= 0 && c < 3
                        && maze[r][c] == 0 && distance[r][c] == -1) {

                    distance[r][c] =
                        distance[current[0]][current[1]] + 1;

                    queue.add(new int[]{r, c});
                }
            }
        }

        System.out.println("Shortest Path: " + distance[2][2]);
    }
}
