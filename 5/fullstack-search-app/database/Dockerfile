FROM mcr.microsoft.com/mssql/server:2022-latest

USER root
RUN apt-get update && apt-get install -y curl curl ca-certificates

RUN mkdir -p /app && \
    chmod 777 /app

COPY init.sql /app/init.sql

ENV ACCEPT_EULA=Y
ENV MSSQL_SA_PASSWORD=P@ssw0rd123

USER mssql

EXPOSE 1433
