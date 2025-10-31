# Storybook

Storybook is an Android application that uses the Gemma 2B model through MediaPipe to generate a short story based on a word the user provides.

## Prerequisites

- Android Studio Meerkat or later
- An Android device or emulator with API level 24 or higher

## Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com/your-username/storybook.git
   ```
2. **Download the Gemma model:**
   - Download the Gemma 2B model from the official source. The required model file is `gemma-3n-e4b-it-int4.task`.
3. **Place the model in the `assets` folder:**
   - Create an `assets` folder in `app/src/main/`.
   - Place the downloaded `gemma-3n-e4b-it-int4.task` file inside the `assets` folder.
4. **Open the project in Android Studio:**
   - Open Android Studio and select "Open an existing project."
   - Navigate to the cloned repository and open it.
5. **Sync Gradle:**
   - Let Android Studio sync the Gradle files.

## Running the app

1. **Connect your Android device or start an emulator.**
2. **Click the "Run" button in Android Studio.**

## Project Name

When running the code, you should name the Android project "Storybook".
