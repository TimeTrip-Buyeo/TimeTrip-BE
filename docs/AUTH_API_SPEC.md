# TimeTrip 인증(카카오/구글 소셜로그인 + JWT) API 명세

> 조사 기준: `feat/ar` 브랜치, 2026-08-13 시점 코드
> 대상 독자: 프론트엔드 개발자 (별도 레포지토리)
> 이 문서는 실제 코드를 직접 읽고 작성했으며, 확실하지 않은 부분은 "확인 필요"로 표기했습니다.

---

## 1. 인증 플로우 방식

**Token 기반 방식입니다. Authorization Code(redirect) 방식이 아닙니다.**

- 백엔드에는 카카오 `client-id`, `client-secret`, `redirect-uri` 설정이 전혀 없습니다 (`application.yml`에 카카오 관련 설정 자체가 없음).
- 프론트엔드(Android/iOS/Web)가 **카카오 SDK를 직접 사용해 카카오로부터 `accessToken`을 발급받고**, 그 `accessToken`을 백엔드로 그대로 전달하는 구조입니다.
- 백엔드는 전달받은 `accessToken`을 카카오 사용자 정보 API(`https://kapi.kakao.com/v2/user/me`)에 `Bearer` 토큰으로 실어 호출해서 유효성을 검증하고 사용자 정보를 가져옵니다.
- 즉 백엔드에는 `/oauth/authorize`, `/oauth/callback` 같은 리다이렉트 엔드포인트가 **없습니다**. 콜백 처리도 없습니다.

핵심 근거 코드 — `src/main/java/com/example/timetrip/global/oauth2/SocialLoginClient.java`:
```java
// 앱이 카카오/구글 SDK로 직접 받은 accessToken을 각 provider의 사용자 정보 API에 검증하는 진입점.
private static final String KAKAO_USER_INFO_URI = "https://kapi.kakao.com/v2/user/me";

public OAuth2UserInfo fetchUserInfo(User.Provider provider, String accessToken) {
    ...
    Map<String, Object> attributes = requestUserInfo(provider, uri, accessToken);
    ...
    return switch (provider) {
        case KAKAO -> new KakaoOAuth2UserInfo(attributes);
        case GOOGLE -> new GoogleOAuth2UserInfo(attributes);
    };
}
```

구글은 `access_token`이 우리 앱(`oauth2.google.client-id`)에 발급된 것이 맞는지 `aud` 클레임을 검증하고(`verifyGoogleAudience`), 카카오도 동일한 목적으로 `access_token`의 `app_id`가 우리 앱(`oauth2.kakao.app-id`)과 일치하는지 검증합니다(`verifyKakaoAppId`, `https://kapi.kakao.com/v1/user/access_token_info` 호출). 두 provider 모두 다른 앱에서 발급된 토큰은 통과하지 못합니다.

---

## 2. 엔드포인트 목록

전부 `src/main/java/com/example/timetrip/domain/user/controller/UserController.java`에 정의되어 있습니다. Base path/prefix 없음 (context-path 미설정, `server.port: 8081`).

공통 응답 포맷(아래 3번 섹션 참고): `{ isSuccess, code, message, result }`

### 2.1 카카오 로그인
- **POST `/users/kakao`**
- 인증 불요 (SecurityConfig whitelist에 등록)
- Request Body:
  ```json
  { "accessToken": "string" }
  ```
  (카카오 SDK가 발급한 access token)
- Response Body (`result`):
  ```json
  { "accessToken": "string", "refreshToken": "string" }
  ```
- 최초 로그인이면 자동 회원가입, 기존 회원이면 로그인 처리 (8번 항목 참고)

### 2.2 구글 로그인
- **POST `/users/google`**
- 인증 불요
- Request Body:
  ```json
  { "idToken": "string" }
  ```
  카카오와 다르게 **accessToken이 아니라 idToken**입니다 (`GoogleLoginRequest`). 구글 access token은 서명 SHA-1로 자동 매칭되는 Android 클라이언트 기준이라 앱 빌드/서명 환경에 따라 발급 대상(aud)이 달라지는 문제가 있어, `GoogleSignin.configure({ webClientId })`로 aud가 고정되는 idToken 방식으로 바꿨습니다. (`POST /users/google/withdraw`는 여전히 accessToken을 씁니다 — 아래 2.7 참고, 웹 탈퇴 페이지 전용이라 이 문제가 없습니다.)
