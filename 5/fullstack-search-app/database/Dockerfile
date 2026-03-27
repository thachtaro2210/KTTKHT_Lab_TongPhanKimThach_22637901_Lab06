FROM mcr.microsoft.com/mssql/server:2022-latest

ENV ACCEPT_EULA=Y
ENV MSSQL_SA_PASSWORD=P@ssw0rd123

COPY init.sql /docker-entrypoint-initdb.d/01-init.sql

EXPOSE 1433
