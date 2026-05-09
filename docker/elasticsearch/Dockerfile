FROM docker.elastic.co/elasticsearch/elasticsearch:8.13.0

# 설정 파일 복사 (필요시)
# COPY elasticsearch.yml /usr/share/elasticsearch/config/elasticsearch.yml

# 단일 노드 설정
ENV discovery.type=single-node
ENV xpack.security.enabled=false
ENV ES_JAVA_OPTS="-Xms512m -Xmx512m"

EXPOSE 9200 9300
