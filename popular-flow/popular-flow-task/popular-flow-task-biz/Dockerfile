FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

MAINTAINER wangiegie@gmail.com

ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms512m -Xmx1024m -Djava.security.egd=file:/dev/./urandom"

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN mkdir -p /popular-flow-task

WORKDIR /popular-flow-task

EXPOSE 9030

ADD ./target/popular-flow-task-biz.jar ./

CMD sleep 60;java $JAVA_OPTS -jar popular-flow-task-biz.jar
