# Alarm-app

An interactive Alarm app that forces the user to solve a puzzle to stop the alram.

## The Problem
This project stems from my issues with over sleeping and snoozing my alarms. 
I hope building an interactive alarm will help me actually wake up from my alarms.

## How It Works

1. set alarm clock
2. checks to see if it is time for the alarm to sound
3. prompts for puzzle generation
4. starts the alarm loop
5. starts the Alarm screen
6. User solves the puzzle
7. checks to see if the puzzle was solved correctly
8. turns off the alarm

<img width="1999" height="1438" alt="image" src="https://github.com/user-attachments/assets/56314e66-13f0-4014-9f3f-f0a305ee0711" />



## Tech Stack

- **Languages** : java
- **Libraries:** Java standard libraries (java.util.Random, java.util.Calendar, java.text.SimpleDateFormat) and Codename One UI and Media APIs.
- **Framework:** Codename One
- *External tools:** Apache Maven
  
## Demo
https://www.youtube.com/watch?v=zHn9Hj4_tY0

## Setup

**Requirements**
- Java JDK
- Git
- Maven (or the included Maven wrapper)

Clone the repository:
```
git clone <https://github.com/akizmic/Alarm-app.git>
cd Alarm-app
```
Build and launch the application in the Codename One simulator:
```
./run.sh simulator
```

https://github.com/user-attachments/assets/588b49e4-e1bc-4d5a-8783-de43970c483b

## Usage
**Launch the application:**

```bash
./run.sh simulator
```
**Once the application launches:**

1. View the current time on the Home Screen.

2. Select your desired alarm time.

3. Press Activate Alarm.

4. Wait for the scheduled alarm.

5. Solve the generated math puzzle to stop the alarm.

6. Return to the home screen and configure another alarm.

## Roadmap

- [x] **MVP** - Alarm loop 
          - Alarm puzzle
          - Alarm time checker

 **Planned V2** 
- [ ]  Additional puzzles
- [ ]  Fitbit Alarm Integration
- [x]   Gradual volume increase
<img width="638" height="642" alt="image" src="https://github.com/user-attachments/assets/9ad696e7-92e0-4fb1-9788-22b2ccd056c1" />


## Author

Aaron Liu , [GitHub Profile Link](https://github.com/akizmic)
