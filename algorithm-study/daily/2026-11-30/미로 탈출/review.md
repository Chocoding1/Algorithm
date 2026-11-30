# 미로 탈출

## 문제 정보 - Codex 작성

- 링크: https://school.programmers.co.kr/learn/courses/30/lessons/159993?language=java
- 플랫폼 / 난이도: 프로그래머스 Lv.2
- 풀이 날짜: 2026-11-30
- 핵심 유형: 격자 BFS·필수 경유점·최단거리
- 목표 시간: 40분 (4문제 실전의 개별 참고 시간)
- 풀이 구분: 유형 비공개 신규
- 연결된 원본 문제: 없음
- Java 코드 경로: `daily/2026-11-30/미로 탈출/미로_탈출.java`

## 풀이 시간 배분 - Codex 작성

| 단계 | 할 일 | 권장 비율 | 이 문제 배분 | 누적 종료 시점 |
|---|---|---:|---:|---:|
| 1 | 문제 이해·제한 확인 | 20% | 8분 | 8분 |
| 2 | 단순 풀이·병목 찾기 | 20% | 8분 | 16분 |
| 3 | 접근 선택·풀이 흐름·정확성 확인 | 20% | 8분 | 24분 |
| 4 | Java 구현 | 25% | 10분 | 34분 |
| 5 | 예제·경계 검증 및 제출 | 15% | 6분 | 40분 |

> 개별 참고 시간의 60%는 24분입니다. 공통 타이머의 순서·전환·마지막 검증은 날짜별 README에 한 번만 기록합니다.

## 풀이 중 시간대별 기록 - 사용자 작성

> 타이머 중에 필요한 메모만 질문 아래에 한두 문장으로 적습니다. 풀이 후 결과는 타이머가 끝난 뒤 작성합니다.

### 0~20% (0~8분) — 문제와 제한 이해

어떤 조건을 만족하면 미로에서 탈출했다고 말할 수 있어?
-

`maps`의 가로와 세로가 최대일 때 칸 수는 얼마야?
-

### 20~40% (8~16분) — 단순 풀이와 병목

가능한 이동을 그대로 모두 확인하면 어떤 확인이 반복될까?
-

### 40~60% (16~24분) — 설계 확정

네 방식이 출력하는 시간이 가능한 가장 짧은 시간인 근거는 뭐야?
-

끝까지 탈출할 수 없다는 건 언제 확정할 수 있어?
-

### 60% (24분) — 진행 판단

지금 바로 구현할 수 있어? 아직 막혀 있다면 막힌 부분을 한 줄로 적어 봐.
-

### 60~85% (24~34분) — Java 구현

가로와 세로가 다른 입력에서도 `maps[row].charAt(col)`을 읽기 전에 각각 범위를 확인하고 있어?
-

### 85~100% (34~40분) — 검증과 제출

출구를 먼저 지나갈 수 있는 입력과 끝까지 탈출할 수 없는 입력을 확인했어?
-

### 선택 기록

어떤 접근으로 풀었어? 유형 비교를 원하면 예상한 출제 의도도 한 줄로 적어 봐.
-

## 풀이 후 결과 - 사용자 작성

- 실제 풀이 시간: 24분 (예: `15분`)
- 풀이 외 제외 시간: 0분 (예: `0분` / `5분, 식사`)
- 결과: 성공 (예: `성공` / `실패` / `부분 성공`)
- 제출 결과: 첫 제출 통과 (예: `첫 제출 통과` / `첫 통과 전 오답 2회` / `미제출`)
- 설계 확정까지 걸린 시간: 7분 (예: `8분` / `설계 미확정`)
- 구현 실수: 없음 (예: `없음` / `배열 인덱스 경계 오류`)
- 막힌 지점·배운 점: 없음 (예: `없음` / `종료 조건을 잘못 설정함`)

## Codex 분석

