# Java 작업형 평가 제출 문서

## 과제명
학생 성적 관리 프로그램

## 과제 설명
`Student` 클래스를 만들고, `main` 메서드에서 학생 3명의 성적 정보를 관리하는 Java 콘솔 프로그램을 구현했습니다.

## 구현 파일
- `src/main/java/Student.java`
- `src/main/java/Main.java`

## 요구사항 반영 내용

### 1. Student 클래스 구현
- 필드
  - `name` : 학생 이름
  - `scores` : 학생 점수 배열
- 메서드
  - `getAverage()` : 평균 점수를 계산하여 소수점 1자리까지 반환
  - `getGrade()` : 평균 점수 기준으로 학점을 반환

학점 기준은 아래와 같습니다.

- 90점 이상: `A`
- 80점 이상: `B`
- 70점 이상: `C`
- 60점 이상: `D`
- 그 외: `F`

### 2. main 메서드 구현
- `Student` 객체 3개를 생성했습니다.
- 각 학생에게 이름과 3과목 점수를 설정했습니다.
- `ArrayList<Student>`에 저장했습니다.
- Stream API를 사용하여 평균이 80점 이상인 학생만 필터링했습니다.
- 필터링된 학생의 이름, 평균, 등급을 출력하도록 구현했습니다.

## 실행 방법

아래 명령으로 컴파일 및 실행할 수 있습니다.

```powershell
javac -encoding UTF-8 src\main\java\Student.java src\main\java\Main.java
java -Dfile.encoding=UTF-8 -cp src\main\java Main
```

## 실행 예시

```text
이름 : 상민 평균 : 86.0 학점 : B
이름 : 수호 평균 : 81.7 학점 : B
```

## 평가 기준별 확인

### 문항 1
`Student` 클래스를 생성하고 `getAverage()`, `getGrade()` 메서드를 구현했습니다.

### 문항 2
`ArrayList<Student>`에 학생 객체를 저장했고, Stream API로 평균 80점 이상 학생만 필터링하여 출력했습니다.

### 문항 3
`main` 메서드에서 학생 객체 3개를 생성하고 전체 프로그램이 정상 실행되도록 완성했습니다.

## 참고 사항
- 평균은 소수점 1자리로 반올림하여 출력됩니다.
- 출력 대상은 평균이 80점 이상인 학생만 포함됩니다.
