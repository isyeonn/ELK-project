# Docker 구성

ELK 스택 및 Spring Boot 애플리케이션을 위한 Docker 설정

## 디렉토리 구조

```
docker/
├── docker-compose.yml
├── app/
│   └── Dockerfile
├── elasticsearch/
│   ├── Dockerfile
│   └── config/
│       └── elasticsearch.yml
├── kibana/
│   ├── Dockerfile
│   └── config/
│       └── kibana.yml
└── logstash/
    ├── Dockerfile
    ├── config/
    │   └── logstash.yml
    └── pipeline/
        └── logstash.conf
```

## 서비스 포트

| 서비스 | 포트 | 설명 |
|--------|------|------|
| Elasticsearch | 9200, 9300 | REST API, 노드 통신 |
| Logstash | 5044, 9600 | 로그 수집, 모니터링 API |
| Kibana | 5601 | 웹 UI |
| App | 8080 | Spring Boot |

## 실행 방법

```bash
# 프로젝트 루트에서 실행
docker-compose -f docker/docker-compose.yml up -d

# docker 디렉토리에서 실행
cd docker && docker-compose up -d

# 로그 확인
docker-compose -f docker/docker-compose.yml logs -f

# 특정 서비스 로그
docker-compose -f docker/docker-compose.yml logs -f elasticsearch

# 중지
docker-compose -f docker/docker-compose.yml down

# 볼륨 포함 삭제
docker-compose -f docker/docker-compose.yml down -v
```

## Dockerfile 설명

### Elasticsearch
- 이미지: `docker.elastic.co/elasticsearch/elasticsearch:8.13.0`
- 단일 노드 모드
- 보안 비활성화 (개발용)
- 메모리: 512MB

### Logstash
- 이미지: `docker.elastic.co/logstash/logstash:8.13.0`
- TCP 5044 포트로 JSON 로그 수신
- Elasticsearch로 로그 전송
- 메모리: 256MB

### Kibana
- 이미지: `docker.elastic.co/kibana/kibana:8.13.0`
- Elasticsearch 연결
- 한국어 설정

### App (Spring Boot)
- 이미지: `eclipse-temurin:17-jre-alpine`
- 프로파일: docker
- JAR 파일 실행

## 설정 파일

### elasticsearch.yml
- 클러스터명: elk-cluster
- 단일 노드 모드
- CORS 활성화

### logstash.yml
- 워커 수: 2
- 배치 사이즈: 125

### kibana.yml
- 언어: 한국어 (ko-KR)
- 모니터링 활성화

### logstash.conf (파이프라인)
- Input: TCP 5044 (JSON)
- Output: Elasticsearch (app-logs-YYYY.MM.dd 인덱스)

## 네트워크

- `elk-network`: 브릿지 네트워크로 모든 컨테이너 연결

## 볼륨

- `elasticsearch-data`: Elasticsearch 데이터 영속화

## 의존성

```
elasticsearch (healthcheck)
    ├── logstash
    └── kibana

logstash
    └── app
```

## 접속 URL

- Elasticsearch: http://localhost:9200
- Kibana: http://localhost:5601
- App: http://localhost:8080
