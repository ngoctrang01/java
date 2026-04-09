FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/mysql-server:8.0.32

MAINTAINER popular(wangiegie@gmail.com)

ENV TZ=Asia/Shanghai

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

COPY ./1schema.sql /docker-entrypoint-initdb.d

COPY ./2popularx.sql /docker-entrypoint-initdb.d

COPY ./3popularx_flow.sql /docker-entrypoint-initdb.d

COPY ./4popularx_job.sql /docker-entrypoint-initdb.d

COPY ./5popularx_mp.sql /docker-entrypoint-initdb.d

COPY ./6popularx_config.sql /docker-entrypoint-initdb.d

COPY ./7popularx_pay.sql /docker-entrypoint-initdb.d

COPY ./8popularx_codegen.sql /docker-entrypoint-initdb.d

COPY ./99popularx_bi.sql /docker-entrypoint-initdb.d

COPY ./999popularx_app.sql /docker-entrypoint-initdb.d
