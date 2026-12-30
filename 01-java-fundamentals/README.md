# 01. Java Fundamentals

Java 언어의 기본 문법과 객체지향 프로그래밍을 정리합니다.

## 학습 범위
- 변수, 자료형, 연산자, 조건문, 반복문
- 메서드와 배열
- 클래스, 객체, 생성자, 캡슐화
- 상속, 다형성, 추상 클래스, 인터페이스
- 예외 처리와 제네릭
- Java Collections Framework 기초

## 실습: equals()와 hashCode() 계약

[EqualityContractDemo.java](./EqualityContractDemo.java)는 값 객체를 `HashSet`과 `HashMap`의 키로 사용할 때 `equals()`와 `hashCode()`가 왜 함께 구현되어야 하는지 보여줍니다.

### 실행

저장소 루트에서 JDK 17 이상으로 실행합니다.

```bash
javac --release 17 01-java-fundamentals/EqualityContractDemo.java
java -ea -cp 01-java-fundamentals EqualityContractDemo
```

정상 실행 시 `All equals/hashCode assertions passed.`가 출력됩니다. `-ea` 옵션은 Java의 `assert` 검증을 활성화합니다.

### 핵심 개념

- **동등성:** 서로 다른 객체라도 식별에 사용하는 필드 값이 같으면 `equals()`가 `true`를 반환할 수 있습니다.
- **해시 계약:** `a.equals(b)`가 참이면 반드시 `a.hashCode() == b.hashCode()`여야 합니다. 반대 방향은 보장되지 않으므로 해시 충돌은 가능합니다.
- **해시 컬렉션:** `HashSet`과 `HashMap`은 해시값으로 후보 버킷을 찾은 뒤 동등성을 확인합니다. 한 메서드만 재정의하면 중복 판정이나 조회가 기대와 달라질 수 있습니다.
- **불변 키:** 해시 컬렉션에 저장한 뒤 키의 동등성 관련 필드를 변경하면 조회·삭제가 실패할 수 있습니다. 예제의 `EnrollmentKey`는 필드를 `final`로 선언해 이를 방지합니다.
- **계약의 추가 조건:** `equals()`는 반사성, 대칭성, 추이성, 일관성을 지켜야 하며 null이 아닌 객체에 대해 `x.equals(null)`은 거짓이어야 합니다.

예제는 두 식별 필드를 기준으로 값 동등성을 정의하고, 서로 다른 인스턴스의 조회와 중복 제거를 assertion으로 검증합니다.

## 실습: try-with-resources와 예외 억제

[TryWithResourcesDemo.java](./exceptions/TryWithResourcesDemo.java)는 `AutoCloseable` 자원이 정상적으로 닫히는 순서와, 본문 예외 및 자원 해제 예외가 동시에 발생했을 때 Java가 이를 보존하는 방식을 보여줍니다.

### 실행

저장소 루트에서 JDK 17 이상으로 실행합니다.

```bash
javac --release 17 -d out 01-java-fundamentals/exceptions/TryWithResourcesDemo.java
java -cp out TryWithResourcesDemo
```

정상 실행 시 `All try-with-resources checks passed.`가 출력됩니다.

### 핵심 개념

- **자동 해제:** `try (...)`에 선언한 `AutoCloseable` 자원은 블록을 벗어날 때 자동으로 `close()`가 호출됩니다.
- **역순 종료:** 여러 자원을 선언하면 선언의 역순으로 닫힙니다. 두 번째 자원이 먼저 닫히고 첫 번째 자원이 나중에 닫힙니다.
- **주 예외와 억제 예외:** 본문에서 예외가 발생한 뒤 `close()`에서도 예외가 발생하면 본문 예외가 주 예외로 유지되고, 해제 중 발생한 예외는 `getSuppressed()`로 조회할 수 있습니다.
- **본문 예외가 없는 경우:** `close()`에서 발생한 예외가 그대로 주 예외가 됩니다.
- **실무 적용:** 파일, 소켓, DB 연결처럼 명시적 해제가 필요한 자원에 사용하면 누수 위험을 줄이고 예외 정보를 잃지 않을 수 있습니다.

예제는 자원 종료 순서, 본문 예외와 해제 예외의 동시 발생, 해제 예외만 발생하는 경우를 별도로 검증합니다.

## 코드 작성 기준

각 예제는 학습 목표와 실행 방법을 명확히 하고, 핵심 개념을 주석과 설명으로 남깁니다.

## 기존 코드

기존 최상위 Java 연습 파일 중 문법·객체지향 관련 코드는 검토 후 이 영역으로 편입할 예정입니다.
