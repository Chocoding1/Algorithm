import java.util.ArrayDeque;
import java.util.Queue;

// 프로그래머스 Lv.2
public class 숫자_변환하기_재도전 {

    public int solution(int x, int y, int n) {
        int[] dp = new int[y + 1];
        Queue<int[]> queue = new ArrayDeque<>();

        queue.offer(new int[]{x, 0});

        while(!queue.isEmpty()) {
            int[] currentElement = queue.poll();
            int currentNumber = currentElement[0];
            int currentCount = currentElement[1];
            if (currentNumber == y) {
                return currentCount;
            }

            int nextNumberMulti3 = currentNumber * 3;
            if (nextNumberMulti3 <= y && dp[nextNumberMulti3] == 0) {
                dp[nextNumberMulti3] = currentCount + 1;
                queue.offer(new int[]{nextNumberMulti3, currentCount + 1});
            }
            int nextNumberMulti2 = currentNumber * 2;
            if (nextNumberMulti2 <= y && dp[nextNumberMulti2] == 0) {
                dp[nextNumberMulti2] = currentCount + 1;
                queue.offer(new int[]{nextNumberMulti2, currentCount + 1});
            }
            int nextNumberPlusN = currentNumber + n;
            if (nextNumberPlusN <= y && dp[nextNumberPlusN] == 0) {
                dp[nextNumberPlusN] = currentCount + 1;
                queue.offer(new int[]{nextNumberPlusN, currentCount + 1});
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        숫자_변환하기_재도전 solver = new 숫자_변환하기_재도전();

        System.out.println(solver.solution(10, 40, 5)); // 2
        System.out.println(solver.solution(10, 40, 30)); // 1
        System.out.println(solver.solution(2, 5, 4)); // -1
    }
}
