# Reply Backend - 댓글 시스템 백엔드 서비스

Spring Boot와 Kotlin으로 개발된 멀티 사이트 댓글 시스템 백엔드 API 서버입니다.

## 🚀 주요 기능

### 댓글 관리
- 계층형 댓글 구조 (최대 3단계 깊이)
- 댓글 CRUD 작업
- 좋아요/싫어요 기능
- 댓글 정렬 및 재정렬
- 댓글 조회수 및 통계

### 사이트 관리
- 멀티 사이트 지원 (하나의 백엔드로 여러 사이트 관리)
- 도메인 기반 접근 제어
- 사이트별 커스텀 테마 및 스킨
- 사이트별 설정 관리

### 사용자 인증
- JWT 기반 인증
- OAuth2 소셜 로그인 (카카오, 구글, 네이버)
- SSO (Single Sign-On) 지원
- 사용자 프로필 관리

### 결제 및 구독
- 포트원(PortOne) 결제 연동
- 구독 관리 (Pro, Business 플랜)
- 자동 결제 및 청구
- 결제 내역 관리

### 관리자 기능
- 관리자 대시보드
- 댓글 모더레이션
- 통계 및 분석
- 사이트 관리
- 사용자 관리

### 파일 관리
- 이미지 업로드 (Cloudflare R2 또는 로컬 저장소)
- 썸네일 생성
- 첨부파일 관리

### 실시간 기능
- WebSocket 기반 실시간 댓글 업데이트
- 실시간 알림 (FCM)

### 추가 기능
- 이메일 발송 (비밀번호 재설정, 문의 등)
- Redis 캐싱
- Swagger/OpenAPI 문서화

## 🛠 기술 스택

- **언어**: Kotlin 1.9.20
- **프레임워크**: Spring Boot 3.2.0
- **데이터베이스**: MariaDB
- **캐시**: Redis
- **인증**: JWT, OAuth2
- **파일 저장소**: Cloudflare R2
- **빌드 도구**: Gradle
- **문서화**: Swagger/OpenAPI

## 📋 필수 요구사항

- Java 17 이상
- MariaDB 10.x 이상
- Redis 6.x 이상
- Gradle 7.x 이상

## 🔧 설치 및 실행

### 1. 저장소 클론

```bash
git clone https://github.com/juheon-kim/server-reply.git
cd server-reply
```

### 2. 환경 변수 설정

`src/main/resources/application.yml` 파일을 환경에 맞게 수정하거나, 환경 변수를 설정하세요.

주요 환경 변수:
- `JWT_SECRET`: JWT 토큰 암호화 키
- `KAKAO_CLIENT_ID`, `KAKAO_CLIENT_SECRET`: 카카오 OAuth 설정
- `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`: 구글 OAuth 설정
- `NAVER_CLIENT_ID`, `NAVER_CLIENT_SECRET`: 네이버 OAuth 설정
- `CLOUDFLARE_R2_ACCESS_KEY_ID`, `CLOUDFLARE_R2_SECRET_ACCESS_KEY`: Cloudflare R2 설정
- `PORTONE_API_KEY`, `PORTONE_API_SECRET`: 포트원 결제 설정

### 3. 데이터베이스 설정

MariaDB 데이터베이스를 생성하고 `application.yml`에 연결 정보를 설정하세요.

```yaml
spring:
  datasource:
    url: jdbc:mariadb://localhost:3306/your_database
    username: your_username
    password: your_password
```

### 4. 빌드 및 실행

```bash
# 프로젝트 빌드
./gradlew build

# 애플리케이션 실행
./gradlew bootRun
```

또는 IDE에서 `CommentServiceApplication.kt`를 실행하세요.

### 5. API 문서 확인

애플리케이션 실행 후 다음 URL에서 API 문서를 확인할 수 있습니다:
- Swagger UI: http://localhost:8080/api/swagger-ui.html
- API Docs: http://localhost:8080/api/api-docs

## 📁 프로젝트 구조

```
src/main/kotlin/com/comdeply/comment/
├── app/                    # 애플리케이션 계층
│   ├── admin/             # 관리자 API
│   │   ├── cntr/          # 컨트롤러
│   │   └── svc/            # 서비스
│   └── web/               # 웹 API
│       ├── cntr/          # 컨트롤러
│       └── svc/            # 서비스
├── common/                 # 공통 유틸리티 및 예외 처리
├── config/                 # 설정 클래스 (Security, JWT, Redis 등)
├── dto/                    # 데이터 전송 객체
├── entity/                 # JPA 엔티티
├── portone/               # 포트원 결제 연동 모듈
├── repository/            # 데이터 접근 계층
└── utils/                 # 유틸리티 클래스
```

## 🔐 인증 방식

### JWT 토큰 사용

API 요청 시 Authorization 헤더에 JWT 토큰을 포함하세요:

```
Authorization: Bearer {token}
```

### OAuth2 소셜 로그인

- 카카오: `/api/oauth2/authorization/kakao`
- 구글: `/api/oauth2/authorization/google`
- 네이버: `/api/oauth2/authorization/naver`

로그인 성공 후 JWT 토큰이 발급됩니다.

## 📝 주요 API 엔드포인트

### 댓글
- `GET /api/comments` - 댓글 목록 조회
- `POST /api/comments` - 댓글 작성
- `PUT /api/comments/{id}` - 댓글 수정
- `DELETE /api/comments/{id}` - 댓글 삭제
- `POST /api/comments/{id}/like` - 좋아요
- `POST /api/comments/{id}/dislike` - 싫어요

### 사이트
- `GET /api/sites` - 사이트 목록
- `POST /api/sites` - 사이트 생성
- `PUT /api/sites/{id}` - 사이트 수정
- `DELETE /api/sites/{id}` - 사이트 삭제

### 사용자
- `POST /api/auth/register` - 회원가입
- `POST /api/auth/login` - 로그인
- `GET /api/users/me` - 현재 사용자 정보

상세한 API 문서는 Swagger UI를 참조하세요.

## 🔄 데이터베이스 마이그레이션

애플리케이션은 JPA의 `ddl-auto: update` 설정으로 자동으로 테이블을 생성/업데이트합니다.

초기 데이터가 필요한 경우 `test_data.sql` 파일을 참조하세요.

## 🧪 테스트

```bash
./gradlew test
```

## 📦 배포

### Docker (추후 추가 예정)

```bash
docker build -t reply-backend .
docker run -p 8080:8080 reply-backend
```

### 환경별 설정

- `application.yml`: 기본 설정
- 환경 변수로 각 설정을 오버라이드할 수 있습니다

## 🛡 보안

- JWT 토큰 기반 인증
- BCrypt 패스워드 암호화
- CORS 설정
- 도메인 검증 인터셉터
- SQL Injection 방지 (JPA 사용)
- XSS 방지 (입력 검증)

## 📄 라이선스

이 프로젝트는 비공개 프로젝트입니다.

## 👥 기여

이슈 및 풀 리퀘스트를 환영합니다.

## 📞 문의

프로젝트 관련 문의사항이 있으시면 이슈를 생성해주세요.

