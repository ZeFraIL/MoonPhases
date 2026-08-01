# SplashActivity

## 1. General Information
* **Class Name:** SplashActivity
* **Type:** Activity
* **Purpose:** Displays an introductory animation when the app starts. It shows a moon changing phases rapidly to provide a visual treat before entering the main app.
* **Interactions:** Uses `MoonView` for the animation and starts `MainActivity` when finished.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| (Local only) animator | ValueAnimator | Controls the timing and progress of the moon animation | onCreate |

## 3. Classroom Methods
* **onCreate(Bundle savedInstanceState)**
    * **Type:** Protected
    * **Return:** void
    * **Parameters:** `Bundle savedInstanceState`
    * **Logic:** Sets up a `ValueAnimator` from 0 to 1 over 2.5 seconds. Each update, it changes the phase of `MoonView`. When the animation ends, it launches `MainActivity`.
    * **When called:** At app startup.
    * **Features/Mistakes:** `finish()` is called to ensure the user cannot go back to the splash screen from the main app.

## 4. Lifecycle
* **onCreate:** Initializes and starts the animation.

## 5. Interface Interaction
* **findViewById(R.id.moonView):** Finds the custom moon view to animate it.
* **ValueAnimator.addUpdateListener:** Updates the moon phase on every frame of the animation.

## 6. Interaction with other components
* **MainActivity:** Starts this activity using an `Intent`.
* **MoonView:** Directly updates its `phase` property.

## 7. General logic of the class
It's a "Wait-and-Show" screen. It runs a 2.5-second animation of the moon and then immediately moves to the main part of the app.
* **Use case:** User opens the app and sees a beautiful animated moon while the app prepares itself.

## 8. Simplified explanation
Think of `SplashActivity` as a **movie trailer** or the **intro sequence** of a game. It looks cool and tells you what the app is about before you actually start using it.
