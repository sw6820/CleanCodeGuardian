# 프리코스 챌린지: Spring AI 기반 "Clean Code Guardian" 개발

## 1. 프로젝트 개요

### 1.1. 프로젝트 명

**Clean Code Guardian (AI 코드 리뷰어 CLI)**

### 1.2. 기획 의도

이전 로또 미션을 수행하며 `indent depth` 제한, `else` 예약어 사용 금지, 메소드 길이 15라인 제한 등 다양한 제약 사항을 지키기 위해 노력했습니다. 이번 챌린지에서는 **Spring AI**를 활용하여, 터미널에서 사용자가 작성한 Java 파일 경로를 입력하면 **우아한테크코스 스타일 가이드와 제약 사항 위반 여부를 분석해주는 CLI 도구**를 구현합니다.

### 1.3. 학습 목표

- **낯선 도구 도전:** `Spring AI` 프레임워크를 학습하고 LLM(Large Language Model)을 애플리케이션에 통합한다.

- **로컬 AI 활용:** 상용 API 대신 **Local LLM(Ollama)**을 활용하여, 인터넷 연결 없이도 동작하고 데이터 프라이버시가 보장되는 AI 서비스를 구축한다.

- **CLI 애플리케이션 구축:** 웹 서버가 아닌, 사용자와 터미널에서 상호작용하는 견고한 콘솔 애플리케이션을 만든다.

- **기존 역량 강화:** 로또 미션에서 익힌 `MVC 패턴`, `도메인 분리`, `TDD`를 Spring Boot 환경에 적용한다.


## 2. 기능 요구 사항

### 핵심 기능

1. **애플리케이션 시작**: `java -jar`로 실행 시 환영 문구를 출력하고 파일 경로 입력을 대기한다.

2. **코드 파일 읽기**: 사용자가 입력한 경로(예: `src/main/java/lotto/Lotto.java`)의 파일을 읽어온다.

3. **AI 분석 요청**: 읽어온 코드 내용과 "프리코스 코딩 컨벤션 프롬프트"를 조합하여 로컬 Ollama 서버에 전송한다.

4. **제약 사항 검증 (AI 역할)**:

    - Indent Depth 2 이하 준수 여부

    - 3항 연산자 사용 여부

    - 메소드 길이 15라인 제한 준수 여부

    - 매직 넘버 사용 여부

    - 예외 처리 방식 적절성

5. **리포트 출력**: 분석 결과를 터미널에 가독성 좋게 출력하고 프로그램을 종료하거나 다음 입력을 대기한다.


## 3. 기술 스택

- **Language:** Java 21

- **Framework:** Spring Boot 3.2+ (Non-Web, `CommandLineRunner` 활용)

- **AI Integration:**

    - **Primary:** Spring AI + **Ollama** (Local LLM)

    - **Model:** `Llama 3` (8B) 또는 `Mistral`

- **UI/Input:** Standard Input/Output (`System.in`, `System.out` 또는 `java.util.Scanner`)

- **Testing:** JUnit 5, AssertJ

- **Build Tool:** Gradle


## 4. 3주차 상세 진행 계획

### 1주차: 환경 구축 및 Spring AI 학습 (CLI 프로토타입)

**목표:** 로컬 Ollama와 연동하여 터미널에서 AI와 대화하는 간단한 콘솔 앱 만들기

- **Day 1-2: 사전 조사 및 환경 설정**

    - **Ollama 설치:** 공식 사이트에서 설치 및 `ollama pull llama3` 실행.

    - **프로젝트 생성:** Spring Boot (Web 의존성 제외), `spring-ai-ollama` 추가.

- **Day 3-5: 프롬프트 엔지니어링 기초**

    - `CommandLineRunner`를 구현하여 앱 실행 시 바로 프롬프트가 뜨도록 설정.

    - 자바 코드를 문자열로 하드코딩해서 넣고, AI가 리뷰 결과를 텍스트로 뱉어내는지 테스트.

- **Day 6-7: 1주차 회고 및 정리**

    - 콘솔 환경에서의 비동기 처리(AI 응답 대기 중 로딩 표시 구현 등) 고민.


### 2주차: 비즈니스 로직 구현 (MVC 패턴 적용)

**목표:** 파일 입출력 구현 및 구조화된 응답(JSON) 파싱

- **Day 1-3: 도메인 설계 및 파일 입출력**

    - **InputView**: `Scanner`를 사용하여 사용자로부터 파일 경로 입력받기.

    - **FileLoader**: `java.nio.file` 패키지를 사용하여 실제 파일 내용 읽기.

- **Day 4-5: Output Parser 적용 (핵심)**

    - AI의 자유로운 텍스트 응답을 `ReviewResult` 객체로 변환하기 위해 `BeanOutputParser` 적용.

    - 프롬프트에 "JSON 포맷 준수" 강력 지시.

- **Day 6-7: Controller 연결**

    - `LottoController`처럼 전체 흐름을 제어하는 메인 컨트롤러 구현.

    - `InputView` -> `FileLoader` -> `AiService` -> `OutputView` 흐름 완성.


### 3주차: 완성도 높이기 및 리팩터링

**목표:** 사용자 경험(UX) 개선 및 예외 처리

- **Day 1-3: 테스트 코드 작성**

    - 도메인 로직 단위 테스트.

    - AI 서비스 계층은 Mocking하여 테스트 속도 확보.

- **Day 4-5: 예외 처리 및 UX 개선**

    - **로딩 인디케이터:** AI 분석이 5~10초 걸리므로, "분석 중..." 메시지나 스피너(ASCII Art) 구현.

    - **색상 출력:** ANSI Escape Code를 활용하여 합격(초록), 불합격(빨강)을 컬러로 출력.

