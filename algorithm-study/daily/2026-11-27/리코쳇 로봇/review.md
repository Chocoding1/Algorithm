# 리코쳇 로봇

## 문제 정보 - Codex 작성

- 링크: https://school.programmers.co.kr/learn/courses/30/lessons/169199?language=java
- 플랫폼 / 난이도: 프로그래머스 Lv.2
- 풀이 날짜: 2026-11-27
- 핵심 유형: 격자 BFS·정지 위치·최소 이동 횟수
- 목표 시간: 40분 (120분 실전 안의 개별 참고 시간)
- 풀이 구분: 유형 비공개 신규
- 연결된 원본 문제: 없음
- Java 코드 경로: `daily/2026-11-27/리코쳇 로봇/리코쳇_로봇.java`

## 풀이 시간 배분 - Codex 작성

| 단계 | 할 일 | 권장 비율 | 이 문제 배분 | 누적 종료 시점 |
|---|---|---:|---:|---:|
| 1 | 문제 이해·제한 확인 | 20% | 8분 | 8분 |
| 2 | 단순 풀이·병목 찾기 | 20% | 8분 | 16분 |
| 3 | 접근 선택·풀이 흐름·정확성 확인 | 20% | 8분 | 24분 |
| 4 | Java 구현 | 25% | 10분 | 34분 |
| 5 | 예제·경계 검증 및 제출 | 15% | 6분 | 40분 |

> 개별 참고 시간 60%인 24분까지 설계를 구체화합니다. 실전의 순서·전환 시점과 마지막 검증은 날짜별 README에 한 번만 기록합니다.

## 풀이 중 시간대별 기록 - 사용자 작성

> 타이머 중에는 필요한 답만 짧게 메모합니다. 공식 풀이 후 결과와 실전 전체 회고는 타이머가 끝난 뒤 작성합니다.

### 0~20% (0~8분) — 문제와 제한 이해

지문에서 이동 한 번은 언제 끝나고, 어떤 경우에 목표에 도달했다고 봐?
-

`board`의 최대 가로·세로를 고려할 때 각 위치를 반복 확인하면 얼마나 걸릴까?
-

### 20~40% (8~16분) — 단순 풀이와 병목

가능한 방향을 계속 시도하는 단순한 풀이에서 어떤 계산이 반복될 수 있어?
-

그 계산을 반복하는 방식이 제한 안에 끝나는지 어떻게 판단할래?
-

### 40~60% (16~24분) — 설계 확정

시작부터 답을 반환하는 조건까지 네 설계를 한두 문장으로 설명할 수 있어?
-

네 방식이 반환한 이동 횟수가 최소라는 점을 어떻게 검증할래?
-

### 60% (24분) — 전환 판단 지점

지금 구현할 수 있는 설계가 있어? 아직 없다면 막힌 부분을 한 문장으로 적고 실전 전환 규칙을 확인해.
-

### 60~85% (24~34분) — Java 구현

방향을 선택했지만 바로 앞에서 막히면 네 코드는 어떤 결과를 기록해?
-

### 85~100% (34~40분) — 검증과 제출

목표 칸을 지나가기만 하는 입력과 목표 칸에 정확히 멈추는 입력을 구분해 확인했어?
-

### 선택 기록

출제 의도 알고리즘 추측은? 풀이 후 비교를 원할 때만 Codex 피드백 전에 작성합니다.
-

## 풀이 후 결과 - 사용자 작성

- 실제 풀이 시간: 45분 (예: `15분`)
- 풀이 외 제외 시간: 0분 (예: `0분` / `5분, 식사`)
- 결과: 성공 (예: `성공` / `실패` / `부분 성공`)
- 제출 결과: 첫 제출 통과 (예: `첫 제출 통과` / `첫 통과 전 오답 2회` / `미제출`)
- 설계 확정까지 걸린 시간: 13분 (예: `8분` / `설계 미확정`)
- 구현 실수: 없음 (예: `없음` / `배열 인덱스 경계 오류`)
- 막힌 지점·배운 점: 해시맵 전역변수 선언과 동시에 초기화하는 법 모름 (예: `없음` / `종료 조건을 잘못 설정함`)

## Codex 분석

