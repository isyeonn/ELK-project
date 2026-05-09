# ELK Project

ELK 스택(Elasticsearch, Logstash, Kibana)과 Spring Boot 기반 로그 수집/분석 프로젝트

## 기술 스택

- **Backend**: Spring Boot (Gradle)
- **Logging**: ELK Stack
    - Elasticsearch: 검색/저장 엔진
    - Logstash: 로그 수집/변환
    - Kibana: 시각화
- **Infra**: Docker, Docker Compose

## 프로젝트 구조

```
ELK-project/
├── src/                    # Spring Boot 소스
├── docker/
│   ├── elasticsearch/      # Elasticsearch Dockerfile, 설정
│   ├── logstash/
│   │   └── pipeline/       # Logstash 파이프라인 설정
│   ├── kibana/             # Kibana Dockerfile, 설정
│   └── app/                # Spring Boot 앱 Dockerfile
├── docker-compose.yml      # 전체 스택 오케스트레이션
└── build.gradle
```

## 명령어

```bash
# 빌드
./gradlew build

# Docker 실행
docker-compose up -d

# Docker 중지
docker-compose down
```
