FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:8.20.21

MAINTAINER wangiegie@gmail.com

ENV TZ=Asia/Shanghai
ENV JAVA_OPTS="-Xms128m -Xmx256m -Djava.security.egd=file:/dev/./urandom"

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

RUN mkdir -p /popular-jimu-platform

WORKDIR /popular-jimu-platform

EXPOSE 5008

ADD ./target/popular-jimu-platform.jar ./

CMD sleep 120;java $JAVA_OPTS -jar popular-jimu-platform.jar
