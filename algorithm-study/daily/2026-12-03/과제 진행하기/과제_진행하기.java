import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

// 프로그래머스 Lv.2
public class 과제_진행하기 {

    public String[] solution(String[][] plans) {
        String[][] tasks = plans.clone();
        Arrays.sort(tasks, (a, b) -> a[1].compareTo(b[1]));

        for (int j = 0; j < tasks.length; j++) {
            String[] task = tasks[j];
            tasks[j] = new String[]{
                    task[0], String.valueOf(toMinutes(task[1])), task[2]
            };
        }

        Deque<String[]> ready = new ArrayDeque<>();
        List<String> success = new ArrayList<>();
        String[] currentTask = tasks[0];

        int i = 1;
        while (i < tasks.length) {
            int currentEnd = Integer.parseInt(currentTask[1])
                    + Integer.parseInt(currentTask[2]);
            String[] nextTask = tasks[i];
            int nextStart = Integer.parseInt(nextTask[1]);

            if (currentEnd < nextStart) {
                success.add(currentTask[0]);
                if (!ready.isEmpty()) {
                    String[] resumed = ready.pop();
                    currentTask = new String[]{
                            resumed[0], String.valueOf(currentEnd), resumed[1]
                    };
                    continue;
                }
            } else if (currentEnd == nextStart) {
                success.add(currentTask[0]);
            } else {
                String remaining = String.valueOf(currentEnd - nextStart);
                ready.push(new String[]{currentTask[0], remaining});
            }

            currentTask = nextTask;
            i++;
        }

        success.add(currentTask[0]);
        while (!ready.isEmpty()) {
            success.add(ready.pop()[0]);
        }
        return success.toArray(new String[0]);
    }

    private static int toMinutes(String time) {
        int hour = Integer.parseInt(time.substring(0, 2));
        int minute = Integer.parseInt(time.substring(3, 5));
        return hour * 60 + minute;
    }

    public static void main(String[] args) {
        과제_진행하기 solver = new 과제_진행하기();

        String[][] first = {
                {"korean", "11:40", "30"},
                {"english", "12:10", "20"},
                {"math", "12:30", "40"}
        };
        System.out.println(Arrays.toString(solver.solution(first))); // [korean, english, math]

        String[][] second = {
                {"science", "12:40", "50"},
                {"music", "12:20", "40"},
                {"history", "14:00", "30"},
                {"computer", "12:30", "100"}
        };
        System.out.println(Arrays.toString(solver.solution(second))); // [science, history, computer, music]

        String[][] third = {
                {"aaa", "12:00", "20"},
                {"bbb", "12:10", "30"},
                {"ccc", "12:40", "10"}
        };
        System.out.println(Arrays.toString(solver.solution(third))); // [bbb, ccc, aaa]
    }
}