- Response Body는 카카오와 동일 (`LoginResponse`)

### 2.2.1 개발용 로그인 (dev-login, 개발 환경 전용)
- **POST `/users/dev`**
- 인증 불요 (SecurityConfig whitelist에 등록)
- `app.dev-login.enabled=true`(환경변수 `DEV_LOGIN_ENABLED=true`)일 때만 존재하는 엔드포인트입니다. 운영 환경에서는 이 값이 기본적으로 `false`이므로 컨트롤러 빈 자체가 등록되지 않아 **404**가 됩니다(권한 문제가 아니라 라우트 자체가 없는 상태).
- 카카오/구글 SDK 없이, `email`만으로 테스트 회원을 조회/생성하고 실제와 동일한 JWT 발급 흐름(`UserCommandServiceImpl.login`)을 그대로 탑니다.
- Request Body (생략 가능):
  ```json
  { "email": "test@test.com" }
  ```
  - `email`을 생략하거나 빈 문자열이면 기본값 `dev@timetrip.local`이 사용됩니다.
  - 내부적으로 `User.Provider.DEV`, `providerId = email`로 저장되며, 카카오/구글 회원과 완전히 분리된 네임스페이스입니다. 같은 email로 다시 호출하면 같은 테스트 회원으로 로그인됩니다.
- Response Body: 카카오/구글 로그인과 동일한 `LoginResponse`
  ```json
  { "accessToken": "string", "refreshToken": "string" }
  ```
- 로그인 이후 흐름(재발급/로그아웃/내 정보 조회 등)은 실제 소셜 로그인 사용자와 완전히 동일합니다.

### 2.3 토큰 재발급 (reissue)
- **POST `/auth/token/reissue`**
- 인증 불요 (whitelist 등록, `/auth/token/reissue`)
- Request: **Body 없음.** `Refresh-Token`이라는 **커스텀 HTTP 헤더**로 전달 (Authorization 헤더 아님!)
  ```
  Refresh-Token: <refreshToken 문자열>
  ```
- Response Body (`result`): 로그인과 동일한 `LoginResponse` (accessToken, refreshToken 둘 다 재발급됨)
- 컨트롤러 코드:
  ```java
  @PostMapping("/auth/token/reissue")
  public ApiResponse<UserResponseDTO.LoginResponse> reissue(
          @RequestHeader("Refresh-Token") String refreshToken) {
      return ApiResponse.onSuccess(userCommandService.reissue(refreshToken));
  }
  ```
  > **참고**: `UserRequestDTO.ReissueRequest`(accessToken/refreshToken을 body로 받는 record)가 DTO 클래스에 정의되어 있지만, 실제 컨트롤러 어디에서도 사용되지 않는 **죽은 코드**입니다. 헤더 방식이 실제 동작입니다. 프론트는 반드시 헤더 방식으로 구현해야 합니다.
  > **주의(확인 필요 아님, 코드 사실)**: `reissue` 로직은 전달받은 refreshToken이 JWT로서 서명/만료만 유효한지(`jwtProvider.isValid`)만 검사하고, **Redis에 저장된 refreshToken과 일치하는지는 대조하지 않습니다.** `SecurityErrorCode`에 `REFRESH_TOKEN_NOT_FOUND`/`REFRESH_TOKEN_MISMATCH` 코드가 정의되어 있지만 실제로 던져지는 곳이 없습니다(죽은 코드). 즉 로그아웃 후에도 만료 전 refreshToken이면 재발급 API가 통과될 수 있습니다 — 백엔드 이슈일 수 있으니 참고만 하시고, 프론트 입장에서는 "로그아웃한 refreshToken도 만료 전이면 reissue가 성공할 수 있다" 정도로 인지하면 됩니다.

### 2.4 로그아웃
- **POST `/auth/logout`**
- 인증 필요 (`Authorization: Bearer <accessToken>`)
- Request Body: 없음
- Response: `result: null`, HTTP 204에 해당하는 코드(`COMMON204`)이지만 실제 HTTP status는 200으로 내려감 (아래 3번 참고)
- accessToken을 블랙리스트 등록 + Redis의 refreshToken 삭제

