FROM docker.elastic.co/logstash/logstash:8.13.0

# 파이프라인 설정 복사
COPY pipeline/ /usr/share/logstash/pipeline/

# 설정 파일 복사 (필요시)
# COPY logstash.yml /usr/share/logstash/config/logstash.yml

ENV LS_JAVA_OPTS="-Xms256m -Xmx256m"

EXPOSE 5044 9600
