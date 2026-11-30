import java.util.HashMap;
import java.util.Map;

// 프로그래머스 Lv.1
public class 폰켓몬 {

    public int solution(int[] nums) {
        Map<Integer, Integer> ponketmons = new HashMap<>();
        for (int num : nums) {
            ponketmons.put(num, ponketmons.getOrDefault(num, 0) + 1);
        }
        return Math.min(ponketmons.size(), nums.length / 2);
    }

    public static void main(String[] args) {
        폰켓몬 solution = new 폰켓몬();

        System.out.println(solution.solution(new int[]{3, 1, 2, 3})); // 2
        System.out.println(solution.solution(new int[]{3, 3, 3, 2, 2, 4})); // 3
        System.out.println(solution.solution(new int[]{3, 3, 3, 2, 2, 2})); // 2
    }
}
