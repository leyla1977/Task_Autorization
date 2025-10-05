# Базовый образ
FROM openjdk:17-jdk-alpine

# Рабочая директория внутри контейнера
WORKDIR /app

# Копируем jar-файл в контейнер
ADD target/*.jar app.jar

# Открываем порт приложения
EXPOSE 8080

# Команда запуска
ENTRYPOINT ["java", "-jar", "app.jar"]