import java.util.HashSet;
import java.util.Set;

// 프로그래머스 Lv.2
public class 연속_부분_수열_합의_개수 {

    public int solution(int[] elements) {
        int n = elements.length;
        Set<Integer> sum = new HashSet<>();
        int[] dp = new int[n];
        dp[0] = elements[0];
        sum.add(elements[0]);
        for (int i = 1; i < n; i++) {
            sum.add(elements[i]);
            dp[i] = dp[i - 1] + elements[i];
        }

        for (int k = 2; k <= n; k++) {
            for (int start = 0; start < n; start++) {
                if (start == 0) {
                    sum.add(dp[(k - 1) % n]);
                    continue;
                }
                int end = (start + (k - 1)) % n;
                if (start < end) {
                    sum.add(dp[end] - dp[start - 1]);
                } else {
                    sum.add(dp[n - 1] - dp[start - 1] + dp[end]);
                }
            }
        }

        return sum.size();
    }

    public static void main(String[] args) {
        연속_부분_수열_합의_개수 solver = new 연속_부분_수열_합의_개수();
        System.out.println(solver.solution(new int[]{7, 9, 1, 1, 4})); // 18
    }
}
