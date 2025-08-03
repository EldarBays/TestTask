# --- Этап 1: Сборка проекта ---
# Используем образ с Maven и JDK для сборки нашего jar-файла
FROM maven:3.8.5-openjdk-17 AS build

# Устанавливаем рабочую директорию внутри контейнера
WORKDIR /app

# Копируем pom.xml для загрузки зависимостей
COPY pom.xml .
RUN mvn dependency:go-offline

# Копируем остальной исходный код и собираем проект
COPY src ./src
RUN mvn package -DskipTests

# --- Этап 2: Создание финального образа ---
# Используем минимальный образ только с Java Runtime Environment
FROM eclipse-temurin:17-jre-alpine

# Устанавливаем рабочую директорию
WORKDIR /app

# Копируем только скомпилированный jar-файл из этапа сборки
COPY --from=build /app/target/*.jar app.jar

# Указываем порт, который будет слушать наше приложение
EXPOSE 8080

# Команда для запуска приложения при старте контейнера
ENTRYPOINT ["java", "-jar", "app.jar"]