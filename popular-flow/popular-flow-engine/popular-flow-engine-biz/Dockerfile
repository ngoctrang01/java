FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

MAINTAINER wangiegie@gmail.com

ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms512m -Xmx1024m -Djava.security.egd=file:/dev/./urandom"

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN mkdir -p /popular-flow-engine

WORKDIR /popular-flow-engine

EXPOSE 9020

ADD ./target/popular-flow-engine-biz.jar ./

CMD sleep 60;java $JAVA_OPTS -jar popular-flow-engine-biz.jar
