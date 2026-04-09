FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

WORKDIR /popular-register

ENV TZ=Asia/Shanghai \
    LANG=C.UTF-8 \
    JAVA_OPTS="-Xms512m -Xmx1024m -Djava.security.egd=file:/dev/./urandom"

ARG JAR_FILE=target/popular-register.jar

COPY ${JAR_FILE} /popular-register/app.jar

EXPOSE 8848 9848

CMD sleep 30; java $JAVA_OPTS -jar app.jar