### 2.5 내 정보 조회
- **GET `/users`**
- 인증 필요
- Response Body (`result`):
  ```json
  { "id": 0, "name": "string" }
  ```
  > **주의**: 필드명이 `name`이지만 실제로는 `User.nickname` 값이 매핑됩니다 (`UserConverter.toUserInfoResponse` 확인 필요 — 아래 8번 참고). 프로필 이미지 URL, provider, language 등은 이 응답에 **포함되지 않습니다.**

### 2.6 회원 탈퇴
- **DELETE `/users`**
- 인증 필요
- Request Body: 없음
- Response: `result: null`
- 처리 순서: (카카오 계정이면) `SocialLoginClient.unlinkKakao()`로 카카오 앱 연동 해제 → 유저가 남긴 콘텐츠(콜라주/셀피/타임슬립 사진, 도감 진행상황) 및 연결된 S3 파일 삭제(`UserWithdrawalCleanupService`) → **`User` row 완전 삭제(하드 딜리트)** → 로그아웃 처리(액세스토큰 블랙리스트, 리프레시토큰 삭제)
- 같은 소셜 계정으로 재로그인하면 완전히 새 계정(새 PK)이 생성됩니다. 탈퇴 전 계정 복구/재활성화 기능은 없습니다.

### 2.7 웹 탈퇴 (앱 미설치 상태 대응, Google Play 계정삭제 정책)
- **POST `/users/kakao/withdraw`**, **POST `/users/google/withdraw`**
- 인증 불요(Bearer 토큰 없음) — Request Body의 소셜 access token 자체가 본인확인 역할
- Request Body: `{ "accessToken": "<카카오/구글 SDK accessToken>" }` (로그인 API와 동일한 형태)
- 처리 내용은 `DELETE /users`와 동일(unlink, 콘텐츠 삭제, 하드delete)하되, 앱 세션(자체 JWT)이 없는 상태에서 호출되므로 accessToken 블랙리스트 등록은 하지 않고 해당 유저의 refreshToken만 정리함
- 정적 페이지 `GET /account-deletion.html`(`src/main/resources/static/`)에서 카카오/구글 JS SDK로 로그인 후 이 API를 호출하도록 구현됨

### whitelist 외 인증 필요 여부 요약
`SecurityConfig`의 WHITELIST(인증 불요): `/swagger-ui/**`, `/v3/api-docs/**`, `/swagger-ui.html`, `/auth/token/reissue`, `/users/kakao`, `/users/google`, `/users/dev`(개발 환경에서만 실제로 존재), `/users/kakao/withdraw`, `/users/google/withdraw`, `/account-deletion.html`, 그리고 GET `/api/spots`, `/api/spots/*`, `/api/spots/*/stories`, `/api/spots/*/story`, `/api/stories/*/audio-guide`. 그 외 모든 요청은 `Authorization: Bearer <accessToken>` 필요.

---

## 3. JWT 토큰 구조

파일: `src/main/java/com/example/timetrip/global/jwt/JwtProvider.java`

- 알고리즘: **HS256**
- Claims:
  - `sub` (subject): `provider_providerId` 형태 문자열 (예: `KAKAO_12345678`) — `CustomOAuth2User.getLoginId()`
  - `id`: 사용자 PK (Long)
  - `iat`, `exp`
- 만료시간 (환경변수, 기본값은 `application.yml` 기준):
  - Access Token: `JWT_ACCESS_EXPIRATION_TIME` (기본 **1,800,000ms = 30분**)
  - Refresh Token: `JWT_REFRESH_EXPIRATION_TIME` (기본 **1,209,600,000ms = 14일**)
  - 검증 시 clock skew 60초 허용
- 발급 위치: **응답 Body**로만 내려줌. 쿠키/헤더로 내려주는 로직 없음.
  ```json
  { "accessToken": "...", "refreshToken": "..." }
  ```
- 클라이언트 재요청 시: `Authorization: Bearer <accessToken>` 헤더로 실어야 함 (일반 API 인증), reissue만 예외적으로 `Refresh-Token: <refreshToken>` 커스텀 헤더 사용.
  - 필터 코드(`JwtAuthenticationFilter.resolveToken`):
    ```java
    String bearer = request.getHeader("Authorization");
    if (StringUtils.hasText(bearer) && bearer.startsWith("Bearer ")) {
        return bearer.substring(7);
    }
    ```
