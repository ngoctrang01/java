FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

MAINTAINER wangiegie@gmail.com

ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms128m -Xmx256m -Djava.security.egd=file:/dev/./urandom"

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN mkdir -p /popular-xxl-job-admin

WORKDIR /popular-xxl-job-admin

EXPOSE 9080

ADD ./target/popular-xxl-job-admin.jar ./

CMD sleep 120;java $JAVA_OPTS -jar popular-xxl-job-admin.jar
