import java.util.HashMap;
import java.util.Map;

// 프로그래머스 Lv.1
public class 공원_산책 {

    private Map<String, int[]> directions;

    public int[] solution(String[] park, String[] routes) {
        directions = new HashMap<>();
        directions.put("E", new int[]{0, 1});
        directions.put("S", new int[]{1, 0});
        directions.put("W", new int[]{0, -1});
        directions.put("N", new int[]{-1, 0});

        int startH = 0;
        int startW = 0;
        for (int i=0; i < park.length; i++) {
            for (int j=0; j < park[0].length(); j++) {
                if (park[i].charAt(j) == 'S') {
                    startH = i;
                    startW = j;
                }
            }
        }

        for (String route : routes) {
            String[] move = route.split(" ");
            int[] direction = directions.get(move[0]);
            int distance = Integer.parseInt(move[1]);
            for (int i=1; i <= distance; i++) {
                int nextH = startH + direction[0] * i;
                int nextW = startW + direction[1] * i;
                if (!canMove(nextH, nextW, park)) {
                    break;
                }
                if (i == distance) {
                    startH = nextH;
                    startW = nextW;
                }
            }
        }
        return new int[]{startH, startW};
    }

    private boolean canMove(int destinationH, int destinationW, String[] park) {
        return (0 <= destinationH && destinationH < park.length && 0 <= destinationW && destinationW < park[0].length() && park[destinationH].charAt(destinationW) != 'X');
    }

    public static void main(String[] args) {
        공원_산책 solution = new 공원_산책();
        System.out.println(java.util.Arrays.toString(solution.solution(new String[]{"SOO", "OOO", "OOO"}, new String[]{"E 2", "S 2", "W 1"}))); // [2, 1]
        System.out.println(java.util.Arrays.toString(solution.solution(new String[]{"SOO", "OXX", "OOO"}, new String[]{"E 2", "S 2", "W 1"}))); // [0, 1]
        System.out.println(java.util.Arrays.toString(solution.solution(new String[]{"OSO", "OOO", "OXO", "OOO"}, new String[]{"E 2", "S 3", "W 1"}))); // [0, 0]
    }
}
