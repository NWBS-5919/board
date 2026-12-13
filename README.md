# board

게시판 API (Spring Boot + JPA + MySQL)

## 실행 방법
1. MySQL에 `board` DB 생성
2. JWT 비밀키 환경변수 설정 (32바이트 이상)
   ```
   export JWT_SECRET="아무-문자열-32바이트-이상"
   ```
3. `./gradlew bootRun`
