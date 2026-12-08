# 프로젝트 개요

-----

## 프로젝트 명

-----

영상 플랫폼 시스템

## 개발 목적

-----

영상 플랫폼을 바탕으로 그 구조를 객체지향적으로 구현해보고자 함.

## 주요 기능

-----

1. 로그인/로그아웃/계정 생성/계정 삭제 등의 계정 상호작용
2. 영상 시청/정보 확인 등의 영상 상호작용
3. 채널, 채널 구독 등의 채널 상호작용
4. 로그 기록

# 역할 분담

-----

ECB 패턴을 바탕으로 각각 Entity, Control, Boundary로 역할을 나눔.

- Entity: 김진효
- Control: 허준민
- Boundary: 현준환

# 개발 환경

-----

Java: Java 21.0.12

# 프로젝트 폴더 구조

-----

ECB패턴으로 크게 3개의 폴더 구조로 나뉩니다.

Entities / Controllers / Boundary

## Entities
- Account
- Channel
- Interfaces
- Log
- Subscription
- Video

## Controllers
- AccountManager
- ChannelManager
- VideoManager
- DataManager
- Platform
- Server

## Boundary
완료 후 작성

# 실행 방법

-----

Boundary 패키지의 Main.java를 실행시킵니다.
실행에 필요한 초기 데이터는 실행 이후 자동으로 생성됩니다.

# OOP 적용 내용

-----

## Boundary
추가 기입

## Controller

### 1. 패키지 구성

| 패키지 | 주요 클래스 / 인터페이스 | 역할 |
|---|---|---|
| `Controllers.Platform` | `CommonPlatform`, `MainPlatform` | Boundary가 사용하는 단일 진입점(퍼사드). 요청을 각 Manager에 위임 |
| `Controllers.Server` | `CommonServer`, `MainServer` | 서버 연결, 객체 생성 및 조립 |
| `Controllers.AccountManager` | `CommonAccountManager`, `OurAccountManager`, `GoogleAccountManager` | 로그인·로그아웃, 자체 계정 생성·삭제·비밀번호 변경 |
| `Controllers.VideoManager` | `CommonVideoManager`, `MainVideoManager` | 영상 검색·조회·재생·업로드 |
| `Controllers.ChannelManager` | `CommonChannelManager`, `MainChannelManager` | 채널 조회, 구독·구독 취소 |
| `Controllers.DataManager` | `CommonDataManager` 및 `Account`/`Video`/`Channel`/`Subscription`/`Log` DataManager | 메모리 데이터 저장·검색 |
| `Controllers` (인터페이스) | `AccountLoginable`, `AccountInteractable`, `VideoInteractable`, `ChannelInteractable`, `LogPrintable` | 역할별 기능 규약 |

---

### 2. OOP 4대 원칙 적용

#### 2.1 캡슐화 (Encapsulation)
- `MainPlatform`의 의존 객체 필드를 `private final`로 선언해 외부 변경을 막음
- 생성자에서 `Objects.requireNonNull`로 필수 의존 객체를 검증
- 비밀번호 해시·검증 메서드를 `OurAccountManager` 내부에 `private`으로 숨김
- `CommonDataManager.getData()`는 내부 리스트 대신 **복사본**을 반환해 원본 데이터를 보호
- 비밀번호 처리
    - `PBKDF2WithHmacSHA256` + 무작위 솔트로 해시 저장
    - `MessageDigest.isEqual()`로 고정 시간 비교
    - 사용 후 `clearPassword()`로 평문 비밀번호 제거

#### 2.2 추상화 (Abstraction)
- 역할별 인터페이스로 "무엇을 하는가"만 공개
    - `AccountLoginable`: 로그인·로그아웃
    - `AccountInteractable`: 자체 계정 생성·삭제·비밀번호 변경
    - `VideoInteractable`: 영상 검색·재생·업로드
    - `ChannelInteractable`: 채널 조회·구독
- `Common*` 추상 클래스로 Manager·Server·DataManager의 공통 구조를 정의
- `MainPlatform`이 퍼사드 역할을 맡아, Boundary는 내부 Manager 구조를 몰라도 기능을 사용할 수 있음

#### 2.3 상속 (Inheritance)
- `Common*` → `Main*` / `Our*` / `Google*` 구조로 공통 로직을 상위 클래스에 두고 하위 클래스에서 구체화

  ```
  CommonAccountManager ─┬─ OurAccountManager
                        └─ GoogleAccountManager
  CommonVideoManager ──── MainVideoManager
  CommonChannelManager ── MainChannelManager
  CommonDataManager<T> ─┬─ AccountDataManager / VideoDataManager / ChannelDataManager
                        └─ SubscriptionDataManager / LogDataManager
  CommonServer ────────── MainServer
  CommonPlatform ──────── MainPlatform
  ```
- 제네릭(`CommonDataManager<T>`, `CommonPlatform<A, V>`)으로 타입별 중복 코드를 줄임

#### 2.4 다형성 (Polymorphism)
- **오버라이딩**
    - `logIn()`, `isPlatformAccount()`: 계정 종류(자체 / Google)별로 다르게 구현
    - `LogPrintable.print()`: 클래스별 로그 출력 방식 재정의 가능
- **오버로딩**
    - `search(String keyword)`: 키워드 검색
    - `search(List<String> tags)`: 태그 검색
- **함수형 인터페이스 활용**
    - DataManager의 검색 메서드가 `Predicate<T>`를 받아 조건만 바꿔 재사용

---

### 3. SOLID 원칙 적용

| 원칙 | 적용 내용 |
|---|---|
| **SRP** (단일 책임) | Platform은 위임, Server는 연결, Manager는 계정·영상·채널 기능, DataManager는 저장으로 책임을 나눔 |
| **OCP** (개방-폐쇄) | `Common*` 추상 클래스와 `print()` 재정의 지점으로 새 구현체를 추가할 수 있는 구조 |
| **LSP** (리스코프 치환) | 하위 Manager들이 상위 클래스의 메서드 규약을 유지 |
| **ISP** (인터페이스 분리) | 로그인(`AccountLoginable`)과 계정 관리(`AccountInteractable`)를 분리해, 필요한 기능만 구현 |
| **DIP** (의존성 역전) | `MainPlatform`이 구체 클래스를 직접 생성하지 않고 생성자 주입으로 추상 타입을 받음 |


## Entity
추가 기입

# 객체지향 설계 개선 내용

-----

# 기능 테스트 결과

-----

# 생성형 AI 활용

-----

### Entity



### Control

활용 도구: ChatGPT(코드 작성), Gemini(코드 문서화), Claude(코드 작성, 개선 사항)
활용 수준: 3
주요 활용 사례 및 생성 코드 수정 내용: 각 자식 클래스의 구체적인 메소드 구현, DataManager 전반의 작성, 변경 사항에 대한 오류 검증

### Boundary