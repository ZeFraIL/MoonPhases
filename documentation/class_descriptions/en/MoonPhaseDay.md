# MoonPhaseDay

## 1. General Information
* **Class Name:** MoonPhaseDay
* **Type:** Data Model (POJO)
* **Purpose:** Represents the data for a single day regarding the moon's status, such as its phase, age, and illumination level.
* **Interactions:** Used by `MoonCalculator` to store results, `MoonDatabaseManager` for storage, and UI adapters for display.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| id | int | Unique database identifier | Getters/Setters, DB |
| date | String | The date in YYYY-MM-DD format | Getters/Setters, DB, UI |
| phaseName | String | Name of the phase (e.g., Full Moon) | Getters/Setters, DB, UI |
| illuminationPercent | double | How much of the moon is lit (0-100) | Getters/Setters, DB, UI |
| moonAgeDays | double | Days passed since New Moon | Getters/Setters, DB, MoonView |
| moonriseTime | String | Time the moon rises | Getters/Setters, DB |
| moonsetTime | String | Time the moon sets | Getters/Setters, DB |
| isFavorite | boolean | Whether the user marked this day | Getters/Setters, DB |

## 3. Classroom Methods
* **Getters and Setters (e.g., getDate, setDate)**
    * **Type:** Public
    * **Return:** Various
    * **Parameters:** Various
    * **Logic:** Standard methods to retrieve or update the private variables of the object.
    * **When called:** Whenever data needs to be read or modified.

## 4. Lifecycle
(Not applicable for data models)

## 5. Interface Interaction
(None directly - used to populate UI components)

## 6. Interaction with other components
* **SQLite Database:** Mapped to columns in the `moon_phase_days` table.
* **MoonCalculator:** Created as a result of lunar calculations.

## 7. General logic of the class
It's a digital container. It doesn't "do" much on its own, but it holds all the important information about the moon for a specific day so other parts of the app can use it easily.
* **Use case:** Carrying moon data from the database to the screen.

## 8. Simplified explanation
Think of `MoonPhaseDay` as a **library card** for a specific date. It has all the "specs" of the moon for that day written on it, so you don't have to recalculate them every time you look at the card.