- accessToken/refreshToken 둘 다 **재발급 시마다 새로 발급**됩니다(로그인/reissue 모두 두 토큰을 함께 새로 만듦). Refresh Token Rotation 방식입니다.

> **주의(코드 상 불일치, 확인 필요)**: JWT 자체의 refreshToken 만료시간은 `JWT_REFRESH_EXPIRATION_TIME`(기본 14일)이지만, Redis에 저장되는 TTL은 `UserCommandServiceImpl.REFRESH_TOKEN_TTL = Duration.ofDays(7)`로 **하드코딩된 7일**입니다. 즉 기본 설정 기준으로 refreshToken JWT 자체는 14일간 서명 유효기간이 남아있어도, Redis 키는 7일 뒤 사라집니다. reissue 로직이 Redis를 조회하지 않으므로(위 2.3 참고) 현재는 이 불일치가 기능에 영향을 주진 않지만, 추후 Redis 대조 로직이 추가되면 문제될 수 있는 부분이라 프론트팀도 참고할 만합니다.

---

## 4. Redis 활용

두 개의 별도 Repository가 Redis(`StringRedisTemplate`)를 사용합니다.

### 4.1 RefreshTokenRepository (`global/jwt/RefreshTokenRepository.java`)
- Key: `refresh:{userId}`
- Value: refreshToken 문자열
- TTL: 저장 시점에 `Duration.ofDays(7)` (서비스 코드에 하드코딩, 위 3번 참고)
- 로그인/reissue 시 `save()`로 덮어씀 (기존 값 교체)
- 로그아웃/탈퇴 시 `delete()`로 제거

### 4.2 BlacklistTokenRepository (`global/jwt/BlacklistTokenRepository.java`)
- Key: `blacklist:{accessToken}` (accessToken 원문 자체가 키에 포함됨)
- Value: 고정 문자열 `"logout"`
- TTL: 로그아웃 시점 기준 해당 accessToken의 **남은 만료시간**만큼만 유지 (`jwtProvider.getRemainingExpiration(accessToken)`)
- `JwtAuthenticationFilter`가 매 요청마다 `isBlacklisted(token)`을 체크해서 블랙리스트에 있으면 인증 처리를 하지 않음(401 처리로 이어짐)

### 로그아웃 시 처리 요약
```java
public void logout(Long userId, String accessToken) {
    Duration remaining = jwtProvider.getRemainingExpiration(accessToken);
    if (!remaining.isZero()) {
        blacklistTokenRepository.save(accessToken, remaining);
    }
    refreshTokenRepository.delete(userId);
}
```
→ accessToken은 블랙리스트에 올라가 남은 만료시간까지 재사용 불가, refreshToken은 Redis에서 바로 삭제. 단, 위에서 언급했듯 reissue API 자체는 Redis의 refreshToken 존재 여부를 확인하지 않으므로 **로그아웃된 refreshToken이라도 accessToken/refreshToken 재발급 자체는 막히지 않을 수 있습니다** (JWT 자체 만료 전이라면). 프론트는 로그아웃 후 해당 refreshToken을 클라이언트 저장소에서도 반드시 함께 폐기해야 합니다.

---

## 5. 에러코드

공통 응답 포맷(`ApiResponse`, `global/apiPayload/ApiResponse.java`):
```json
{
  "isSuccess": false,
  "code": "SEC401_1",
  "message": "유효하지 않은 토큰입니다.",
  "result": null
}
```

### 5.1 인증/보안 관련 — `SecurityErrorCode` (`global/exception/SecurityErrorCode.java`) — 실제 사용되는 코드
| code | HTTP | 메시지 |
|---|---|---|
| `SEC400_1` | 400 | 블랙리스트로 등록된 토큰입니다. |
| `SEC401_0` | 401 | 인증 자격 증명이 제공되지 않았거나 유효하지 않습니다. |
| `SEC401_1` | 401 | 유효하지 않은 토큰입니다. |
| `SEC401_2` | 401 | 만료된 토큰입니다. |
| `SEC401_3` | 401 | 지원하지 않는 토큰입니다. |
| `SEC404_0` | 404 | 리프레시 토큰이 존재하지 않습니다. (※ 정의만 있고 실제로 던져지는 곳 없음, 확인 필요) |
| `SEC404_1` | 404 | 리프레시 토큰이 일치하지 않습니다. (※ 정의만 있고 실제로 던져지는 곳 없음, 확인 필요) |
| `SEC401_4` | 401 | 유효하지 않은 소셜 로그인 토큰입니다. (카카오/구글 accessToken 검증 실패 시) |

