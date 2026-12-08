# 서울에 위치한 식당 목록 출력하기

## 문제 정보 - Codex 작성

- 링크: https://school.programmers.co.kr/learn/courses/30/lessons/131118?language=mysql
- 플랫폼 / 난이도: 프로그래머스 SQL Lv.4
- SQL 방언: MySQL
- 풀이 날짜: 2026-12-08
- 학습 단계: 프로그래머스 MySQL 실전 연습
- 오늘 연습 범주: 조회 조건·집계 결과·다중 정렬
- 목표 시간: 30분
- 풀이 구분: 신규
- SQL 코드 경로: `daily/2026-12-08/sql/서울에 위치한 식당 목록 출력하기/solution.sql`

## 풀이 전 핵심 기록 - 사용자 작성

> 각 질문 아래에 한 문장으로 답한다.

최종 결과 한 행은 식당 한 곳이야, 리뷰 한 건이야?
-

서울인지 판단할 주소는 어느 테이블의 어떤 값에서 읽어?
-

표시할 평균점수가 같은 두 식당은 어떤 기준으로 순서를 정해?
-

## 풀이 후 결과 - 사용자 작성

- 실제 풀이 시간: 8분 (예: `15분`)
- 풀이 외 제외 시간: 0분 (예: `0분` / `5분, 식사`)
- 결과: 성공 (예: `성공` / `실패` / `부분 성공`)
- 제출 결과: 첫 통과 전 오답 1회 (예: `첫 제출 통과` / `첫 통과 전 오답 2회` / `미제출`)
- 문법·결과 오류: 서울만 적으면 될 걸 서울특별시까지 적음 (예: `없음` / `정렬 방향을 반대로 작성`)
- 막힌 지점·배운 점: LIKE 문법 추가 공부함 (예: `없음` / `JOIN 후 중복 행이 생기는 이유를 놓침`)

## Codex 분석

