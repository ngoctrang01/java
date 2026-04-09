FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

MAINTAINER wangiegie@gmail.com

ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms128m -Xmx256m -Djava.security.egd=file:/dev/./urandom"

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN mkdir -p /popular-daemon-quartz

WORKDIR /popular-daemon-quartz

EXPOSE 5007

ADD ./target/popular-daemon-quartz.jar ./

CMD sleep 120;java $JAVA_OPTS -jar popular-daemon-quartz.jar
