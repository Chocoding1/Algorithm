// 프로그래머스 Lv.3
public class 스티커_모으기_2 {

    public int solution(int[] sticker) {
        int n = sticker.length;
        if (n == 1) {
            return sticker[0];
        }

        // 양끝이 이웃이므로 각 경우에 한쪽 끝만 후보로 둔다.
        int withoutLast = maxLinearSum(sticker, 0, n - 2);
        int withoutFirst = maxLinearSum(sticker, 1, n - 1);
        return Math.max(withoutLast, withoutFirst);
    }

    private int maxLinearSum(int[] sticker, int start, int end) {
        int twoBack = 0;
        int oneBack = 0;

        for (int i = start; i <= end; i++) {
            int skip = oneBack;
            int take = twoBack + sticker[i];
            int currentBest = Math.max(skip, take);

            twoBack = oneBack;
            oneBack = currentBest;
        }

        return oneBack;
    }

    public static void main(String[] args) {
        스티커_모으기_2 solution = new 스티커_모으기_2();

        System.out.println(solution.solution(new int[]{14, 6, 5, 11, 3, 9, 2, 10})); // 36
        System.out.println(solution.solution(new int[]{1, 3, 2, 5, 4})); // 8
    }
}
