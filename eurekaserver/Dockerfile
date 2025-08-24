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
# expoe na parta 8761
EXPOSE 8761
# execulta a plicação
ENTRYPOINT java -jar app.jar

# com a configuração feita usa o comando  'docker build --tag cursoms-eureka . ' no terminal para criar a imagem do projeto no docker