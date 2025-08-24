# Define a imagem base
FROM maven:3.8.5-openjdk-17 as build
# Define o diretório de trabalho criando essa pasta app
WORKDIR /app
# Copia o arquivo JAR da aplicação eu renomei ele para eurekaapp.jar
COPY . .
RUN mvn clean package -DskipTests


# Define a imagem base
FROM openjdk:17
# Define o diretório de trabalho criando essa pasta app
WORKDIR /app
# Copia o arquivo JAR da aplicação eu renomei ele para eurekaapp.jar
COPY --from=build  ./app/target/*.jar ./app.jar

#Variaveis de ambiente
ARG EUREKA_SERVER=localhost
ARG KEYCLOAK_SERVER=localhost
ARG KEYCLOAK_PORT=8081
# execulta a plicação
ENTRYPOINT java -jar -Dspring.profiles.active=production app.jar