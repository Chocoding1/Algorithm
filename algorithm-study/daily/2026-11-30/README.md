# 12월 1일 우아한형제들 신입 코딩테스트 최종 점검

12월 1일은 Java 3문제와 SQL 1문제를 180분에 푼다. 설명회에서 안내한 100점 만점의 부분 점수, IDE 금지, 제출 코드 검토를 기준으로 준비한다. 실전 목표는 안정적으로 풀 수 있는 Java 2문제와 SQL 1문제의 제출을 확보하고, 남은 문항에서 검증 가능한 점수를 얻는 것이다.

## 오늘 4문제 실전 연습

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

## 내일 180분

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

## 먼저 볼 문법

| 하고 싶은 일 | Java 문법 | 헷갈렸던 점 |
| --- | --- | --- |
| 배열의 원소 수 | `arr.length` | `length`는 필드다. `String[] park`에서 세로 길이는 `park.length` |
| 문자열의 길이 | `s.length()` | `park[0]`은 `String`이므로 가로 길이는 `park[0].length()` |
| 리스트·집합·큐의 원소 수 | `list.size()`, `set.size()`, `queue.size()` | `HashMap.size()`는 키-값 쌍의 개수 |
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
| 양끝을 쓰는 큐 | `Deque<Integer> dq = new ArrayDeque<>();` | `offerFirst(x)` / `offerLast(x)` | `pollFirst()` / `pollLast()` | `peekFirst()` / `peekLast()` |
| 최솟값 우선 | `PriorityQueue<Integer> pq = new PriorityQueue<>();` | `pq.offer(x)` | `pq.poll()` | `pq.peek()` |
| 최댓값 우선 | `PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());` | `pq.offer(x)` | `pq.poll()` | `pq.peek()` |

- `ArrayDeque`에서 `offer(x)`는 뒤에 넣고, `poll()`·`peek()`는 앞을 본다. `push(x)`·`pop()`은 둘 다 앞을 쓰므로 함께 쓰면 LIFO가 된다. 뒤에서 꺼낼 때는 `Deque`로 선언하고 `pollLast()`를 쓴다.
- 빈 큐에서 `peek()`·`poll()`은 `null`이다. `remove()`와 `pop()`은 비어 있으면 `NoSuchElementException`을 던진다. `int value = q.poll()`처럼 바로 `int`에 넣을 때도 빈 큐의 `null`을 확인한다.
- `remove(value)`는 일치하는 원소 하나를 제거하면 `true`, 없으면 `false`다. `ArrayDeque`와 `PriorityQueue`에서 값을 지정해 찾고 제거하는 비용은 `O(N)`이다.
- `PriorityQueue<int[]>`는 `new PriorityQueue<>(Comparator.comparingInt(row -> row[0]))`로 선언하면 첫 숫자가 가장 작은 배열부터 꺼낸다.

[ArrayDeque 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/ArrayDeque.html) · [PriorityQueue 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/PriorityQueue.html)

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
- `Arrays.asList(intArray)`는 `int[]` 자체가 한 원소인 목록이다. `List<Integer>`를 원하면 위의 `boxed()` 변환을 사용한다. `List<Integer>`에서 숫자 `3`을 값으로 제거하려면 `list.remove(Integer.valueOf(3))`을 쓴다. `list.remove(3)`은 인덱스 3을 제거한다.

[String 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/String.html) · [Arrays 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Arrays.html) · [List 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/List.html)

## 정렬·맵·집합

```java
Arrays.sort(numbers);                         // int[] 오름차순
list.sort(Comparator.reverseOrder());          // List<Integer> 내림차순
Arrays.sort(pairs, Comparator.comparingInt((int[] pair) -> pair[0])
        .thenComparingInt(pair -> pair[1]));    // int[][], 첫 값 우선, 동률이면 둘째 값
Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
```

- 직접 비교 메서드를 쓰면 오름차순은 `Integer.compare(a, b)`, 내림차순은 `Integer.compare(b, a)`다. `a - b`는 값 범위에 따라 넘칠 수 있다. 객체 자체의 기본 순서는 `Comparable.compareTo()`, 해당 정렬에서 적용할 기준은 `Comparator.compare()`로 표현한다.
- 비어 있지 않은 목록의 최댓값은 `Collections.max(list)`, `int[]`의 최댓값은 `Arrays.stream(numbers).max().getAsInt()`로 구한다. 빈 배열이 가능하면 `getAsInt()` 대신 문제에 맞는 기본값을 `orElse(...)`로 지정한다.
- `List.contains(x)`는 `ArrayList`에서 `O(N)`이고, `HashSet.contains(x)`는 보통 `O(1)`이다. `if (seen.add(x))`는 처음 추가된 경우만 실행된다. `HashSet<int[]>`는 배열 내용 기준으로 같은지 비교할 때 별도 키 표현이 필요하다.
- `map.get(key)`는 키가 없으면 `null`이다. 빈도를 조회할 때는 `map.getOrDefault(key, 0)`, 1을 더할 때는 `map.merge(key, 1, Integer::sum)`을 쓴다. 키를 정렬해서 순회할 때는 `TreeMap`을 쓴다.
- 이미 있는 빈도를 1 줄이고 0이면 지우려면 `map.computeIfPresent(key, (k, count) -> count == 1 ? null : count - 1)`을 쓸 수 있다. `null`을 반환하면 해당 키가 제거된다.

[Comparator 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Comparator.html) · [Map 공식 문서](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/Map.html)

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