- **B등급**. 목표 30분 중 8분에 최종 통과했다. 첫 제출에서 주소 조건이 좁아 오답 1회가 있었다.
- 힌트 수준은 작은 힌트다. 식당별 집계와 정렬은 처음부터 독립적으로 작성했다. 첫 제출 뒤 `LIKE '서울%'` 한 줄을 확인했다.
- 결과 한 행은 **리뷰가 연결된 서울 소재 식당 한 곳**이다. 같은 이름의 식당도 `REST_ID`가 다르면 별개로 집계된다.
- `JOIN`에서 식당 한 곳에 리뷰가 여러 건 붙는다. `WHERE`로 서울 주소에 해당하는 행을 남기고, `GROUP BY RI.REST_ID`로 식당마다 리뷰를 묶는다. 그 안에서 평균을 구한 뒤 소수점 셋째 자리에서 반올림하고, `SCORE`와 `FAVORITES`를 차례대로 내림차순 정렬한다.
- `AVG(REVIEW_SCORE)`는 점수가 `NULL`인 리뷰를 평균에서 제외한다. 연결된 리뷰가 전부 `NULL`이면 평균도 `NULL`이다. 리뷰가 한 건도 연결되지 않는 식당은 `INNER JOIN`에서 제외된다.
- 첫 오답은 주소 필터 범위 오류다. `'서울특별시%'`는 예제의 주소를 포함한다. `서울 강남구 …`처럼 줄여 쓴 주소까지 포함하려면 `'서울%'`를 사용한다. 문자열 패턴은 작은따옴표로 쓰면 MySQL의 `ANSI_QUOTES` 설정에 관계없이 문자열로 해석된다. [프로그래머스 문제 설명](https://school.programmers.co.kr/learn/courses/30/lessons/131118?language=mysql), [MySQL 문자열 리터럴](https://dev.mysql.com/doc/refman/8.4/en/string-literals.html)
- 사용자 회고에 프로그래머스 최종 통과가 기록되어 있다. 로컬 SQLite에서도 공식 예제, 주소 표기, 타 지역 주소에 포함된 서울, 반올림과 동점 정렬, 리뷰 미연결과 점수 `NULL`을 확인했다.

### 추천 쿼리 — 서울 조건을 적용한 뒤 평균 집계

기존 쿼리의 구조가 이 문제에 잘 맞는다. `WHERE`가 서울 식당의 리뷰 행만 `GROUP BY`에 넘긴다. 아래는 통과 쿼리에서 문자열에 작은따옴표를 쓰고 출력 컬럼을 줄바꿈한 버전이다.

```sql
SELECT RI.REST_ID,
       RI.REST_NAME,
       RI.FOOD_TYPE,
       RI.FAVORITES,
       RI.ADDRESS,
       ROUND(AVG(RR.REVIEW_SCORE), 2) AS SCORE
FROM REST_INFO AS RI
JOIN REST_REVIEW AS RR
    ON RI.REST_ID = RR.REST_ID
WHERE RI.ADDRESS LIKE '서울%'
GROUP BY RI.REST_ID
ORDER BY SCORE DESC, RI.FAVORITES DESC;
```

### 비교용 쿼리 — 전체 리뷰를 먼저 집계

서브쿼리는 리뷰를 식당 한 곳당 한 행으로 줄여서 조인한다. 다만 이 서브쿼리가 만드는 집계에는 서울 외 식당도 포함된다.

```sql
SELECT RI.REST_ID,
       RI.REST_NAME,
       RI.FOOD_TYPE,
       RI.FAVORITES,
       RI.ADDRESS,
       R.SCORE
FROM REST_INFO AS RI
JOIN (
    SELECT REST_ID, ROUND(AVG(REVIEW_SCORE), 2) AS SCORE
    FROM REST_REVIEW
    GROUP BY REST_ID
) AS R
    ON RI.REST_ID = R.REST_ID
WHERE RI.ADDRESS LIKE '서울%'
ORDER BY R.SCORE DESC, RI.FAVORITES DESC;
```

리뷰 100만 건 중 서울 식당 리뷰가 1만 건이라면, 원래 쿼리에서 집계에 들어가는 행은 1만 건이다. MySQL이 서울 식당부터 찾고 `REST_REVIEW(REST_ID)` 인덱스로 연결하면 서울 식당의 리뷰만 조회하는 실행 계획도 가능하다. 전체 리뷰를 먼저 집계하면 집계 결과의 조인 행은 줄어들지만, 서울 필터를 적용하기 전에 전국 리뷰를 읽고 묶는 비용이 생긴다.

비용은 조회할 리뷰 수, 식당당 리뷰 건수, 인덱스와 실행 계획에 따라 달라진다. MySQL에서는 `GROUP BY`가 들어간 서브쿼리를 바깥 쿼리에 병합할 수 없다. 실제 계획에서 어떤 행을 읽고 집계하는지는 실행 계획으로 확인한다. [MySQL 파생 테이블 최적화](https://dev.mysql.com/doc/refman/8.4/en/derived-table-optimization.html)


#### 합성 데이터의 실행 비교

SQLite 3.53.3에서 식당 2,500곳에 리뷰 100건씩을 넣고, 주소와 리뷰의 식당 ID에 인덱스를 둔 뒤 두 쿼리를 번갈아 9번 실행했다. 두 쿼리의 결과는 일치했다.

| 서울 식당 비율 | 주소 필터 후 집계 | 전체 리뷰 선집계 |
| --- | ---: | ---: |
| 1% | 0.13ms | 5.51ms |
| 100% | 7.41ms | 6.78ms |

측정값은 실행 시간 중앙값이다. 서울이 1%일 때 주소 필터 후 집계는 살아남은 식당 ID로 리뷰를 조회했고, 선집계는 리뷰 인덱스 전체를 스캔했다. 서울이 100%일 때 두 쿼리 모두 리뷰 전체를 처리했다. 프로그래머스의 데이터 분포와 MySQL 실행 계획은 확인할 수 없어 이 수치의 적용 범위는 위 SQLite 데이터에 한정된다.

### 다음에 적용할 규칙

지역을 찾을 때는 예제에 나온 표기 외에 약칭도 가능한지 확인한다. `%서울%`는 타 지역 주소의 도로명에 포함된 서울까지 찾으므로, 주소 앞부분을 확인할 때는 `서울%`를 쓴다.

## SQL 복습

- 12월 10일에 3분 재작성. `서울특별시 강서구 …`, `서울 강남구 …`, `경기도 광명시 서울공원로 …`를 두고 어떤 행이 남아야 하는지 확인한 뒤, 식당별 평균과 동점 정렬을 작성한다.
- 주간 혼합 문제에서는 조회 조건의 범위와 조인 전후 행의 단위를 확인한다.