> **참고**: `JwtErrorCode`(`global/exception/JwtErrorCode.java`, `JWT401`~`JWT405`)라는 별도 enum이 존재하지만 **코드베이스 어디서도 사용되지 않는 죽은 코드**입니다. 실제로 던져지는 것은 위 `SecurityErrorCode`입니다. 프론트는 `SEC4xx` 계열 코드만 신경 쓰면 됩니다.

### 5.2 인증되지 않은 요청 (Spring Security AuthenticationEntryPoint)
JWT 필터를 통과하지 못한(토큰 없음/무효/만료/블랙리스트) 요청이 인증이 필요한 엔드포인트에 접근하면 `SecurityConfig.unauthorizedEntryPoint()`가 직접 401 응답을 만듭니다. **세부 사유가 구분되어 내려옵니다** — `JwtAuthenticationFilter`가 `JwtProvider.resolveErrorCode(token)`로 만료(`EXPIRED_TOKEN`)/미지원(`UNSUPPORTED_TOKEN`)/그 외 무효(`INVALID_TOKEN`)/블랙리스트(`BLACKLISTED_TOKEN`)를 구분해 request attribute에 담고, `unauthorizedEntryPoint`가 그 사유에 맞는 `code`/`message`/HTTP status를 그대로 응답합니다(토큰 자체가 없는 경우에만 기본값 `SEC401_0` 사용). 예:
```json
{ "isSuccess": false, "code": "SEC401_2", "message": "만료된 토큰입니다.", "result": null }
```
> 참고: `AuthException`이 서비스 로직 안에서 발생한 경우(`ExceptionAdvice`의 `GeneralException` 핸들러 경유)와, Security 필터 단계에서 토큰 검증 실패로 `unauthorizedEntryPoint`가 직접 응답하는 경우는 트리거 지점이 다르지만, 둘 다 동일한 `SecurityErrorCode` 기반 JSON을 반환하므로 프론트는 `code` 필드만 보고 분기하면 됩니다.

### 5.3 공통 에러 — `FailureCode` (`global/apiPayload/code/base/FailureCode.java`)
| code | HTTP | 메시지 |
|---|---|---|
| `COMMON400` | 400 | 잘못된 요청입니다. |
| `COMMON401` | 401 | 인증에 실패했습니다. |
| `COMMON403` | 403 | 권한이 없습니다. |
| `COMMON404` | 404 | 컨텐츠를 찾지 못했습니다. |
| `COMMON500` | 500 | 서버 관리자에게 문의하세요. |

### 5.4 사용자 도메인 — `UserErrorCode` (`domain/user/exception/UserErrorCode.java`)
| code | HTTP | 메시지 |
|---|---|---|
| `USER404_1` | 404 | 사용자 정보가 존재하지 않습니다. |

### 5.5 성공 코드
로그인/토큰재발급/내정보조회 등은 공통 `SuccessCode._OK` (`COMMON200`, HTTP 200) 사용. 로그아웃/탈퇴는 `SuccessCode._NO_CONTENT` (`COMMON204`)를 쓰지만, **HTTP status는 200으로 내려갑니다** — `ApiResponse.of()`가 `ResponseEntity` 없이 그냥 객체를 반환하는 컨트롤러라 실제 HTTP status는 Spring이 기본값 200으로 내려줍니다 (컨트롤러가 `ApiResponse<Void>`를 그냥 리턴). 즉 `code` 필드는 `COMMON204`지만 **실제 HTTP status code는 200**입니다. 프론트는 HTTP status가 아니라 body의 `code`/`isSuccess` 필드로 성공 판정을 해야 합니다.

---

## 6. CORS 설정

**CORS 설정이 코드베이스에 전혀 없습니다.** (`WebMvcConfigurer.addCorsMappings`, `CorsConfigurationSource` Bean, `@CrossOrigin` 등 전부 검색했으나 매치 없음)

