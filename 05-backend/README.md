# 05. Backend Development

Java 기반 백엔드 개발 학습과 실습을 정리합니다.

## 학습 로드맵
1. HTTP와 웹 기본 구조
2. Java 네트워크 및 서버 기초
3. Spring Boot와 REST API
4. Spring MVC와 계층형 아키텍처
5. JPA와 데이터베이스 설계
6. 인증·인가, 예외 처리, 검증
7. 테스트, Docker, 배포
8. LLM API 연동 및 AI 기능을 제공하는 백엔드

## 실습: JDK 내장 HTTP 서버

[http-server](./http-server)는 외부 라이브러리 없이 Java 17의 `jdk.httpserver` 모듈로 동작하는 작은 서버입니다. Spring Boot에 들어가기 전에 HTTP 요청과 응답의 기본 흐름을 직접 확인하는 용도입니다.

### 제공하는 동작

| 요청 | 결과 | 학습 포인트 |
|---|---|---|
| `GET /health` | `200 OK`, JSON `{"status":"UP"}` | 정상 응답, 상태 코드, Content-Type |
| `POST /health` | `405 Method Not Allowed`, `Allow: GET` | 메서드와 리소스의 의미 |
| `GET /missing` | `404 Not Found` | 존재하지 않는 경로 처리 |

### 실행 및 테스트

저장소 루트에서 Java 17 이상을 사용합니다.

```bash
mkdir -p out
javac --release 17 --add-modules jdk.httpserver -d out \
  05-backend/http-server/HealthServer.java \
  05-backend/http-server/HealthServerTest.java

# 통합 테스트 실행
java --add-modules jdk.httpserver -cp out HealthServerTest

# 서버 실행 (기본 포트 8080, 필요하면 포트 인자를 전달)
java --add-modules jdk.httpserver -cp out HealthServer
# 다른 터미널에서 확인
curl -i http://127.0.0.1:8080/health
```

### 코드에서 확인할 개념

- **서버 소켓과 포트:** `HttpServer.create(...)`가 로컬 주소와 포트에 서버를 준비합니다.
- **라우팅:** `createContext("/", ...)`에 등록한 핸들러가 요청을 받고, 예제는 경로와 메서드를 직접 구분합니다.
- **요청:** `HttpExchange`에서 HTTP 메서드와 URI를 읽습니다.
- **응답:** 상태 코드와 헤더를 설정한 뒤, UTF-8 바이트 본문을 전송합니다.
- **리소스 정리:** 요청·응답 스트림과 `HttpExchange`를 닫아 자원을 정리합니다.
- **테스트:** 실제 임의 포트에 서버를 띄우고 Java `HttpClient`로 성공·잘못된 메서드·없는 경로를 검증합니다.

이 예제는 HTTP 동작을 학습하기 위한 최소 서버이며, 운영 환경의 보안·동시성·입력 검증·로깅 기능을 갖춘 서버가 아닙니다. 다음 단계에서 같은 엔드포인트를 Spring Boot 컨트롤러로 옮겨 비교합니다.

## 프로젝트 기준

실습이 독립 실행 가능한 단계에 도달하면 별도 프로젝트 구조(src/main/java, src/test/java, 빌드 설정)를 사용하고, API 명세·실행 방법·테스트 결과를 README에 기록합니다.

현재는 학습 영역을 준비하는 단계이며, 완성하지 않은 기술을 사용 경험으로 과장하지 않습니다.
