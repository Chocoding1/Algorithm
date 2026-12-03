# 과제 진행하기

## 문제 정보 - Codex 작성

- 링크: https://school.programmers.co.kr/learn/courses/30/lessons/176962?language=java
- 플랫폼 / 난이도: 프로그래머스 Lv.2
- 풀이 날짜: 2026-12-03
- 핵심 유형: 시각순 정렬·스택·과제 진행 시뮬레이션
- 목표 시간: 35분
- 풀이 구분: 유형 비공개 신규
- 연결된 원본 문제: 없음
- Java 코드 경로: `daily/2026-12-03/과제 진행하기/과제_진행하기.java`
- 학습 코드: Java 파일에는 사용자의 흐름을 유지한 분 단위 수정본을 저장했다. 아래 개선 코드에는 Codex가 처음 작성한 `Task` 방식이 있다. 플랫폼 제출 결과는 미제출이다.

## 풀이 시간 배분 - Codex 작성

| 단계 | 할 일 | 권장 비율 | 이 문제 배분 | 누적 종료 시점 |
| --- | --- | ---: | ---: | ---: |
| 1 | 문제 이해·제한 확인 | 20% | 7분 | 7분 |
| 2 | 단순 풀이·병목 찾기 | 20% | 7분 | 14분 |
| 3 | 접근 선택·풀이 흐름·정확성 확인 | 20% | 7분 | 21분 |
| 4 | Java 구현 | 25% | 9분 | 30분 |
| 5 | 예제·경계 검증 및 제출 | 15% | 5분 | 35분 |

> 21분까지 설계를 점검합니다. 아직 구현 가능한 설계가 없다면 작은 힌트를 요청하고, 추가 10분간 진전이 없을 때 핵심 힌트를 판단합니다.

## 풀이 중 시간대별 기록 - 사용자 작성

> 각 질문 아래에 한두 문장으로 답합니다. 구현 중 특이사항이 없으면 비워도 됩니다.

### 0~20% (0~7분) — 문제와 제한 이해

`plans[i]`의 세 값 중 시각과 걸리는 시간은 각각 어느 값이야?
-

`plans`에 최대 1,000개가 들어올 때, 네 풀이에서 감당할 연산량을 어느 정도로 잡을래?
-

### 20~40% (7~14분) — 단순 풀이와 병목

가장 단순하게 예제를 처음부터 끝까지 따라간다면, 과제 수가 늘 때 어느 작업을 여러 번 하게 돼?
-

### 40~60% (14~21분) — 설계 확정

어떤 조건을 만족한 순간부터 과제 이름을 결과에 넣어도 되는지 한 문장으로 설명할 수 있어?
-

예제 하나에서 네 풀이가 결과의 첫 번째 과제를 어떻게 확정하는지 설명할 수 있어?
-

### 60% (21분) — 힌트 판단 지점

지금까지 정한 것 중 어느 부분이 아직 구현으로 이어지지 않았어? 설계가 확정됐다면 비워 둡니다.
-

### 60~85% (21~30분) — Java 구현

`plans`에 적힌 순서와 실제 시작하는 순서가 다른 예제를 네 코드로 따라가 봤어?
-

### 85~100% (30~35분) — 검증과 제출

한 과제가 끝나는 시각에 새 과제가 시작하는 입력의 결과를 손으로 계산해 비교했어?
-

마지막 예정 과제의 시작 시각 이후에도 끝나지 않은 과제가 있는 예제를 검증했어?
-

### 선택 기록

출제 의도 알고리즘 추측은? 풀이 후 비교를 원할 때만 Codex 피드백 전에 작성합니다.
-

## 풀이 후 결과 - 사용자 작성

- 실제 풀이 시간: 1시간 30분 (예: `15분`)
- 풀이 외 제외 시간: 0분 (예: `0분` / `5분, 식사`)
- 결과: 실패 (예: `성공` / `실패` / `부분 성공`)
- 제출 결과: 미제출 (예: `첫 제출 통과` / `첫 통과 전 오답 2회` / `미제출`)
- 설계 확정까지 걸린 시간: 21분 (예: `8분` / `설계 미확정`)
- 구현 실수: 없음 (예: `없음` / `배열 인덱스 경계 오류`)
- 막힌 지점·배운 점: 23:50에서 다음 날로 넘어가는 경우를 고려하지 못 함. 시각을 경과 시간(분)으로 치환해서 비교해야 했음 (예: `없음` / `종료 조건을 잘못 설정함`)

## Codex 분석