- `SecurityConfig`에도 `.cors(...)` 호출이 없습니다.
- `WebMvcConfig`(`global/config/WebMvcConfig.java`)에도 CORS 관련 오버라이드가 없습니다.

→ 현재 상태로는 브라우저 기반 프론트엔드(웹)에서 다른 origin으로 직접 API를 호출하면 CORS 에러가 발생할 가능성이 높습니다. 모바일 앱(Android/iOS 네이티브)이라면 CORS의 영향을 받지 않지만, **웹 프론트라면 백엔드팀에 CORS 설정 추가를 요청해야 합니다.** 이 부분은 "확인 필요"가 아니라 코드 상 명확한 사실(미설정)입니다.

---

## 7. 환경설정 (`src/main/resources/application.yml`)

```yaml
oauth2:
  google:
    client-id: ${GOOGLE_CLIENT_ID:dummy-client-id}    # 구글 access token의 aud 검증용
  kakao:
    app-id: ${KAKAO_APP_ID:dummy-app-id}    # 카카오 access token의 app_id 검증용

jwt:
  secret: ${JWT_SECRET}    # HS256 서명 키. 최소 32바이트 이상
  token:
    access-expiration-time: ${JWT_ACCESS_EXPIRATION_TIME:1800000}      # 기본 30분(ms)
    refresh-expiration-time: ${JWT_REFRESH_EXPIRATION_TIME:1209600000} # 기본 14일(ms)

spring:
  data:
    redis:
      host: ${REDIS_HOST:localhost}
      port: ${REDIS_PORT:6379}

server:
  port: 8081
```

**중요**: `oauth2.kakao.client-id`/`client-secret`/`redirect-uri` 같은 리다이렉트 방식용 설정 키는 `application.yml` 어디에도 없습니다(1번 항목의 "카카오 SDK accessToken을 프론트가 직접 받아 백엔드로 전달"하는 구조와 일치). 다만 `oauth2.kakao.app-id`는 존재하며, 이는 카카오 앱 키가 아니라 accessToken의 발급 대상(`app_id`)을 검증하기 위한 값입니다(위 1번 참고). `docker-compose.yml`에도 KAKAO 관련 환경변수는 없습니다(Redis 서비스만 정의됨).

카카오 앱 키/JavaScript 키 등은 **프론트엔드(카카오 SDK 초기화용)** 쪽에서 관리해야 하며, 백엔드 레포지토리에는 존재하지 않습니다. 프론트 개발자는 별도로 카카오 디벨로퍼스에서 발급받은 앱 키를 자체적으로 설정해야 합니다.

---

## 8. 회원 정보 관련

### 8.1 최초 로그인 시 처리 — 완전 자동 가입
추가 정보 입력 절차 없이 **최초 로그인 API 호출 한 번으로 회원가입 + 로그인이 동시에 처리**됩니다. 별도의 "회원가입" 엔드포인트가 없습니다.

`UserCommandServiceImpl.saveOrUpdate` (`domain/user/service/command/UserCommandServiceImpl.java`):
```java
public User saveOrUpdate(OAuth2UserInfo userInfo, User.Provider provider) {
    return userRepository.findByProviderAndProviderId(provider, userInfo.getProviderId())
            .map(user -> {
                user.updateProfile(userInfo.getNickname(), userInfo.getProfileImageUrl());
                user.updateLastLoginAt();
                return user;
            })
            .orElseGet(() -> userRepository.save(User.builder()
                    .nickname(userInfo.getNickname())
                    .profileImageUrl(userInfo.getProfileImageUrl())
                    .provider(provider)
                    .providerId(userInfo.getProviderId())
                    .language("ko")
                    .createdAt(LocalDateTime.now())
                    .lastLoginAt(LocalDateTime.now())
                    .build()));
}
```
- 기존 회원(같은 provider + providerId)이면 닉네임/프로필이미지를 **카카오/구글 최신 정보로 매번 덮어씀** + `lastLoginAt` 갱신.
- 신규면 자동 생성. `language` 기본값 `"ko"` 고정. 탈퇴한 계정은 row 자체가 삭제되므로 재로그인 시 항상 이 "신규" 분기를 탑니다.
- 신규가입과 기존로그인을 응답으로 구분할 방법이 없습니다 (`LoginResponse`에 `isNewUser` 같은 플래그 없음, **확인 필요/추가 요청 가능 지점**).

