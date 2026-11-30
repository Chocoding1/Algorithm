import java.time.LocalTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

// 프로그래머스 Lv.2
public class 호텔_대실 {

    public int solution(String[][] book_time) {
        int[][] bookings = new int[book_time.length][2];
        for (int i = 0; i < book_time.length; i++) {
            bookings[i][0] = toMinutes(book_time[i][0]);
            bookings[i][1] = toMinutes(book_time[i][1]) + 10;
        }
        Arrays.sort(bookings, Comparator.comparingInt(booking -> booking[0]));

        PriorityQueue<Integer> availableTimes = new PriorityQueue<>();
        int maxRooms = 0;

        for (int[] booking : bookings) {
            int checkIn = booking[0];
            while (!availableTimes.isEmpty() && availableTimes.peek() <= checkIn) {
                availableTimes.poll();
            }

            availableTimes.offer(booking[1]);
            maxRooms = Math.max(maxRooms, availableTimes.size());
        }

        return maxRooms;
    }

    private int toMinutes(String time) {
        LocalTime parsed = LocalTime.parse(time);
        return parsed.getHour() * 60 + parsed.getMinute();
    }

    public static void main(String[] args) {
        호텔_대실 solution = new 호텔_대실();
        System.out.println(solution.solution(new String[][]{{"15:00", "17:00"}, {"16:40", "18:20"}, {"14:20", "15:20"}, {"14:10", "19:20"}, {"18:20", "21:20"}})); // 3
        System.out.println(solution.solution(new String[][]{{"09:10", "10:10"}, {"10:20", "12:20"}})); // 1
        System.out.println(solution.solution(new String[][]{{"10:20", "12:30"}, {"10:20", "12:30"}, {"10:20", "12:30"}})); // 3
    }
}