- 힌트 수준(Codex 판정): 정답 코드. 독립 풀이를 종료한 뒤 자정 반례와 정수 분 변환을 확인했고, 요청에 따라 두 가지 학습용 코드를 작성했다.
- 복습 등급: C
- 등급 판정 근거: 21분에 설계를 잡았지만 90분에 독립 풀이 실패·미제출로 종료했다. 이후 자정 문제를 확인하고 완성 코드를 요청했다.
- 목표 시간 달성: 아니오 (90분 / 35분)
- 첫 시도 성공: 아니오 (미제출, 오답 제출 0회)
- 공식 출제 의도 알고리즘: 공식 문제 설명에 알고리즘 유형이 명시되지 않음.
- Codex 추천 목표 알고리즘: 시작 시각순 정렬 후 스택으로 중단·재개를 처리하는 시뮬레이션.
- 실제 풀이와 목표 비교: 접근은 일치한다. 시작 시각을 `HH:mm` 문자열로 정렬하고, 가장 최근에 중단한 과제를 스택에서 꺼내는 설계가 타당하다.
- 풀이 전 사고와 실제 코드의 차이: 종료 시각을 `LocalTime`으로 계산해 자정 이후의 값이 당일 새 과제의 시작 시각보다 이른 것처럼 비교됐다.
- 재현 입력: `aaa(23:00, 10분)`, `bbb(23:40, 40분)`, `ccc(23:50, 10분)`. `bbb`의 종료 시각은 다음 날 00:20이다. 원래 코드는 `00:20 < 23:50`으로 비교해 `bbb`를 먼저 완료한다. 분으로 계산하면 `1460 > 1430`이므로 `bbb`는 30분을 남기고 중단하며, `aaa → ccc → bbb` 순으로 끝난다.
- 저장한 수정본: 종료 시각은 시작 시각에 남은 분을 더하고, 중단 시 잔여 시간은 종료 시각에서 다음 과제 시작 시각을 뺀다. 재개 뒤 `continue`로 `i`를 유지해서 재개한 과제도 같은 다음 과제와 비교한다. 종료와 다음 시작이 같으면 종료한 과제를 먼저 기록하고 바로 새 과제로 넘어간다.
- 코드 개선 포인트: 아래 `Task` 방식은 입력에서 시간을 한 번만 정수로 읽고, 각 시작 시각 사이에 확보한 분을 스택 위 과제에 쓴다. 과제를 중단해도 같은 객체의 남은 분만 갱신한다. 수정본의 반복 파싱과 중단·재개 시 배열 할당을 줄인다.
- 시간·공간복잡도: 두 풀이 모두 정렬이 시간 `O(N log N)`이고, 정렬 후 과제 처리는 `O(N)`이다. 수정본의 각 반복은 새 과제로 넘어가거나 과제 하나를 완료하고, `Task` 방식은 과제를 완료할 때만 꺼내며 구간 시간이 소진되면 다음 구간으로 넘어간다. 보조 공간은 모두 `O(N)`이다.
- 로컬 검증: Java 21에서 두 코드 모두 공식 예제 3개, 자정·동시각·마지막 과제 직전 중단 예제 3개를 통과했다. 무작위 5,000건과 과제 1,000개 입력의 완료 순서는 1분씩 진행하는 별도 구현과 일치했다.
- 풀이 후 새로 배운 점: 같은 날의 시작 시각은 `HH:mm` 문자열 순으로 정렬할 수 있고, 자정을 넘을 수 있는 종료 시각은 0시 기준 경과 분으로 계산해야 순서가 보존된다. 예를 들어 다음 날 00:20은 1460분이다.
- 복습에 포함할 학습 포인트: 자정 반례와 종료 시각이 다음 시작 시각과 정확히 같은 경우를 손으로 추적한다. 재도전에서는 스택에 담을 값과 시간이 남았을 때의 재개 순서를 먼저 정한다.
- 오류 분류: 구현·시간 표현·시간 관리.

### 개선 코드 — `Task` 객체와 다음 과제 시작까지 남은 시간

```java
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;

class Solution {

    public String[] solution(String[][] plans) {
        Task[] tasks = new Task[plans.length];
        for (int i = 0; i < plans.length; i++) {
            String[] plan = plans[i];
            int startMinute = toMinutes(plan[1]);
            int duration = Integer.parseInt(plan[2]);
            tasks[i] = new Task(plan[0], startMinute, duration);
        }
        Arrays.sort(tasks, Comparator.comparingInt(task -> task.startMinute));

        Deque<Task> unfinished = new ArrayDeque<>();
        String[] completed = new String[tasks.length];
        int completedCount = 0;

        for (int i = 0; i < tasks.length - 1; i++) {
            Task scheduled = tasks[i];
            unfinished.push(scheduled);
            int availableMinutes = tasks[i + 1].startMinute - scheduled.startMinute;

            while (availableMinutes > 0 && !unfinished.isEmpty()) {
                Task current = unfinished.peek();
                if (current.remainingMinutes > availableMinutes) {
                    current.remainingMinutes -= availableMinutes;
                    break;
                }

                availableMinutes -= current.remainingMinutes;
                completed[completedCount++] = unfinished.pop().name;
            }
        }

        unfinished.push(tasks[tasks.length - 1]);
        while (!unfinished.isEmpty()) {
            completed[completedCount++] = unfinished.pop().name;
        }
        return completed;
    }

    private static int toMinutes(String time) {
        int hour = Integer.parseInt(time.substring(0, 2));
        int minute = Integer.parseInt(time.substring(3, 5));
        return hour * 60 + minute;
    }

    private static final class Task {
        final String name;
        final int startMinute;
        int remainingMinutes;

        Task(String name, int startMinute, int remainingMinutes) {
            this.name = name;
            this.startMinute = startMinute;
            this.remainingMinutes = remainingMinutes;
        }
    }
}
```

## 반복 복습

- D+1: 생략 (C등급).
- D+3: 동일 문제 재도전에 통합.
- D+7: 독립 재도전 성공 후 7일 뒤 새 변형 후보.
- 동일 문제 재도전 예정일: 2026-12-07 후보. 가장 가까운 평일에 코드 없이 재구현하고 자정·동시각 경계를 확인한다.
- 재도전·변형 결과: 예정.
- D+7 변형 전이 결과: 재도전 결과 대기.
