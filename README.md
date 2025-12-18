<img width="1832" height="349" alt="image" src="https://github.com/user-attachments/assets/ae3e9584-8f1f-4e97-9836-e0fed5962c2a" /># AI News Summariser

AI News Summariser is a Java-based console application that allows users to input news articles and generate concise summaries. The application also supports viewing summary history and saving favourite summaries for later reference. It is designed to demonstrate clean software structure, object-oriented principles, and basic text processing logic.

---

## Features

- Add news articles with title and content
- Automatically generate summaries from article text
- View summary history
- Save summaries to favourites
- View favourite summaries
- Simple menu-driven console interface
- Clear separation of responsibilities using OOP principles

---

## Project Structure

```text
AI-News-Summariser/
│
├── src/
│   ├── MainApp.java
│   ├── NewsSource.java
│   ├── Summary.java
│   ├── AIProcessor.java
│   ├── HistoryManager.java
│   └── FavoritesManager.java
│
├── .gitignore
└── README.md
```

---

## How the Application Works

### MainApp
- Entry point of the application
- Displays the menu and handles user interaction
- Coordinates between all other components

### NewsSource
- Represents a news article
- Stores article ID, title, content, and date added

### Summary
- Holds the generated summary
- Stores key points, detailed summary text, and tags

### AIProcessor
- Processes article content
- Extracts key points
- Generates summaries
- Assigns informational tags based on keywords

### HistoryManager
- Stores all generated summaries
- Allows viewing and clearing summary history

### FavoritesManager
- Stores user-selected favourite summaries
- Allows viewing saved favourites

---

## How to Run the Project

### Requirements
- Java JDK 8 or higher
- Command Prompt / Terminal or IDE (IntelliJ IDEA, Eclipse, VS Code)

### Steps

1. Clone the repository:
   ```bash
   git clone https://github.com/imranpt/ai-news-summariser.git
Navigate to the project directory:

cd ai-news-summariser


Compile the project:

javac src/*.java


Run the application:

java src.MainApp
