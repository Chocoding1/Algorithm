import java.util.*;

// 프로그래머스 Lv.2
public class 호텔_대실_재도전 {

    public int solution(String[][] book_time) {
        int[][] books = new int[book_time.length][book_time[0].length];
        for (int i = 0; i < book_time.length; i++) {
            for (int j = 0; j < book_time[0].length; j++) {
                books[i][j] = toMinutes(book_time[i][j]);
            }
        }

        Arrays.sort(books, (a, b) -> Integer.compare(a[0], b[0]));

        int answer = 0;
        int roomCount = 0;
        PriorityQueue<Integer> bookedRooms = new PriorityQueue<>();
        for (int[] book : books) {
            int checkIn = book[0];
            int checkOut = book[1];
            while (!bookedRooms.isEmpty()) {
                if (bookedRooms.peek() + 10 > checkIn) {
                    break;
                }
                bookedRooms.poll();
            }
            bookedRooms.offer(checkOut);
            answer = Math.max(answer, bookedRooms.size());
        }

        return answer;
    }

    private int toMinutes(String time) {
        String[] splittedTime = time.split(":");
        return Integer.parseInt(splittedTime[0]) * 60 + Integer.parseInt(splittedTime[1]);
    }

    public static void main(String[] args) {
        호텔_대실_재도전 solver = new 호텔_대실_재도전();

        String[][] first = {
                {"15:00", "17:00"}, {"16:40", "18:20"}, {"14:20", "15:20"},
                {"14:10", "19:20"}, {"18:20", "21:20"}
        };
        System.out.println(solver.solution(first)); // 3
        System.out.println(solver.solution(
                new String[][]{{"09:10", "10:10"}, {"10:20", "12:20"}})); // 1
        System.out.println(solver.solution(
                new String[][]{{"10:20", "12:30"}, {"10:20", "12:30"}, {"10:20", "12:30"}})); // 3
    }
}
