FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

MAINTAINER wangiegie@gmail.com

ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms128m -Xmx256m -Djava.security.egd=file:/dev/./urandom"

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN mkdir -p /popular-daemon-elastic-job

WORKDIR /popular-daemon-elastic-job

EXPOSE 5002

ADD ./target/popular-daemon-elastic-job.jar ./

CMD sleep 120;java $JAVA_OPTS -jar popular-daemon-elastic-job.jar