- 힌트 수준(Codex 판정): 없음. 확인된 대화에 이 문제 풀이에 대한 사전 힌트가 없다.
- 복습 등급: A
- 등급 판정 근거: 7분에 설계를 확정하고, 목표 40분 안에 24분으로 첫 제출 통과했다. 두 구간의 최단거리와 도달 불가를 정확하게 처리했다.
- 목표 시간 달성: 예 (24분 / 40분).
- 첫 시도 성공: 예 (사용자 회고 기준).
- 공식 출제 의도 알고리즘: 공식 문제 본문에 명시 없음.
- 실제 풀이와 추천 목표 비교: 일치. 시작점에서 레버까지, 레버에서 출구까지 BFS를 두 번 실행한다. 모든 성공 경로는 레버를 지나며 양쪽 구간의 최단 경로를 이어 붙일 수 있어서 두 최단거리의 합이 전체 최단거리다. 둘 중 하나라도 도달 불가면 `-1`이다.
- 정답성 근거: 칸 이동의 비용이 모두 1이다. 큐에 넣을 때 방문 처리하므로 같은 칸이 중복으로 들어가지 않고, 목표에 처음 도달한 거리가 최단이다. 두 BFS는 방문 정보가 각각 있어 이미 지나간 칸을 레버를 작동시킨 뒤 다시 지나갈 수 있다.
- 로컬 검증: 공식 예제, 레버 전 출구 통과, 레버 도달 후 출구 차단, 직사각형 격자와 무작위 입력을 레버 상태를 포함하는 별도의 탐색으로 대조했다.
- 코드 개선 포인트: `String[]`에서 `charAt`으로 바로 읽으면 `char[][]` 복사를 줄일 수 있다. 위치 검색은 `indexOf` 결과로 발견 여부도 확인할 수 있다. 행 `H`, 열 `W`에서 시간과 추가 공간은 둘 다 `O(HW)`이고 배열 할당과 행 검색이 줄어든다.
- 다음에 적용할 규칙: 반드시 거쳐야 하는 지점이 있다면, 두 구간의 최단 경로를 이어도 다음 구간의 조건이 달라지지 않는지 확인한다.

### 클린 코드 예시

```java
import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int[][] DIRECTIONS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

    public int solution(String[] maps) {
        int[] start = find(maps, 'S');
        int[] lever = find(maps, 'L');
        int[] exit = find(maps, 'E');

        int toLever = shortestDistance(maps, start, lever);
        if (toLever == -1) {
            return -1;
        }

        int toExit = shortestDistance(maps, lever, exit);
        return toExit == -1 ? -1 : toLever + toExit;
    }

    private int[] find(String[] maps, char target) {
        for (int row = 0; row < maps.length; row++) {
            int col = maps[row].indexOf(target);
            if (col >= 0) {
                return new int[]{row, col};
            }
        }
        throw new IllegalArgumentException("필수 위치를 찾을 수 없습니다.");
    }

    private int shortestDistance(String[] maps, int[] start, int[] target) {
        int height = maps.length;
        int width = maps[0].length();
        boolean[][] visited = new boolean[height][width];
        Queue<int[]> queue = new ArrayDeque<>();
        queue.offer(new int[]{start[0], start[1], 0});
        visited[start[0]][start[1]] = true;

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            if (current[0] == target[0] && current[1] == target[1]) {
                return current[2];
            }

            for (int[] direction : DIRECTIONS) {
                int row = current[0] + direction[0];
                int col = current[1] + direction[1];
                if (row < 0 || row >= height || col < 0 || col >= width
                        || maps[row].charAt(col) == 'X' || visited[row][col]) {
                    continue;
                }
                visited[row][col] = true;
                queue.offer(new int[]{row, col, current[2] + 1});
            }
        }

        return -1;
    }
}
```

## 반복 복습

- D+1: 생략.
- D+3: 2026-12-03 후보, 2분. 두 최단거리의 합이 정답인 이유와 레버 전 출구 통과·두 번째 구간 도달 불가를 회상한다. 선순위 회상과 겹치면 다음 학습일로 이월한다.
- D+7: 2026-12-07 이후 후보. 필수 경유점 또는 조건이 다른 새 최단거리 문제로 확인한다.
- 동일 문제 재도전 예정일: 생략.
- D+7 변형 전이 결과: 예정.
