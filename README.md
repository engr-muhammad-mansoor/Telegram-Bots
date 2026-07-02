# Telegram Bot - Spring Boot Application

A simple Telegram bot implementation using Spring Boot and the Telegram Bots Java library. This bot echoes back messages sent by users, demonstrating the basic setup and functionality of a Telegram bot in a Java/Spring Boot environment.

## 📋 Table of Contents

- [Features](#features)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Setup Instructions](#setup-instructions)
- [Configuration](#configuration)
- [Running the Application](#running-the-application)
- [Project Structure](#project-structure)
- [How It Works](#how-it-works)
- [Future Enhancements](#future-enhancements)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

- **Telegram Bot Integration**: Connects to Telegram using the official Telegram Bot API
- **Echo Bot**: Responds to user messages by echoing them back
- **Spring Boot Framework**: Built on Spring Boot 3.2.3 for easy development and deployment
- **Long Polling**: Uses Telegram's long polling mechanism to receive updates

## 🛠 Technologies Used

- **Java 21**: Modern Java with latest features
- **Spring Boot 3.2.3**: Enterprise-grade Java framework
- **Telegram Bots Java Library 6.9.7.1**: Official Java library for Telegram Bot API
- **Maven**: Dependency management and build tool

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 21** or higher ([Download Java](https://www.oracle.com/java/technologies/downloads/))
- **Maven 3.6+** ([Download Maven](https://maven.apache.org/download.cgi))
- **Git** (optional, for version control)
- **Telegram Bot Token**: You'll need to create a bot via [@BotFather](https://t.me/BotFather) on Telegram

## 🚀 Setup Instructions

### 1. Create a Telegram Bot

1. Open Telegram and search for [@BotFather](https://t.me/BotFather)
2. Send `/newbot` command
3. Follow the instructions to set a name and username for your bot
4. Copy the bot token provided by BotFather (you'll need this for configuration)

### 2. Clone the Repository

```bash
git clone https://github.com/engr-muhammad-mansoor/Telegram-Bots.git
cd Telegram-Bots
```

### 3. Configure Bot Credentials

Edit `src/main/java/project/telegrambots/MyAmazingBot.java` and replace the placeholder values:

```java
@Override
public String getBotUsername() {
    return "YOUR_BOT_USERNAME"; // Replace with your bot's username
}

@Override
public String getBotToken() {
    return "YOUR_BOT_TOKEN"; // Replace with your bot token from BotFather
}
```

**⚠️ Security Note**: For production applications, consider using environment variables or `application.properties` instead of hardcoding credentials.

### 4. Build the Project

```bash
mvn clean install
```

## ⚙️ Configuration

### Using Environment Variables (Recommended)

You can modify the code to read from environment variables:

```java
@Override
public String getBotToken() {
    return System.getenv("TELEGRAM_BOT_TOKEN");
}
```

### Using Application Properties

Alternatively, you can use `application.properties`:

```properties
telegram.bot.token=YOUR_BOT_TOKEN
telegram.bot.username=YOUR_BOT_USERNAME
```

Then read these values in your bot class using `@Value` annotation.

## ▶️ Running the Application

### Using Maven

```bash
mvn spring-boot:run
```

### Using Java Directly

After building the project:

```bash
java -jar target/Telegram-Bots-0.0.1-SNAPSHOT.jar
```

### Using the Maven Wrapper

```bash
# Windows
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

Once the application starts, your bot will be active and ready to receive messages on Telegram!

## 📁 Project Structure

```
Telegram-Bots/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── project/
│   │   │       └── telegrambots/
│   │   │           ├── TelegramBotsApplication.java  # Main Spring Boot application
│   │   │           └── MyAmazingBot.java              # Bot implementation
│   │   └── resources/
│   │       └── application.properties                 # Application configuration
│   └── test/
│       └── java/
│           └── project/
│               └── telegrambots/
│                   └── TelegramBotsApplicationTests.java
├── pom.xml                                           # Maven dependencies
├── .gitignore                                        # Git ignore rules
└── README.md                                         # This file
```

## 🔧 How It Works

1. **Bot Registration**: The application registers the bot with Telegram's API when it starts
2. **Long Polling**: The bot uses long polling to continuously check for new messages
3. **Message Processing**: When a user sends a text message, the `onUpdateReceived` method is triggered
4. **Response**: The bot echoes back the received message to the user

### Key Components

- **MyAmazingBot**: Extends `TelegramLongPollingBot` and implements the bot's logic
- **TelegramBotsApplication**: Spring Boot main class that initializes the application and registers the bot
- **TelegramBotsApi**: Manages the connection to Telegram's servers

## 🎯 Future Enhancements

Potential improvements for this project:

- [ ] Add command handlers (e.g., `/start`, `/help`)
- [ ] Implement inline keyboards and buttons
- [ ] Add support for file uploads/downloads
- [ ] Integrate with external APIs
- [ ] Add database support for user data
- [ ] Implement webhook support instead of long polling
- [ ] Add logging and error handling
- [ ] Create multiple bot instances
- [ ] Add unit and integration tests

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request. For major changes, please open an issue first to discuss what you would like to change.

## 📝 License

This project is open source and available under the MIT License.

## 👨‍💻 Author

Created as part of a portfolio project showcasing Spring Boot and Telegram Bot development.

## 📚 Additional Resources

- [Telegram Bot API Documentation](https://core.telegram.org/bots/api)
- [TelegramBots Java Library](https://github.com/rubenlagus/TelegramBots)
- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Java Documentation](https://docs.oracle.com/en/java/)

---

**Note**: Remember to keep your bot token secure and never commit it to version control!

