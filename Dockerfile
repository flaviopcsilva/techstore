
# Imagem com Java 21 e Maven
FROM maven:3.9.9-eclipse-temurin-21 AS build

# Diretório de trabalho
WORKDIR /app

# Copia os arquivos de configuração do Maven
COPY pom.xml .

# Copia o código-fonte
COPY src ./src

# Compila e gera o arquivo JAR
RUN mvn clean package -DskipTests

# Imagem final com Java 21
FROM eclipse-temurin:21-jre

# Diretório de trabalho
WORKDIR /app

# Copia o JAR gerado na etapa de compilação
COPY --from=build /app/target/*.jar app.jar

# Porta utilizada pela aplicação
EXPOSE 8080

# Inicializa a API
ENTRYPOINT ["java", "-jar", "app.jar"]
