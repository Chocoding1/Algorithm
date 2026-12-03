# 그룹별 조건에 맞는 식당 목록 출력하기

## 문제 정보 - Codex 작성

- 링크: https://school.programmers.co.kr/learn/courses/30/lessons/131124?language=mysql
- 플랫폼 / 난이도: 프로그래머스 SQL Lv.4
- SQL 방언: MySQL
- 풀이 날짜: 2026-12-03
- 학습 단계: 프로그래머스 MySQL 실전 연습
- 오늘 연습 범주: 조회 대상·결과 행 단위·날짜 표현
- 목표 시간: 30분
- 풀이 구분: 신규
- SQL 코드 경로: `daily/2026-12-03/sql/그룹별 조건에 맞는 식당 목록 출력하기/solution.sql`

## 풀이 전 핵심 기록 - 사용자 작성

> 각 질문 아래에 한 문장으로 답합니다.

최종 결과 한 행은 회원 한 명을 나타내, 아니면 리뷰 한 건을 나타내?
-

예시에서 한 회원의 리뷰가 두 건이라면 어떤 조건에서 두 건 모두 출력해야 해?
-

같은 날 작성된 리뷰는 어떤 순서로 출력해야 해?
-

## 풀이 후 결과 - 사용자 작성

- 실제 풀이 시간: 10분 30초 (예: `15분`)
- 풀이 외 제외 시간: 0분 (예: `0분` / `5분, 식사`)
- 결과: 성공 (예: `성공` / `실패` / `부분 성공`)
- 제출 결과: 첫 통과 전 오답 1회 (예: `첫 제출 통과` / `첫 통과 전 오답 2회` / `미제출`)
- 문법·결과 오류: JOIN 위치 잘못 처리 (예: `없음` / `정렬 방향을 반대로 작성`)
- 막힌 지점·배운 점: JOIN은 FROM 뒤, WHERE 전 (예: `없음` / `JOIN 후 중복 행이 생기는 이유를 놓침`)

## Codex 분석

