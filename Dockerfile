# ─── STAGE 1: Build com Maven
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /app

# Copia os arquivos de dependência primeiro (cache mais eficiente)
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

RUN chmod +x mvnw && ./mvnw dependency:go-offline -B

# Copia o restante do código e compila
COPY src ./src
RUN ./mvnw clean package -DskipTests -B

# ─── STAGE 2: Imagem final
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]