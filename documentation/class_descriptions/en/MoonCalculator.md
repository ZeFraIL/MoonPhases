# MoonCalculator

## 1. General Information
* **Class Name:** MoonCalculator
* **Type:** Utility Class
* **Purpose:** Performs astronomical calculations to determine the moon's phase, illumination, and age for any given date.
* **Interactions:** Used by `MoonViewModel` to generate data when it's not found in the database.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| REF_NEW_MOON_MILLIS | long | A known reference point (Jan 6, 2000) | calculate |
| LUNAR_MONTH_DAYS | double | Average length of a lunar cycle (29.53 days) | calculate |
| DAY_IN_MILLIS | long | Constant for time conversion | calculate |

## 3. Classroom Methods
* **calculate(Calendar calendar)**
    * **Type:** Public Static
    * **Return:** MoonPhaseDay
    * **Parameters:** `Calendar calendar`
    * **Logic:** Calculates the time difference between the requested date and a known "New Moon". It then uses a cosine function to find the illumination and determines the phase name.
    * **When called:** When the app needs data for a day that hasn't been calculated yet.
* **getPhaseName(double ageDays)**
    * **Type:** Private Static
    * **Logic:** Maps the age of the moon (in days) to a human-readable name like "Full Moon" or "Waning Gibbous".

## 4. Lifecycle
(Not applicable - stateless utility)

## 5. Interface Interaction
(None)

## 6. Interaction with other components
* **MoonPhaseDay:** Returns a populated instance of this class.
* **Calendar:** Uses the standard Java calendar to get date and time.

## 7. General logic of the class
It's a "Math Expert". It uses astronomy formulas to turn a calendar date into moon information. It knows the moon's cycle and can predict its appearance.
* **Use case:** Calculating what the moon will look like on your birthday next year.

## 8. Simplified explanation
Think of `MoonCalculator` as a **mathematical clock**. Since we know when one "New Moon" happened, we can count forward or backward in cycles of 29.5 days to find out what the moon is doing at any other time.