- 힌트 수준(Codex 판정): 작은 힌트. `checkPosition`에서 큐 변수를 찾지 못한 컴파일 오류에 대해 스코프와 매개변수로 넘기는 방법을 설명했다.
- 복습 등급: B
- 등급 판정 근거: 13분에 설계를 확정하고 첫 제출로 통과했다. 실제 45분으로 목표 40분을 5분 넘겼고, Java 스코프 문법 도움을 받았다.
- 목표 시간 달성: 아니오 (45분 / 40분)
- 첫 시도 성공: 예 (사용자 기록 기준)
- 공식 출제 의도 알고리즘: 본문에 구체적인 알고리즘 분류는 명시되지 않음.
- Codex 추천 목표 알고리즘: 미끄러져 실제로 멈춘 위치를 정점으로 보고 최소 이동 횟수를 BFS로 탐색한다.
- 실제 풀이와 의도 알고리즘 비교: 일치. 한 번에 여러 칸을 지나도 멈출 때까지가 이동 한 번이다. 멈춘 위치만 큐에 넣고, 처음 넣을 때 방문을 표시한다. 각 이동의 비용이 1이므로 처음 꺼낸 목표 위치의 이동 횟수가 최소다. 출발한 자리에서 움직이지 못해도 방문이 이미 표시되어 큐에 다시 들어가지 않는다.
- 코드 개선 포인트: 방향 네 개를 상수 배열로 두고 한 번의 반복문으로 처리하면 `move()`와 `checkPosition()` 호출을 네 번 나열할 필요가 없다. 거리 배열의 `-1`을 미방문 표시로 사용하면 큐·방문 상태를 호출마다 지역 변수로 둘 수 있다.
- Java 문법: 방향 네 개를 필드 선언과 동시에 넣으려면 `Map.of("E", new int[]{0, 1}, "S", new int[]{1, 0}, "W", new int[]{0, -1}, "N", new int[]{-1, 0})`를 사용한다. Java 9부터 쓸 수 있으며 `put()`이 필요한 경우 `new HashMap<>(Map.of(...))`로 복사한다. 방향을 바꿀 일이 없다면 `private static final Map<String, int[]> DIRECTIONS`로 선언해 두고 조회만 한다.
- 시간·공간복잡도: 행 수 `H`, 열 수 `W`에서 최대 `H × W`개의 정지 위치를 한 번씩 처리한다. 각 위치의 네 방향을 끝까지 훑어 최악 시간은 `O(H × W × (H + W))`, 추가 공간은 `O(H × W)`다.
- 로컬 검증: 사용자 코드와 개선안을 공식 예제 2개, 목표를 지나치기만 하는 경우·목표에서 바로 멈추는 경우·시작점이 갇힌 경우, 무작위 보드 1,000개에서 비교했다.
- 오류 분류: Java 변수 스코프·컴파일.
- 다음에 적용할 규칙: 최단 이동 문제에서는 “한 번의 이동이 끝날 때 어디에 있는가?”를 먼저 정한다. 지나친 칸과 이동이 끝난 칸을 구분한다.

### 클린 코드 예시

```java
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

class Solution {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int solution(String[] board) {
        int height = board.length;
        int width = board[0].length();
        int[][] distance = new int[height][width];
        for (int[] row : distance) {
            Arrays.fill(row, -1);
        }

        int[] start = findStart(board);
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(start);
        distance[start[0]][start[1]] = 0;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int moves = distance[current[0]][current[1]];
            if (board[current[0]].charAt(current[1]) == 'G') {
                return moves;
            }

            for (int[] direction : DIRECTIONS) {
                int row = current[0];
                int col = current[1];
                while (true) {
                    int nextRow = row + direction[0];
                    int nextCol = col + direction[1];
                    if (nextRow < 0 || nextRow >= height || nextCol < 0
                            || nextCol >= width || board[nextRow].charAt(nextCol) == 'D') {
                        break;
                    }
                    row = nextRow;
                    col = nextCol;
                }

                if (distance[row][col] == -1) {
                    distance[row][col] = moves + 1;
                    queue.offer(new int[]{row, col});
                }
            }
        }

        return -1;
    }

    private int[] findStart(String[] board) {
        for (int row = 0; row < board.length; row++) {
            int col = board[row].indexOf('R');
            if (col >= 0) {
                return new int[]{row, col};
            }
        }
        throw new IllegalArgumentException("시작 위치가 없습니다.");
    }
}
```

## 반복 복습

- D+1: 2026-12-02 시험 후 2분 회상. 목표 칸을 지나갈 때와 그 칸에서 멈출 때를 구분하고, 처음 목표에 도착한 횟수가 최소인 이유를 설명한다.
- D+3: 2026-12-03 후보. 이동 불가·방문 처리 시점·네 방향을 검사하는 비용을 짧게 복기한다.
- D+7: 2026-12-07 후보. 이동 한 번의 결과를 먼저 정의해야 하는 새 변형.
- 동일 문제 재도전 예정일: 생략.
- 재도전·변형 결과: 대상 아님.
- D+7 변형 전이 결과: 예정.
