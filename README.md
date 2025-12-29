# Quiz App (Android – Kotlin)

A modern, multi-screen **Android Quiz Application** built using **Kotlin**, **XML**, and **Room Database**.  
The app provides a clean user flow from Home → Instructions → Quiz → Results, with persistent high-score storage.

---

## 📱 Features

- 🏠 Home screen with **Start Quiz** button  
- 📘 Instruction screen before quiz begins  
- ❓ One question per screen (MCQ format)  
- 🔀 Shuffled questions and options  
- ⏱️ Timer for each question  
- ✅ Instant answer validation  
- 🏁 Result screen with final score  
- 💾 **High score persistence using Room Database**  
- 🔁 Back to Home navigation  
- 🎨 Clean, professional UI using Material Design principles  

---

## 🧭 App Flow

```bash
Home Screen
↓
Instructions
↓
Quiz
↓
Result
↓
Back to Home
```


---

## 🛠 Tech Stack

- **Language:** Kotlin  
- **UI:** XML (Material Design 3)  
- **Database:** Room (SQLite abstraction)  
- **Architecture:** Activity-based (clean separation of concerns)  
- **Build System:** Gradle (Kotlin DSL)

---

## 🗂 Project Structure

```bash
com.example.quiz_app
│
├── HomeActivity.kt
├── InstructionActivity.kt
├── QuizActivity.kt
├── ResultActivity.kt
├── Question.kt
│
├── data/
│ ├── HighScoreEntity.kt
│ ├── HighScoreDao.kt
│ └── QuizDatabase.kt
│
res/
├── layout/
│ ├── activity_home.xml
│ ├── activity_instruction.xml
│ ├── activity_quiz.xml
│ └── activity_result.xml
│
├── values/
│ ├── themes.xml
│ └── styles.xml
│
└── anim/
└── fade_in.xml
```



---

## 🧠 Database (Room)

- Stores **high score locally**
- Uses:
  - `@Entity` → `HighScoreEntity`
  - `@Dao` → `HighScoreDao`
  - `RoomDatabase` → `QuizDatabase`
- Ensures data persistence across app restarts

---

## 🚀 How to Run

1. Clone the repository  
2. Open in **Android Studio**
3. Let Gradle sync complete
4. Run on emulator or physical device (API 23+)


