# MoonViewModel

## 1. General Information
* **Class Name:** MoonViewModel
* **Type:** ViewModel (Android Architecture Component)
* **Purpose:** Acts as a bridge between the data layer (Database/Calculator) and the UI (Fragments). It handles background tasks and ensures data survives screen rotations.
* **Interactions:** Interacts with `MoonDatabaseManager`, `MoonCalculator`, and all UI fragments.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| dbManager | MoonDatabaseManager | Access to local storage | Constructor, load methods |
| executorService | ExecutorService | Runs tasks on a background thread | load methods |
| todayPhase | MutableLiveData | Holds today's moon data for UI observation | getTodayPhase, loadTodayData |
| monthData | MutableLiveData | Holds moon data for a whole month | getMonthData, loadMonthData |
| notesList | MutableLiveData | Holds the list of user notes | getNotesList, loadAllNotes |

## 3. Classroom Methods
* **loadTodayData()**
    * **Type:** Public
    * **Logic:** Checks the DB for today's moon data. If missing, calls `MoonCalculator` to create it, saves it, and posts it to the UI.
    * **When called:** When `TodayFragment` starts.
* **loadMonthData(int year, int month)**
    * **Type:** Public
    * **Logic:** Calculates and fetches data for every day in a specific month to populate the calendar.
* **saveNote(String text, int dateId, String photoPath)**
    * **Type:** Public
    * **Logic:** Saves a new note in the background and refreshes the notes list.

## 4. Lifecycle
* **Cleared:** Closes resources when the ViewModel is no longer needed.

## 5. Interface Interaction
* **LiveData:** Fragments "observe" these variables to get updates without needing to ask repeatedly.

## 6. Interaction with other components
* **MoonDatabaseManager:** All data persistence goes through this.
* **MoonCalculator:** Used for generating new moon data.

## 7. General logic of the class
It's the "Brain" of the app. It decides where to get data from (DB or Calculator) and performs heavy work in the background so the app doesn't freeze.
* **Use case:** Providing the list of notes to the UI while the user is typing.

## 8. Simplified explanation
Think of `MoonViewModel` as a **waiter in a restaurant**. The UI (you) asks for data (food). The waiter goes to the kitchen (DB/Calculator), prepares the plate, and brings it back to your table. You don't have to worry about how the food is cooked.
