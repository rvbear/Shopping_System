### 1. 실행방법

1. env 파일 파일 구성

```yaml
# .env
# DB
LOCAL_HOST=localhost

# Docker 컨테이너 내부의 데이터베이스 hostname 설정
DOCKER_HOST=host.docker.internal

# MySQL
MYSQL_ROOT_PASSWORD=
MYSQL_DATABASE=
MYSQL_USER=
MYSQL_PASSWORD=
```

1. 터미널에서 해당 명령어 입력

```bash
docker compose up -d --build
```

### 2. 실행화면

- 주문 목록 조회
    
    <img width="643" height="708" alt="주문 목록 조회" src="https://github.com/user-attachments/assets/cd1dfdbe-7c7c-444a-a9b9-c53c110f396d" />

    
- 재고가 1인 상품에 주문을 2번 시도 했을 경우
    - 재고가 1인 상품
        
        <img width="791" height="651" alt="재고가 1인 상품" src="https://github.com/user-attachments/assets/95edb1ad-3092-4078-b0e7-15db40355f16" />

        
    - 첫번째 시도
        
        <img width="809" height="725" alt="첫번째 시도" src="https://github.com/user-attachments/assets/ca5785e8-bfcd-4d66-8873-592caf8a15c6" />

        
    - 두번째 시도
        
        <img width="797" height="736" alt="두번째 시도" src="https://github.com/user-attachments/assets/a9d53b16-ad4a-48d8-af8e-540f21919ad3" />
