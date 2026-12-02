# 12월 1일 우아한형제들 신입 코딩테스트 최종 점검

12월 1일은 Java 3문제와 SQL 1문제를 180분에 푼다. 설명회에서 안내한 100점 만점의 부분 점수, IDE 금지, 제출 코드 검토를 기준으로 준비한다. 실전 목표는 안정적으로 풀 수 있는 Java 2문제와 SQL 1문제의 제출을 확보하고, 남은 문항에서 검증 가능한 점수를 얻는 것이다.

## 시험 직전 25분 요약

[import](#import-빠른-구분) · [길이와 배열](#길이와-기본-문법) · [큐와 스택](#큐스택우선순위-큐) · [List와 문자열](#문자열배열리스트) · [정렬과 비교](#정렬비교맵집합) · [LocalDate와 LocalTime](#localdate와-localtime) · [유형 복기](#유형-복기)

| 시간 | 확인할 것 |
| --- | --- |
| 7분 | 웹 편집기용 Java 문법을 안 보고 한 번 쓴다. `import java.util.*;`, 배열 `.length`·문자열 `.length()`·컬렉션 `.size()`, `charAt(i)`, 큐의 `offer/poll/peek`, `getOrDefault`, `Integer.compare`, 곱하기 전 `long` 변환을 확인한다. |
| 8분 | 미로 탈출과 스티커를 코드 없이 복기한다. BFS는 같은 비용의 이동에서 큐에 넣을 때 방문을 표시하고 도달 불가를 확인한다. DP는 상태·초기값·갱신·답을 먼저 쓴다. 스티커에서는 각 칸을 고를지 건너뛸지 비교하고, 원형의 양끝 충돌은 두 구간으로 처리한다. |
| 5분 | SQL은 결과 한 행의 의미, 필터의 대상, 집계할 단위를 한 문장씩 적는다. `WHERE`는 원본 행 조건, `HAVING`은 집계한 그룹 조건이다. 각 행에 전체 최댓값이 필요하면 별도 스칼라 서브쿼리로 구한다. 중복·날짜 범위·출력 별칭·정렬 방향을 확인한다. |
| 5분 | 웹 편집기에서 실행과 제출의 위치를 확인한다. 컴파일 오류가 여러 개면 첫 오류의 `symbol`을 읽고, 배열 예외면 첫 사용자 메서드의 `[]`에 넣는 식을 확인한다. 제출 직전 Java 경계 입력 하나, SQL 필터와 출력 기준을 다시 본다. |

시험 시작 후 10분에 네 문제를 훑고 곧바로 구현할 수 있는 문제부터 푼다. 한 문제에 25분을 써도 설계가 없다면 전환한다. 공개된 작은 제한을 푸는 정확한 코드가 있으면 복잡도와 병목을 짧게 주석으로 남기고 제출한다. 마지막 20분은 예제·경계·임시 출력·문항별 제출 상태를 확인하는 데 남긴다.

주석은 코드에서 바로 읽기 어려운 판단만 남긴다. `// 큐에 넣을 때 방문 표시해 같은 칸의 중복 삽입을 막는다.`처럼 선택한 이유를 쓴다. 일부 제한만 처리할 수 있다면 검증한 범위와 현재 시간복잡도를 적는다.

11월 30일 세트에서는 폰켓몬 4분, 미로 탈출 24분, SQL 6분에 첫 제출로 통과했다. 폰켓몬은 빠른 제출 연습용, 미로와 SQL은 최근 익힌 기술을 새 조건에 쓰는 연습용이었다. 스티커 원형 DP는 42분에 독립 해결하지 못했다. 이 기록으로 공통 운영과 취약점은 점검할 수 있고, 실제 시험의 난이도나 합격선은 공개 자료에서 확인하지 못했다.

## 11월 30일 4문제 실전 연습

작년 유형과 평균 2.5솔브는 전달받은 참고 정보다. 올해 설명회에서는 쉬운 문제와 변별력 문제를 섞는다고 안내했다. 문항별 유형·배점·합격선은 공개 자료에서 확인하지 못했다. 최근 11월 27일 세트에서는 Java 세 문제 모두 11~15분에 타당한 접근을 잡았고 두 문제를 첫 제출로 통과했다. 배열·문자열, 큐 스코프, 자정을 넘는 시간 표현에서 시간이 들었다. SQL 두 문제는 합계 20분 10초에 통과했고 진료과 필터와 `BETWEEN` 문법을 확인했다. 11월 28~29일 실전 결과는 저장된 기록에서 확인하지 못했다. [11월 27일 전체 리뷰](../2026-11-27/README.md#codex-학습-요약--전체-리뷰)

사전 테스트를 아직 완료하지 않았다면 먼저 진행한다. 실전 연습은 프로그래머스 웹 편집기에서 Java 3문제와 SQL 1문제를 한 타이머에 풀며, 타이머 동안은 힌트·문법 검색·이전 코드 열람을 피한다.

| 남은 시간 | 준비 | 공통 타이머 | 마무리 |
| --- | --- | --- | --- |
| 약 4시간 | 15분 API 손타이핑 | **180분** — 처음 10분 문제 읽기, 150분 풀이, 마지막 20분 검증·제출 | 휴식 10분, 회고·오답 재실행 25분, 짧은 복습 또는 환경 확인 10분 |
| 3시간 | 15분 API 손타이핑 | **150분** — 처음 10분 문제 읽기, 125분 풀이, 마지막 15분 검증·제출 | 15분 회고·오답 확인 |

### 실전 연습 문제

| 문제 | 개별 참고 시간 | 확인할 점 | 풀이 기록 |
| --- | ---: | --- | --- |
| [폰켓몬](https://school.programmers.co.kr/learn/courses/30/lessons/1845?language=java) · Java Lv.1 | 15분 | 가장 작은 입력에서도 요구한 결과가 나오는지 확인한다. | [review.md](폰켓몬/review.md) |
| [미로 탈출](https://school.programmers.co.kr/learn/courses/30/lessons/159993?language=java) · Java Lv.2 | 40분 | 직접 만든 작은 입력에서 종료 조건과 예상 결과를 검증한다. | [review.md](<미로 탈출/review.md>) |
| [스티커 모으기(2)](https://school.programmers.co.kr/learn/courses/30/lessons/12971?language=java) · Java Lv.3 | 45분 | 큰 입력에서도 실행할 수 있는 설계인지, 가장 작은 입력이 맞는지 확인한다. | [review.md](<스티커 모으기(2)/review.md>) |
| [저자 별 카테고리 별 매출액 집계하기](https://school.programmers.co.kr/learn/courses/30/lessons/144856?language=mysql) · MySQL Lv.4 | 25분 | 결과 한 행의 의미, 기간 조건, 컬럼명과 정렬 순서를 확인한다. | [review.md](<sql/저자 별 카테고리 별 매출액 집계하기/review.md>) |

개별 시간은 참고용이다. 처음 10분에 네 문제를 읽고 어떤 순서로 풀지 정한다. 한 문제에서 25분 동안 구현할 방법이 잡히지 않으면 다음 문항으로 넘어간다. 돌아올 문항과 막힌 지점을 한 줄로 적고, 마지막 검증 시간에는 예제·경계 입력과 제출 상태를 확인한다.

### 실전 전체 회고 — 타이머 종료 후

- 문제를 푼 순서와 처음 10분의 판단:
- 중단·전환·복귀 시점:
- 검증한 경계 입력과 문항별 제출 상태:
- 내일 다시 확인할 문법·실수 1~3개:

시간이 남으면 등굣길의 시작 칸 초기값과 막힌 칸 처리를 코드 없이 5분 회상한다.

## 본시험 180분

| 경과 시간 | 판단과 행동 |
| --- | --- |
| 0~10분 | 네 문제를 읽으면서 구현 가능한 풀이, 제한 시간에 맞는 복잡도, 결과 형식을 확인한다. 바로 구현할 수 있는 문제부터 시작한다. |
| 10~115분 | Java 두 문제와 SQL 한 문제를 우선 확보한다. SQL이 바로 풀리면 앞쪽에 배치한다. 한 문제에서 25분 동안 구현 가능한 설계가 없으면 전환한다. 50분 이상 연속으로 붙들고 있으면 남은 문항과 제출 상태를 다시 본다. |
| 115~160분 | 거의 끝난 문항부터 마무리한 뒤 변별력 문항으로 간다. 전체 제한에 맞는 최적화가 막히면 공개된 소범위에서 정확한 풀이를 만들고, 예제와 경계를 통과하는 버전을 시험의 제출 규칙에 따라 제출한다. |
| 160~180분 | 파일과 문항별 제출 상태를 확인한다. Java는 최솟값·끝 인덱스·도달 불가·`long`, SQL은 컬럼·별칭·JOIN 중복·날짜 양끝·정렬을 확인한다. 디버그 출력 정리와 최종 제출 뒤 남는 시간에 테스트 코드를 작성한다. |

주석은 답의 근거와 코드가 처리하는 범위를 드러내는 곳에 짧게 남긴다. 예를 들어 `// 큐에 넣는 순간 방문을 표시해 같은 위치가 중복으로 들어오지 않게 한다.`라고 쓴다. 소범위 풀이에는 그 풀이의 시간복잡도와 병목을 한 줄로 남긴다.

## 응시 화면

- 응시 메일에서 플랫폼, 입실·시작 시각, 사전 테스트 마감, 외부 자료와 레퍼런스 허용 범위를 확인한다. 프로그래머스라면 실제 응시할 Mac과 브라우저로 사전 테스트를 진행한다. 공식 최소 환경 문서는 macOS 12 이상과 Chrome·Edge·Whale 최신 버전을 안내한다. [사전 테스트](https://user-guide.grepp.co/en/articles/How-to-Take-a-Demo-Test-1585c064) · [최소 환경](https://user-guide.grepp.co/en/articles/Minimum-Requirements-b0a9cc7a)
- 시험 화면의 편집기에 직접 작성한다. 공식 가이드에서 레퍼런스, 컴파일 옵션, 사용자 테스트 케이스, 실행, 제출 위치를 확인할 수 있다. 실제 제공 기능과 외부 자료 범위는 우아한형제들 응시 안내를 따른다. 레퍼런스가 허용되고 표시되면 클래스 이름을 찾아 `⌘F`로 메서드의 인자와 반환형을 확인한다. [프로그래머스 시험 화면](https://user-guide.grepp.co/en/articles/ProgrammingCoding-Test-161a992a) · [시험 규정](https://user-guide.grepp.co/en/articles/Test-Regulations-74bb73c8)
- 사용자 테스트에 직접 만든 작은 입력을 넣어 한 단계씩 추적한다. 출력으로 확인할 때는 상태가 처음 어긋나는 줄에만 임시 출력을 두고 제출 전에 지운다. 코드 실행 뒤에는 제출 버튼과 문항별 제출 표시를 확인한다. [제출 확인](https://user-guide.grepp.co/en/articles/ProgrammingCoding-Test-161a992a)

## import 빠른 구분

```java
import java.util.*;  // 자료구조, 배열·컬렉션 정렬, 비교 함수
```

시간·스트림·입출력은 실제로 쓸 때 아래 줄을 추가한다.

```java
import java.time.*;                       // LocalDate, LocalTime, LocalDateTime, Duration
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.stream.Collectors;       // Collectors.toList() 등
import java.util.regex.*;                 // Pattern, Matcher
import java.io.*;                         // BufferedReader, InputStreamReader 등
```

| 범위 | 자주 쓰는 타입 |
| --- | --- |
| `import java.util.*;` | `Arrays`, `Collections`, `Comparator`, `List`, `ArrayList`, `LinkedList`, `Map`, `HashMap`, `LinkedHashMap`, `TreeMap`, `Set`, `HashSet`, `TreeSet`, `Queue`, `Deque`, `ArrayDeque`, `PriorityQueue`, `Scanner`, `StringTokenizer`, `Locale` |
| 자동 import 되는 `java.lang` | `String`, `StringBuilder`, `Integer`, `Long`, `Character`, `Math`, `System`, `Comparable` |
| 날짜·시간 | `java.time.LocalTime`, `java.time.LocalDate`, `java.time.Duration`, `java.time.format.DateTimeFormatter` |
| 스트림 타입·정규식 | `java.util.stream.Collectors`, `java.util.stream.Stream`, `java.util.stream.IntStream`, `java.util.regex.Pattern`, `java.util.regex.Matcher` |
| 표준 입력·큰 수 | `java.io.BufferedReader`, `java.io.InputStreamReader`, `java.io.IOException`, `java.math.BigInteger`, `java.math.BigDecimal` |

`java.util.*`는 `java.util` 패키지의 타입 이름을 가져온다. `java.util.stream`과 `java.util.regex`는 개별 패키지다. `list.stream().mapToInt(Integer::intValue).toArray()`처럼 스트림 타입명을 직접 쓰지 않는 호출은 `Stream`을 import할 필요가 없다. 시험에서 제공하는 클래스와 메서드 서명을 유지하고, 표준 입력을 받는 문제에서만 입출력 코드를 추가한다. [Java 패키지 목록](https://docs.oracle.com/en/java/javase/21/docs/api/allpackages-index.html) · [Java import 규칙](https://docs.oracle.com/javase/specs/jls/se21/html/jls-7.html#jls-7.5)

## 먼저 손으로 쓸 코드

```java
count.put(key, count.getOrDefault(key, 0) + 1);
Queue<int[]> queue = new ArrayDeque<>();
Deque<Integer> stack = new ArrayDeque<>();
Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0]));
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
long total = (long) price * quantity;
```

`queue.offer/poll/peek`, `stack.push/pop/peek`, `Arrays.fill`, `StringBuilder.append/toString`까지 같이 확인한다. `cannot find symbol`이면 첫 오류의 `symbol`부터 읽고, 배열·문자열·컬렉션은 각각 `.length`, `.length()`, `.size()`를 쓴다.

## 길이와 기본 문법

| 하고 싶은 일 | Java 문법 | 헷갈렸던 점 |
| --- | --- | --- |
| 배열의 원소 수 | `arr.length` | `length`는 필드다. `String[] park`에서 세로 길이는 `park.length` |
| 문자열의 길이 | `s.length()` | `park[0]`은 `String`이므로 가로 길이는 `park[0].length()` |
| 리스트·집합·큐의 원소 수 | `list.size()`, `set.size()`, `queue.size()` | `HashMap.size()`는 키-값 쌍의 개수 |
| 비어 있는지 확인 | `arr.length == 0`, `s.isEmpty()`, `list.isEmpty()` | 마지막 인덱스는 길이에서 1을 뺀 값 |
| 문자열에서 문자 하나 읽기 | `s.charAt(i)` | `park[row].charAt(col)`에서 `row`는 행, `col`은 열 |
| 세 숫자 중 최솟값 | `Math.min(a, Math.min(b, c))` | `Math.min`의 인자는 두 개다. 비교하는 호출은 값을 반환해야 한다 |
| 배열을 `-1`로 채우기 | `Arrays.fill(dist, -1)` | `new int[n]`의 초기값은 `0`, `new String[n]`의 초기값은 `null` |
| 큰 수를 곱하기 | `long product = (long) a * b` | 곱셈 전에 `long`으로 올린다. `Integer.MAX_VALUE`와 `Long.MAX_VALUE`는 `java.lang` 소속 |

웹 편집기에서 `PriorityQueue`, `ArrayDeque`, `Arrays`, `List`, `HashMap`, `Comparator`, `Locale` 등을 쓸 때는 `class Solution` 위에 `import java.util.*;`를 쓸 수 있다. `String`, `StringBuilder`, `Integer`, `Math`는 바로 쓸 수 있다. `LocalTime`, `Duration`은 `java.time` 소속이다.

공원 좌표처럼 인덱스를 검사할 때는 범위를 먼저 쓴다. `&&`는 앞 조건이 거짓이면 뒤를 실행하지 않는다.

```java
boolean valid = row >= 0 && row < park.length
        && col >= 0 && col < park[row].length()
        && park[row].charAt(col) != 'X';
```

## 큐·스택·우선순위 큐

| 용도 | 선언 | 삽입 | 꺼내기 | 꺼내지 않고 보기 |
| --- | --- | --- | --- | --- |
| FIFO 큐 | `Queue<Integer> q = new ArrayDeque<>();` | `q.offer(x)` | `q.poll()` | `q.peek()` |
| 스택 | `Deque<Integer> stack = new ArrayDeque<>();` | `stack.push(x)` | `stack.pop()` | `stack.peek()` |
| 덱의 앞쪽 | `Deque<Integer> dq = new ArrayDeque<>();` | `dq.offerFirst(x)` | `dq.pollFirst()` | `dq.peekFirst()` |
| 덱의 뒤쪽 | `Deque<Integer> dq = new ArrayDeque<>();` | `dq.offerLast(x)` | `dq.pollLast()` | `dq.peekLast()` |
| 최솟값 우선 | `PriorityQueue<Integer> pq = new PriorityQueue<>();` | `pq.offer(x)` | `pq.poll()` | `pq.peek()` |
| 최댓값 우선 | `PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());` | `pq.offer(x)` | `pq.poll()` | `pq.peek()` |

- `ArrayDeque`에서 `offer(x) = offerLast(x)`, `poll() = pollFirst()`, `peek() = peekFirst()`다. 스택의 `push(x) = addFirst(x)`, `pop() = removeFirst()`다. 뒤에서 꺼낼 때는 `Deque`로 선언하고 `pollLast()`를 쓴다.
- `add()`와 `offer()`는 둘 다 넣는다. 용량 제한 큐가 가득 차면 `add()`는 예외를 던지고 `offer()`는 `false`를 반환한다. `ArrayDeque`는 필요에 따라 커진다.
- 빈 큐에서 `peek()`·`poll()`은 `null`이다. `remove()`와 `pop()`은 비어 있으면 `NoSuchElementException`을 던진다. `int value = q.poll()`처럼 바로 `int`에 넣을 때도 빈 큐의 `null`을 확인한다.
- `remove(value)`는 일치하는 원소 하나를 제거하면 `true`, 없으면 `false`다. `ArrayDeque`와 `PriorityQueue`에서 값을 지정해 찾고 제거하는 비용은 `O(N)`이다.
- `PriorityQueue<int[]>`는 `new PriorityQueue<>(Comparator.comparingInt(row -> row[0]))`로 선언하면 첫 숫자가 가장 작은 배열부터 꺼낸다.
- `PriorityQueue`의 우선순위 순서는 `peek()` 또는 `poll()`로 확인한다.

### 큐·스택 구현체를 고르는 기준

| 필요한 연산 | 구현체 | 비용과 특징 |
| --- | --- | --- |
| 넣은 순서로 꺼내기, 최근에 넣은 것부터 꺼내기, 양끝에서 넣고 빼기 | `ArrayDeque` | 배열의 양끝 위치를 관리한다. 배열 확장 비용까지 포함해 삽입·삭제는 연산당 분할 상환 `O(1)`이다. |
| 인덱스 `i`의 원소를 자주 읽기 | `ArrayList` | `get(i)`는 `O(1)`이다. `remove(0)`은 뒤의 원소를 당기므로 `O(N)`이다. |
| 가장 작거나 큰 값부터 반복해서 꺼내기 | `PriorityQueue` | `peek()`는 `O(1)`, `offer()`와 `poll()`은 `O(log N)`이다. |
| 연결 리스트에서 양끝을 사용하기 | `LinkedList` | 양끝 삽입·삭제가 `O(1)`이다. 삽입마다 새 노드를 만들고 노드의 참조를 따라간다. |

BFS 큐나 스택에서는 `ArrayDeque`가 기본이다. `LinkedList`와 양끝 연산의 시간복잡도는 같지만, `ArrayDeque`는 원소마다 연결 노드를 만들 필요가 없어 보통 메모리 부담이 작고 빠르다. `Queue`와 `Deque`는 연산을 정의하는 인터페이스다. [ArrayDeque 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) · [PriorityQueue 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html)

## 문자열·배열·리스트

| 하고 싶은 일 | 예시 |
| --- | --- |
| 인덱스 `i`부터 끝까지 자르기 | `s.substring(i)` |
| 범위로 자르기 | `s.substring(start, end)`는 `end` 직전까지. `s.substring(0, 0)`은 `""` |
| 문자 한 개를 문자열로 받기 | `s.substring(i, i + 1)` 또는 `String.valueOf(s.charAt(i))` |
| 숫자 문자·숫자 문자열을 `int`로 바꾸기 | `s.charAt(i) - '0'` / `Integer.parseInt("0012")` → `12` |
| 숫자 문자인지 검사 | `c >= '0' && c <= '9'` 또는 `Character.isDigit(c)` |
| 문자나 접두사 찾기 | `s.indexOf('X') >= 0` / `s.startsWith(prefix)` |
| 영문 키를 소문자로 통일 | `s.toLowerCase(Locale.ROOT)` |
| 문자를 바꾸거나 이어 붙이기 | `char[] chars = s.toCharArray(); chars[i] = 'X'; String replaced = new String(chars);` / `StringBuilder.append(...)` 후 `toString()` |
| 내용이 같은지 비교 | 문자열 `a.equals(b)`, 1차원 배열 `Arrays.equals(a, b)`, 2차원 배열 `Arrays.deepEquals(a, b)` |
| `List<Integer>` → `int[]` | `list.stream().mapToInt(Integer::intValue).toArray()` |
| `List<String>` → `String[]` | `list.toArray(new String[0])` |
| `int[]` → `List<Integer>` | `Arrays.stream(arr).boxed().collect(java.util.stream.Collectors.toList())` |
| `String[]` → 수정 가능한 리스트 | `new ArrayList<>(Arrays.asList(arr))` |

- 빈 문자열에서 `charAt(0)`은 범위 오류가 난다. `end == s.length()`는 `substring(start, end)`에서 사용할 수 있다.
- `String`은 불변이다. `s.toLowerCase(...)`처럼 변환한 결과는 변수에 받아 쓴다. 배열끼리 `previous = current`로 대입하면 두 변수가 같은 배열을 가리킨다. 독립된 1차원 배열이 필요하면 `current.clone()`을 쓴다.
- `"" + 2 + 3`은 `"23"`, `"" + (2 + 3)`은 `"5"`다. `char` 하나를 `String`으로 바꾸려면 `String.valueOf(c)`를 쓴다.
- `Arrays.asList(intArray)`는 `int[]` 자체가 한 원소인 목록이다. `List<Integer>`를 원하면 위의 `boxed()` 변환을 사용한다.

### 자주 쓰는 List 메서드

| 할 일 | 문법 |
| --- | --- |
| 수정 가능한 목록 만들기 | `List<Integer> list = new ArrayList<>();` |
| 끝 또는 특정 위치에 넣기 | `list.add(x)`, `list.add(i, x)` |
| 읽기 또는 교체 | `list.get(i)`, `list.set(i, x)` |
| 인덱스 또는 값으로 지우기 | `list.remove(i)`, `list.remove(Integer.valueOf(x))` |
| 값 찾기 | `list.contains(x)`, `list.indexOf(x)` (없으면 `-1`) |
| 정렬하기 | `list.sort(Comparator.naturalOrder())`, `list.sort(Comparator.reverseOrder())` |

컴파일러는 호출할 때 넘긴 인자의 타입으로 `remove`를 고른다. `3`은 `int`라서 `remove(int index)`가 선택된다. `Integer.valueOf(3)`은 `Integer` 객체라서 바로 넘길 수 있는 `remove(Object value)`가 선택된다. `Integer`를 `int`로 푸는 변환은 그다음 단계에서 고려된다. `[10, 3, 20, 30]`에서 각각 호출하면 `remove(3)`은 네 번째 원소 `30`을 반환하며 지우고, `remove(Integer.valueOf(3))`은 값 `3`의 첫 등장 위치를 지우고 `true`를 반환한다. [Java 오버로드 규칙](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.2) · [List의 remove 메서드](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html#remove(java.lang.Object))

스트림 없이 `List<Integer>`를 `int[]`로 옮길 때는 순서대로 한 번 순회한다. `for`에서 `Integer`는 자동으로 `int`로 변환된다.

```java
int[] result = new int[list.size()];
int index = 0;
for (int value : list) {
    result[index] = value;
    index++;
}
```

[String 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html) · [Arrays 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html) · [List 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html)

## 정렬·비교·맵·집합

```java
Arrays.sort(numbers);                          // int[] 오름차순
Arrays.sort(boxed, Comparator.reverseOrder());  // Integer[] 내림차순
Arrays.sort(words);                            // String[] 기본 사전순
Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
Arrays.sort(pairs, (a, b) -> Integer.compare(a[0], b[0])); // int[][] 첫 값
Arrays.sort(pairs, Comparator.comparingInt((int[] pair) -> pair[0])
        .thenComparingInt(pair -> pair[1]));     // 첫 값 우선, 동률이면 둘째 값
```

- `int[]`에 비교 함수를 넘기는 오버로드는 없다. 내림차순이 필요하면 오름차순 정렬 후 뒤에서 읽거나 양끝을 교환한다. `Integer[]`와 `int[][]`에는 비교 함수를 넘길 수 있다. `int[][]`의 원소는 `int[]` 참조다.
- 직접 비교 메서드를 쓰면 오름차순은 `Integer.compare(a, b)`, 내림차순은 `Integer.compare(b, a)`다. `a - b`는 값 범위에 따라 넘칠 수 있다. 객체 자체의 기본 순서는 `Comparable.compareTo()`, 해당 정렬에서 적용할 기준은 `Comparator.compare()`로 표현한다.
- `a.compareTo(b)`의 결과는 앞이면 음수, 같으면 0, 뒤면 양수다. 문자열은 기본적으로 대소문자를 구분하며, 대소문자를 무시하려면 `a.compareToIgnoreCase(b)`를 쓴다. 같은 내용인지 확인할 때는 문자열 `a.equals(b)`, 배열 `Arrays.equals(a, b)`를 쓴다.
- 비어 있지 않은 목록의 최댓값은 `Collections.max(list)`, `int[]`의 최댓값은 `Arrays.stream(numbers).max().getAsInt()`로 구한다. 빈 배열이 가능하면 `getAsInt()` 대신 문제에 맞는 기본값을 `orElse(...)`로 지정한다.
- `List.contains(x)`는 `ArrayList`에서 `O(N)`이고, `HashSet.contains(x)`는 보통 `O(1)`이다. `if (seen.add(x))`는 처음 추가된 경우만 실행된다. `HashSet<int[]>`는 배열 내용 기준으로 같은지 비교할 때 별도 키 표현이 필요하다.
- `map.get(key)`는 키가 없으면 `null`이다. 빈도를 조회할 때는 `map.getOrDefault(key, 0)`, 1을 더할 때는 `map.merge(key, 1, Integer::sum)`을 쓴다. 키를 정렬해서 순회할 때는 `TreeMap`을 쓴다.
- 이미 있는 빈도를 1 줄이고 0이면 지우려면 `map.computeIfPresent(key, (k, count) -> count == 1 ? null : count - 1)`을 쓸 수 있다. `null`을 반환하면 해당 키가 제거된다.

[Comparator 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Comparator.html) · [Map 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html)

## LocalDate와 LocalTime

| 할 일 | 날짜 `LocalDate` | 시각 `LocalTime` |
| --- | --- | --- |
| 문자열 읽기 | `LocalDate.parse("2026-12-01")` | `LocalTime.parse("09:05")` |
| 숫자로 만들기 | `LocalDate.of(2026, 12, 1)` | `LocalTime.of(9, 5)` |
| 값 꺼내기 | `getYear()`, `getMonthValue()`, `getDayOfMonth()` | `getHour()`, `getMinute()`, `getSecond()` |
| 더하고 빼기 | `date.plusDays(1)`, `date.minusDays(1)`, `date.plusMonths(1)` | `time.plusMinutes(10)`, `time.minusMinutes(10)`, `time.plusHours(1)` |
| 비교 | `a.isBefore(b)`, `a.isAfter(b)`, `a.equals(b)`, `a.compareTo(b)` | 날짜와 같은 메서드 |
| 차이 계산 | `ChronoUnit.DAYS.between(startDate, endDate)` | `Duration.between(startTime, endTime).toMinutes()` (같은 날의 두 시각) |

- 변경 연산은 새 값을 반환한다. `time = time.plusMinutes(10)`처럼 결과를 받아야 한다.
- `LocalTime.parse("23:55").plusMinutes(10)`은 `00:05`다. 호텔 대실처럼 같은 날의 예약과 청소 종료를 비교할 때는 분으로 바꿔 `23 * 60 + 55 + 10 = 1445`를 유지하거나, 날짜와 시각을 함께 관리하는 `LocalDateTime`을 쓴다.
- 사용자 지정 형식은 `LocalDate.parse("20261201", DateTimeFormatter.ofPattern("uuuuMMdd"))`처럼 두 번째 인자로 전달한다. 출력은 `date.format(formatter)` 또는 `time.format(formatter)`다. `MM`은 월, `mm`은 분, `HH`는 24시간제 시다.
- `List<LocalTime[]>`의 첫 시각 기준 정렬은 `times.sort((a, b) -> a[0].compareTo(b[0]))`다. 두 시각이 같은 경계를 포함하는 비교는 `a.compareTo(b) <= 0`처럼 쓴다.
- 시작일이 종료일과 같거나 그보다 앞서고 양끝 날짜를 모두 세라는 조건이면, 차이에 1을 더한다. 같은 날의 차이는 0일이고, 양끝 포함이면 1일이다.

[LocalDate](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalDate.html) · [LocalTime](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/LocalTime.html) · [ChronoUnit](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/temporal/ChronoUnit.html) · [DateTimeFormatter](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/format/DateTimeFormatter.html)

## 나눗셈·시간 계산

```java
int rounded = (int) Math.ceil((double) 7 / 3);  // 3
long units = (7 + 3L - 1) / 3;                 // 3
int hour = Integer.parseInt(time.substring(0, 2));
int minute = Integer.parseInt(time.substring(3, 5));
int minutes = hour * 60 + minute;              // "09:05" → 545
```

- `Math.ceil(7 / 3)`은 정수 나눗셈이 먼저 돼서 `2.0`이다. 소수로 나누려면 **나누기 전에** `(double)`로 바꾼다. `int` 값 `a >= 0`, `b > 0`의 나눗셈 올림은 `(a + (long) b - 1) / b`로 계산한다. 덧셈 전에 `long`으로 바꾸며, `6 / 3`처럼 딱 나누어떨어지면 그대로 `2`다.
- 같은 날 두 시각의 차이는 `Duration.between(LocalTime.parse(start), LocalTime.parse(end)).toMinutes()`로 구한다. 반환형은 `long`이다.
- `Integer.MAX_VALUE`를 도달 불가 값으로 사용했다면 `+1` 하기 전에 그 값인지 확인한다. 재귀 메모이제이션에서는 **계산했는데 도달 불가**와 **아직 계산하지 않음**을 구분한다.

[Duration 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/Duration.html)

## 오류가 나면 먼저 확인할 줄

| 메시지 | 첫 확인 |
| --- | --- |
| `cannot find symbol` | 에러의 `symbol`과 `location`을 보고 철자·대소문자·import·필드와 메서드 구분을 확인한다 |
| `'void' type not allowed here` | 값을 받아 쓰는 자리에 `void` 호출이 들어갔는지 본다 |
| `NullPointerException` | `poll()`·`peek()`·`map.get()` 결과를 바로 쓰거나, 초기화하지 않은 참조에서 메서드를 호출했는지 본다 |
| `ArrayIndexOutOfBoundsException` | 마지막 인덱스는 `length - 1`이다. 행·열과 반복 조건을 확인한다 |
| `StackOverflowError` | 종료 조건에 도달하기까지 재귀가 얼마나 깊어지는지 본다. 같은 DP를 반복문으로 채울 수 있는지 확인한다 |

웹 편집기에서는 첫 상태 변화 직후 `System.out.println(...)`로 손으로 구한 값과 비교한다. 배열 출력은 `Arrays.toString(arr)`, 2차원 배열은 `Arrays.deepToString(matrix)`를 쓴다. 제출 전에 확인용 출력을 지우고, 가장 작은 입력과 조건에 딱 맞는 입력을 한 번씩 확인한다.

Java 레퍼런스에서는 `String`이나 `ArrayDeque` 클래스부터 열고 `Method Summary` 또는 `⌘F`로 메서드를 찾는다. 인자와 반환 타입, 빈 입력의 동작을 확인한다. [Javadoc 탐색 안내](https://docs.oracle.com/en/java/javase/21/docs/api/help-doc.html)

## 유형 복기

시험 전에 약 12분 동안 작은 예제 하나씩을 코드 없이 추적한다.

### 자료구조·구현 · 2분

- **문제에서 볼 것** — 서로 다른 종류나 등장 여부는 `HashSet`, 종류별 개수는 `HashMap`을 떠올린다. 명령마다 위치나 보드가 바뀌면 현재 상태와 갱신 조건을 적는다.
- **풀이 흐름** — 반복해서 필요한 연산을 한 줄로 쓰고 자료구조를 고른다. 시뮬레이션에서는 `현재 상태 → 명령 처리 → 조건 확인 → 상태 확정` 순으로 생각한다.
- **예시** — 폰켓몬 `[3, 1, 2, 3]`은 고유 종류가 3개이고 2마리를 고르므로 답은 `min(3, 2) = 2`다. 공원 산책에서 동쪽으로 두 칸 가라는 명령의 첫 칸이 벽이면, 끝 칸이 비어 있어도 기존 위치를 유지한다.

### BFS·DFS · 3분

- **문제에서 볼 것** — 한 번 이동할 때 비용이 모두 같고 최소 이동 횟수가 필요하면 BFS를 고려한다. 연결 여부나 연결된 정점 수는 BFS와 DFS로 모두 구할 수 있다.
- **풀이 흐름** — 큐나 재귀를 쓰기 전에 한 상태가 무엇이고 어디로 이동할 수 있는지 정한다. BFS는 시작점을 넣고 방문 표시한 뒤, 유효한 다음 상태를 큐에 넣을 때 방문 표시하며 거리를 1 늘린다. DFS는 현재 상태를 방문 표시하고 아직 방문하지 않은 이웃부터 끝까지 들어간다.
- **예시** — 미로 탈출은 레버를 반드시 지나므로 `시작 → 레버`와 `레버 → 출구`의 최단거리를 각각 구한다. 3칸과 4칸이면 답은 7이고, 어느 한 구간이라도 도달할 수 없으면 `-1`이다.

### DP · 4분

- **문제에서 볼 것** — 여러 선택 경로가 같은 작은 문제로 이어지고, 그 뒤 판단에 필요한 과거 정보를 상태 하나로 표현할 수 있는지 본다.
- **풀이 흐름** — `dp[i]`가 뜻하는 값을 한 문장으로 쓰고 초기값을 정한다. 현재 칸에서 가능한 선택을 나눠 어떤 이전 값이 필요한지 적은 뒤, 그 값이 먼저 계산되는 순서로 채운다.
- **예시** — 일렬 스티커에서 `dp[i]`는 `i`번째까지 본 구간의 최대 합이다. 현재 칸을 건너뛰면 `dp[i - 1]`, 고르면 `dp[i - 2] + sticker[i]`다. `[8, 9, 8]`이면 최대 합은 차례대로 `8 → 9 → 16`이다. 원형에서는 첫 칸과 끝 칸을 동시에 고를 수 없으므로 `0..N-2`와 `1..N-1`을 각각 계산한다. `N = 1`은 그 한 칸의 값이다.

### SQL JOIN·집계 · 3분

- **문제에서 볼 것** — 다른 테이블의 정보가 필요하면 `JOIN`, ‘저자별’처럼 대상별 합계나 건수가 필요하면 `GROUP BY`를 떠올린다. 판매 날짜처럼 개별 행에 적용하는 조건은 `WHERE`, 합계나 건수처럼 집계한 결과의 조건은 `HAVING`이다.
- **풀이 흐름** — 결과 한 행이 무엇인지 정하고 조인 키를 확인한다. 행을 필터링한 뒤 필요한 단위로 묶고, 집계값에 조건이 있으면 `HAVING`을 쓴다. 출력 컬럼·별칭·정렬을 지문과 대조한다.
- **예시** — 저자별 카테고리별 매출은 결과 한 행을 `저자 한 명 × 카테고리 하나`로 본다. 판매 기록을 책·저자와 연결하고 1월 판매만 남긴 뒤 `AUTHOR_ID, CATEGORY`로 묶어 `SUM(판매량 × 책 가격)`을 구한다. 같은 그룹의 1월 매출이 1,000원과 2,000원이면 3,000원이다.

시간이 부족하면 스티커의 ‘고르기·건너뛰기’ 두 선택과 SQL의 ‘결과 한 행’부터 복기한다. 실전에서 바로 떠올릴 수 있게 각 예제의 첫 상태와 다음 상태를 한 번 손으로 써 본다.

## [Codex 학습 요약] — 11월 30일 실전 연습 리뷰

11월 30일 계획분을 12월 1일에 리뷰했다. **Java 2문제와 SQL 1문제가 첫 제출 통과**했고 스티커는 독립 풀이 실패로 기록했다. 문제별 풀이 시간은 Java 70분, SQL 6분으로 총 **76분**이다. 150분·180분 중 실제 사용한 타이머, 문제 선택 순서, 전환 시점, 마지막 검증 시간은 미확인이다.

| 문제 | 실제 / 참고 시간 | 결과 · 등급 | 풀이 피드백 |
| --- | --- | --- | --- |
| [폰켓몬](폰켓몬/review.md) | 4분 / 15분 | 첫 제출 통과 · A | 고유 종류 수와 선택 한도의 최솟값이 정답이다. 빈도를 저장하는 맵을 집합으로 단순화할 수 있다. |
| [미로 탈출](<미로 탈출/review.md>) | 24분 / 40분 | 첫 제출 통과 · A | 시작→레버, 레버→출구의 최단거리를 정확히 계산했다. 문자열 격자를 바로 읽는 개선안을 기록했다. |
| [스티커 모으기(2)](<스티커 모으기(2)/review.md>) | 42분 / 45분 | 독립 풀이 실패·회고상 미제출 · C | 두 칸 고정 이동이 유효한 조합을 놓쳤다. 양끝을 각각 뺀 두 구간의 선택·건너뛰기 DP를 학습하고 정답 코드를 저장했다. |
| [저자 별 카테고리 별 매출액 집계하기](<sql/저자 별 카테고리 별 매출액 집계하기/review.md>) | 6분 / 25분 | 첫 제출 통과 · A | 기간·저자별 카테고리·행별 매출 계산을 정확히 맞췄다. 직접 조인으로 정리하는 예시를 기록했다. |

### 다음 실전에 적용할 점

- 인접 칸을 피한다는 조건을 항상 두 칸씩 고른다는 규칙으로 바꾸면 일부 조합을 놓친다. 선택 규칙이 과도하게 좁은지 확인하려면 코드가 못 고르는 유효한 두 위치에 큰 값을 둬 본다.
- `Index -1 out of bounds`가 나면 스택 트레이스에 나온 첫 사용자 메서드의 배열 접근을 찾는다. `[]` 안에 들어가는 식을 통째로 확인한다. 원형 배열에서 왼쪽 이웃은 `i == 0 ? n - 1 : i - 1`로 표현할 수 있다.
- SQL의 단일 값 서브쿼리는 바깥의 각 행에서 재사용할 수 있다. 집계 문제에서는 최종 한 행의 키와 합산 대상 행을 각각 먼저 정한다.

### 복습 상태와 일정

- 당일 선택 복습 `등굣길` 초기값·웅덩이 처리 회상 5분은 **완료 여부 미확인**이다.
- 12월 3일 후보는 **스티커 모으기(2) 독립 재도전 25분**이다. 다른 동일 문제 재도전 후보와 날짜가 겹치면 하루 한 문제만 편성한다. 성공 7일 뒤에 새 변형을 검토한다.
- 폰켓몬과 미로 탈출은 D+1을 생략한다. 12월 3일 D+3에 각 2분 회상하고, 선순위 복습과 겹치면 다음 학습일로 넘긴다. 미로 탈출의 변형은 12월 7일 이후 후보다.
- SQL은 A등급으로 동일 문제 재작성은 생략한다. 다음 JOIN·집계 혼합 문제에서 전이를 확인한다.
