import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

// 프로그래머스 Lv.2
public class 리코쳇_로봇 {

    private final Map<String, int[]> directions = new HashMap<>();
    private boolean[][] visited;
    private Queue<int[]> queue;

    public int solution(String[] board) {
        directions.put("E", new int[]{0, 1});
        directions.put("S", new int[]{1, 0});
        directions.put("W", new int[]{0, -1});
        directions.put("N", new int[]{-1, 0});

        int startI = 0;
        int startJ = 0;
        for(int i=0; i<board.length; i++) {
            for (int j=0; j<board[0].length(); j++) {
                if (board[i].charAt(j) == 'R') {
                    startI = i;
                    startJ = j;
                }
            }
        }

        visited = new boolean[board.length][board[0].length()];
        queue = new ArrayDeque<>();
        queue.offer(new int[]{startI, startJ, 0});
        visited[startI][startJ] = true;

        while (!queue.isEmpty()) {
            int[] currentPosition = queue.poll();
            if (board[currentPosition[0]].charAt(currentPosition[1]) == 'G') {
                return currentPosition[2];
            }
            int[] movedPosition = move("E", currentPosition, board);
            checkPosition(movedPosition, currentPosition[2]);
            movedPosition = move("S", currentPosition, board);
            checkPosition(movedPosition, currentPosition[2]);
            movedPosition = move("W", currentPosition, board);
            checkPosition(movedPosition, currentPosition[2]);
            movedPosition = move("N", currentPosition, board);
            checkPosition(movedPosition, currentPosition[2]);
        }
        return -1;
    }

    private int[] move(String direction, int[] currentPosition, String[] board) {
        int[] currentDirection = directions.get(direction);
        int currentI = currentPosition[0];
        int currentJ = currentPosition[1];
        int h = board.length;
        int w = board[0].length();
        while (true) {
            int nextI = currentI + currentDirection[0];
            int nextJ = currentJ + currentDirection[1];

            if (nextI < 0 || nextI >= h || nextJ < 0 || nextJ >= w || board[nextI].charAt(nextJ) == 'D') {
                break;
            }
            currentI = nextI;
            currentJ = nextJ;
        }

        return new int[]{currentI, currentJ};
    }

    private void checkPosition(int[] position, int currentValue) {
        if (!visited[position[0]][position[1]]) {
            queue.offer(new int[]{position[0], position[1], currentValue + 1});
            visited[position[0]][position[1]] = true;
        }
    }

    public static void main(String[] args) {
        리코쳇_로봇 solution = new 리코쳇_로봇();
        System.out.println(solution.solution(new String[]{"...D..R", ".D.G...", "....D.D", "D....D.", "..D...."})); // 7
        System.out.println(solution.solution(new String[]{".D.R", "....", ".G..", "...D"})); // -1
    }
}
