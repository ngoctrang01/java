FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

MAINTAINER wangiegie@gmail.com

ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms128m -Xmx256m -Djava.security.egd=file:/dev/./urandom"

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN mkdir -p /popular-seata-server

WORKDIR /popular-seata-server

EXPOSE 8091

ADD ./target/popular-seata-server.jar ./

CMD sleep 180;java $JAVA_OPTS -jar popular-seata-server.jar