- **Day 6-7: 문서화 및 최종 제출**

    - `README.md`에 실행 방법(`java -jar`) 및 Ollama 모델 설정법 상세 기술.


## 5. 예상 결과물 (실행 예시)

```
$ java -jar clean-code-guardian.jar

   ______  __                    ______          __
  / ____/ / /___  ____ _____    / ____/___  ____/ /__
 / /     / / __ \/ __ `/ __ \  / /   / __ \/ __  / _ \
/ /___  / / /_/ / /_/ / / / / / /___/ /_/ / /_/ /  __/
\____/ /_/\____/\__,_/_/ /_/  \____/\____/\__,_/\___/
                                       v1.0.0

[INFO] Clean Code Guardian을 시작합니다. (Model: Llama 3)
[INFO] 분석할 Java 파일의 경로를 입력해 주세요. (종료: q)
>> src/main/java/lotto/domain/Lotto.java

[분석 중...] 🤖 로컬 모델이 코드를 꼼꼼히 살펴보고 있습니다...
(약 8초 소요 예상)

================ [ 분석 결과 ] ================
파일명: Lotto.java
점수: 85 / 100

[통과 항목]
  ✔ 클래스 명명 규칙 (PascalCase)
  ✔ indent depth 2 이하 준수
  ✔ 3항 연산자 미사용

[개선 제안]
  1. Line 45: 메소드 길이 초과
     - 현재: 18 lines
     - 기준: 15 lines
     - 제안: 검증 로직을 별도 private 메소드로 분리하세요.

  2. Line 12: 매직 넘버 감지 ('1000')
     - 제안: 'LOTTO_PRICE'와 같은 상수로 추출하세요.
===============================================

[INFO] 계속 분석하시겠습니까? 파일 경로를 입력해 주세요.
>> q
[INFO] 프로그램을 종료합니다.
```

## 6. 챌린지 포인트 (스스로에게 던지는 제약)

1. **Spring Web 의존성 제거**: `spring-boot-starter-web` 없이 오직 `spring-boot-starter`와 `spring-ai-ollama`만으로 가볍게 구동한다.

2. **객체지향 원칙 유지**: AI 도구를 만들지만, 이 도구 자체의 코드도 로또 미션 수준의 클린 코드로 작성한다.

3. **사용자 친화적 CLI**: 딱딱한 텍스트 나열보다는, ASCII Art와 로딩 표시 등을 통해 "사용하고 싶은" 도구로 만든다.

# Clean Code Guardian (AI 코드 리뷰어 CLI)

Spring AI와 로컬 LLM(Ollama)을 활용하여 Java 코드를 분석하고, 우아한테크코스 프리코스 스타일 가이드 위반 여부를 피드백해 주는 CLI 도구입니다.

## 프로젝트 개요

- **목표**: 로컬 환경에서 보안 걱정 없이 작동하는 AI 코드 리뷰어 개발

- **핵심 기술**: Java 21, Spring Boot 3.2+, Spring AI, Ollama

- **아키텍처**: MVC 패턴 (CLI 환경)


## 기능 목록 (Todo List)

### 1. 환경 설정 및 기반 작업

- [ ] Spring Boot 프로젝트 생성 (Web 의존성 제외)

- [ ] Spring AI Ollama 의존성 추가 및 설정 (`application.yml`)

- [ ] `.gitignore` 설정 (API Key, 빌드 파일 등)

- [ ] `README.md` 작성


### 2. 핵심 도메인 설계

- [ ] **ReviewResult**: AI 분석 결과를 담을 객체 (점수, 통과 항목, 개선 제안 등)

- [ ] **Violation**: 개별 위반 사항을 담을 객체 (라인 번호, 내용, 제안)

- [ ] **ReviewRequest**: 분석 요청 정보를 담을 객체 (파일 경로, 코드 내용)


### 3. AI 서비스 구현 (Spring AI)

- [ ] **Ollama 연결 확인**: 헬스 체크 및 기본 통신 테스트 (`ChatClient`)

- [ ] **System Prompt 작성**: AI에게 '코드 리뷰어' 페르소나 부여 및 제약 사항(Indent, 3항 연산자 등) 주입

- [ ] **Output Parser 구현**: AI의 응답(JSON)을 자바 객체(`ReviewResult`)로 변환 (`BeanOutputParser`)

- [ ] **AiReviewService 구현**: 프롬프트와 코드를 조합하여 AI에 요청하고 결과 반환


### 4. 파일 입출력 (I/O)

- [ ] **InputView**: 사용자로부터 파일 경로 입력 받기 (`Scanner`)

- [ ] **FileLoader**: 입력된 경로의 `.java` 파일 읽기 (`java.nio`)

- [ ] **OutputView**: 분석 결과를 터미널에 출력 (기본 텍스트)

- [ ] **OutputView 개선**: ANSI Color를 적용하여 가독성 향상 (성공/실패 색상 구분)

- [ ] **Loading UI**: AI 분석 대기 중 로딩 인디케이터 표시


### 5. 메인 로직 및 제어

- [ ] **ReviewController**: Input -> Service -> Output 흐름 제어

- [ ] **ApplicationRunner**: `java -jar` 실행 시 진입점 구현 (`CommandLineRunner`)

- [ ] **예외 처리**: 올바르지 않은 파일 경로, Ollama 서버 미연동 등 예외 핸들링


## 실행 방법

### 1. 사전 요구 사항

- **Ollama 설치 및 실행**: [Ollama 공식 홈페이지](https://ollama.com/ "null")

- **모델 다운로드**: 터미널에서 `ollama pull llama3` 실행


### 2. 빌드 및 실행

```
./gradlew clean build
java -jar build/libs/CleanCodeGuardian-1.0-SNAPSHOT.jar
```