- 힌트 수준(Codex 판정): 작은 힌트. 회원별 리뷰 수를 집계해 한 명을 고르고 바깥에서 리뷰를 가져오는 구조는 사용자가 작성했다. `JOIN` 위치 수정과 날짜 출력 표현을 안내했다.
- 복습 등급: B
- 등급 판정 근거: 목표 30분 안에 10분 30초로 최종 통과했다. 첫 제출에서는 `WHERE` 뒤에 `JOIN`이 와서 MySQL 1064 오류가 났다.
- 목표 시간 달성: 예 (10분 30초 / 30분)
- 첫 시도 성공: 아니오 (첫 통과 전 오답 1회)
- 핵심 문법: `FROM → JOIN ... ON → WHERE`, 스칼라 서브쿼리, `GROUP BY`·`COUNT(*)`·`LIMIT 1`, `DATE_FORMAT()`과 다중 정렬.
- 결과 한 행의 단위: 선택된 회원이 작성한 리뷰 한 건이다. 회원 이름은 해당 회원의 리뷰마다 붙는다.
- 쿼리 데이터 흐름: 안쪽 쿼리에서 `MEMBER_ID`별로 리뷰를 묶어 건수를 세고, 가장 많은 회원 ID 한 개를 가져온다. 예를 들어 A의 리뷰가 3개, B의 리뷰가 2개면 A의 ID를 반환한다. 바깥은 회원과 리뷰를 `MEMBER_ID`로 연결한 뒤 A의 리뷰만 남긴다. 따라서 결과는 A 한 행이 아니라 리뷰 세 행이며, 작성일이 같으면 리뷰 텍스트 순으로 정렬한다.
- 문법 오류 읽기: `near 'JOIN ...'`은 파서가 `WHERE` 뒤에 놓인 `JOIN`에서 다음 구문을 읽지 못했다는 뜻이다. `JOIN ... ON`을 `FROM` 부분에서 끝낸 후 `WHERE`에 선택 조건을 쓴다.
- 중복·NULL·동률 확인: 같은 회원의 리뷰가 여러 개 나오는 건 요구사항에 맞는 1:N 결과다. 개선안의 `WHERE RR.MEMBER_ID IS NOT NULL`은 집계 전에 회원 ID가 비어 있는 리뷰를 제외한다. 회원 정보가 없는 ID도 값이 있으면 집계에 포함되므로, 그 ID의 리뷰가 가장 많으면 바깥 결과가 0행이 될 수 있다. `LIMIT 1`은 최다 건수가 동률이어도 회원 한 명을 반환한다. 동률 전원을 요구하는 문제에서는 그 조건에 맞춰 후보를 골라야 한다.
- 정답 검증: 사용자 회고 기준 프로그래머스 최종 통과. 로컬 SQLite에 날짜 포맷 함수를 등록해 최다 회원의 여러 리뷰, 같은 날의 텍스트 정렬, `NULL`·미등록 회원 ID의 집계 반례를 확인했다. 날짜 형식 자체는 MySQL 공식 문서를 기준으로 정리했다.
- 코드 개선 포인트: 안쪽 쿼리에서 `IS NOT NULL`로 집계 대상을 거른다. 출력 표현에 `AS REVIEW_DATE`를 붙여 컬럼명을 명시하고, 포맷 문자열에는 작은따옴표를 사용한다. 날짜 정렬에는 원본 `R.REVIEW_DATE`를 사용한다.
- 날짜 형식: MySQL에서 `DATE`의 기본 출력은 `YYYY-MM-DD`다. 그 값이 채점 결과에도 같은 형태로 반환되면 `DATE_FORMAT()`을 생략할 수 있다. 문자열로 형식을 고정해야 하면 `DATE_FORMAT(R.REVIEW_DATE, '%Y-%m-%d')`를 쓴다. `DATETIME`에서 날짜 값만 필요하면 `DATE(R.REVIEW_DATE)`로 추출할 수 있다.
- 포맷의 대소문자: `2022-04-05`에서 `%Y`는 `2022`, `%y`는 `22`, `%m`은 `04`, `%M`은 월 이름(영어 로케일이면 `April`), `%d`는 `05`, `%D`는 `5th`다. [MySQL DATE·DATETIME 문서](https://dev.mysql.com/doc/refman/8.0/en/datetime.html) · [MySQL DATE_FORMAT 문서](https://dev.mysql.com/doc/refman/8.0/en/date-and-time-functions.html#function_date-format)
- 오류 분류: SQL 절 배치 순서.
- 다음에 적용할 규칙: 작성 전에 안쪽 결과와 바깥 결과에서 한 행이 무엇인지 각각 정한다. `FROM ... JOIN ... ON`을 다 쓰고 `WHERE`로 넘어간다.

### 개선 쿼리

```sql
SELECT M.MEMBER_NAME,
       R.REVIEW_TEXT,
       DATE_FORMAT(R.REVIEW_DATE, '%Y-%m-%d') AS REVIEW_DATE
FROM MEMBER_PROFILE AS M
JOIN REST_REVIEW AS R
    ON M.MEMBER_ID = R.MEMBER_ID
WHERE M.MEMBER_ID = (
    SELECT RR.MEMBER_ID
    FROM REST_REVIEW AS RR
    WHERE RR.MEMBER_ID IS NOT NULL
    GROUP BY RR.MEMBER_ID
    ORDER BY COUNT(*) DESC
    LIMIT 1
)
ORDER BY R.REVIEW_DATE ASC, R.REVIEW_TEXT ASC;
```

## SQL 복습

- 2~3일 뒤 짧은 재작성: 2026-12-06 후보, 3분. 회원별 집계와 리뷰별 출력을 나눠 쓴 뒤 `JOIN`의 위치와 `%Y-%m-%d`를 확인한다.
- 동일 문제 재도전: 생략.
- 주간 혼합 문제 반영: 후보 조회에 사용한 그룹과 최종 출력 행의 단위를 한 문장씩 설명한다.