### 8.2 User 엔티티 필드 (`domain/user/entity/User.java`)
| 필드 | 타입 | 설명 |
|---|---|---|
| `id` | Long | PK |
| `nickname` | String(50) | 소셜 프로필 닉네임 (not null) |
| `profileImageUrl` | String(500) | 소셜 프로필 이미지 URL |
| `language` | String(5) | 기본 `"ko"` |
| `createdAt` | LocalDateTime | 가입일시 |
| `lastLoginAt` | LocalDateTime | 최근 로그인 일시 |
| `provider` | Enum(`KAKAO`,`GOOGLE`) | 소셜 provider |
| `providerId` | String(100) | 소셜 서비스의 고유 사용자 ID |

### 8.3 프론트가 실제로 받을 수 있는 필드 (API 응답 기준)
- **로그인 응답(`LoginResponse`)**: `accessToken`, `refreshToken` — **user 정보(닉네임/프로필이미지 등)는 로그인 응답에 전혀 포함되지 않습니다.** 로그인 직후 사용자 정보가 필요하면 별도로 `GET /users`를 호출해야 합니다.
- **내 정보 응답(`UserInfoResponse`, `GET /users`)**: `id`, `name` 두 필드뿐입니다.
  ```java
  public record UserInfoResponse(Long id, String name) {}
  ```
  `UserConverter.toUserInfoResponse(user)` 확인 결과, `name` 자리에는 `user.getNickname()`이 그대로 매핑됩니다 (`domain/user/converter/UserConverter.java`):
  ```java
  public static UserResponseDTO.UserInfoResponse toUserInfoResponse(User user) {
      return new UserResponseDTO.UserInfoResponse(user.getId(), user.getNickname());
  }
  ```
  `profileImageUrl`, `language`, `provider` 등은 이 응답에 **포함되지 않습니다** (DTO 정의상 필드가 없음, 확인 완료).

> 프론트 관점 요약: 현재 API로는 로그인 후 사용자의 프로필 이미지, 언어 설정 등을 조회할 방법이 없습니다. 필요하다면 백엔드에 `UserInfoResponse` 확장을 요청해야 합니다.

---

## 부록: 전체 인증 플로우 요약 (프론트 구현 가이드)

1. 프론트가 카카오 SDK로 로그인 → 카카오 `accessToken` 획득
2. `POST /users/kakao` 에 `{ "accessToken": "<카카오 토큰>" }` 전송
3. 응답으로 우리 서비스의 `{ accessToken, refreshToken }` 수신 → 안전한 저장소에 보관
4. 이후 모든 인증 필요 API 호출 시 `Authorization: Bearer <accessToken>` 헤더 사용
5. `accessToken` 만료(401, `SEC401_0` 또는 유사 응답) 시 `POST /auth/token/reissue`를 `Refresh-Token: <refreshToken>` 헤더로 호출 → 새 `{ accessToken, refreshToken }` 수신 후 둘 다 교체 저장
6. 로그아웃 시 `POST /auth/logout` (Bearer 필요) 호출 후 로컬에 저장된 토큰 전부 폐기
7. 회원탈퇴 시 `DELETE /users` (Bearer 필요) 호출 후 로컬 토큰 전부 폐기

---

## 확인 필요 항목 정리 (백엔드팀 재확인 권장)
1. reissue API가 Redis의 refreshToken과 대조하지 않는 것이 의도된 설계인지, 혹은 미구현 상태인지
2. 로그인 응답에 신규가입 여부(`isNewUser`) 플래그 추가 계획이 있는지
3. 웹 프론트 사용 예정이라면 CORS 설정 추가 일정

> ~~세부 401 사유 미구분~~, ~~카카오 audience 검증 없음~~ 항목은 이후 `main`에 반영된 변경(`JwtAuthenticationFilter.resolveErrorCode` + `SecurityConfig` 동적 에러 응답, `SocialLoginClient.verifyKakaoAppId`)으로 해결되어 목록에서 제외했습니다. 자세한 내용은 각각 3번, 1번 섹션 참고.
