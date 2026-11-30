import java.util.ArrayDeque;
import java.util.Queue;

// 프로그래머스 Lv.2
public class 미로_탈출 {

    private final int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    public int solution(String[] maps) {
        char[][] map = new char[maps.length][maps[0].length()];
        for (int i = 0; i < maps.length; i++) {
            map[i] = maps[i].toCharArray();
        }

        int[] start = new int[2];
        int[] lever = new int[2];
        int[] exit = new int[2];
        for (int i = 0; i < maps.length; i++) {
            if (maps[i].contains("S")) {
                start = new int[]{i, maps[i].indexOf("S")};
            }
            if (maps[i].contains("L")) {
                lever = new int[]{i, maps[i].indexOf("L")};
            }
            if (maps[i].contains("E")) {
                exit = new int[]{i, maps[i].indexOf("E")};
            }
        }

        int firstSeconds = bfs(start, lever, map);
        if (firstSeconds == -1) {
            return -1;
        }
        int secondSeconds = bfs(lever, exit, map);
        if (secondSeconds == -1) {
            return -1;
        }

        return firstSeconds + secondSeconds;
    }

    private int bfs(int[] start, int[] finish, char[][] map) {
        int height = map.length;
        int width = map[0].length;
        boolean[][] visited = new boolean[height][width];
        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[]{start[0], start[1], 0});
        visited[start[0]][start[1]] = true;

        while (!queue.isEmpty()) {
            int[] currentPosition = queue.poll();
            int currentI = currentPosition[0];
            int currentJ = currentPosition[1];
            int currentSeconds = currentPosition[2];
            for (int i = 0; i < directions.length; i++) {
                int[] currentDirection = directions[i];
                int nextI = currentI + currentDirection[0];
                int nextJ = currentJ + currentDirection[1];
                if (nextI < 0 || nextI >= height || nextJ < 0 || nextJ >= width || map[nextI][nextJ] == 'X' || visited[nextI][nextJ]) {
                    continue;
                }
                if (nextI == finish[0] && nextJ == finish[1]) {
                    return currentSeconds + 1;
                }
                queue.offer(new int[]{nextI, nextJ, currentSeconds + 1});
                visited[nextI][nextJ] = true;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        미로_탈출 solution = new 미로_탈출();

        System.out.println(solution.solution(new String[]{"SOOOL", "XXXXO", "OOOOO", "OXXXX", "OOOOE"})); // 16
        System.out.println(solution.solution(new String[]{"LOOXS", "OOOOX", "OOOOO", "OOOOO", "EOOOO"})); // -1
    }
}
