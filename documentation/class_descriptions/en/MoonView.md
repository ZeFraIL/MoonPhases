# MoonView

## 1. General Information
* **Class Name:** MoonView
* **Type:** Custom View
* **Purpose:** A specialized component that draws a realistic representation of the moon's current phase on the screen.
* **Interactions:** Used by `TodayFragment` and `CalendarAdapter` to show the moon's appearance.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| moonPaint | Paint | Styling for the lit part of the moon (white) | onDraw, init |
| shadowPaint | Paint | Styling for the dark part of the moon (shadow) | onDraw, init |
| phase | float | The current phase (0.0 to 1.0) where 0.5 is full | setPhase, onDraw |
| oval | RectF | Bounds of the moon circle | onDraw |
| phaseOval | RectF | Bounds for the terminator ellipse (shadow/light curve) | onDraw |

## 3. Classroom Methods
* **init(Context context)**
    * **Type:** Private
    * **Return:** void
    * **Parameters:** `Context context`
    * **Logic:** Configures the colors and styles for drawing the moon and its shadow.
    * **When called:** When the view is created.
* **setPhase(float phase)**
    * **Type:** Public
    * **Return:** void
    * **Parameters:** `float phase`
    * **Logic:** Updates the `phase` variable and calls `invalidate()` to trigger a redraw.
    * **When called:** By activities or fragments to update the moon's look.
* **onDraw(Canvas canvas)**
    * **Type:** Protected
    * **Return:** void
    * **Parameters:** `Canvas canvas`
    * **Logic:** Uses math (cosines and ellipses) to draw the exact shape of the moon based on the phase. It draws a base shadow and then overlays the lit part.
    * **When called:** Whenever the view needs to be updated on screen.

## 4. Lifecycle
* **onDraw:** The primary place where drawing happens.

## 5. Interface Interaction
* **Canvas:** The "paper" where the moon is drawn.
* **Paint:** The "brushes" used for colors.

## 6. Interaction with other components
* **R.color:** Retrieves `moon_white` and `moon_shadow` colors.

## 7. General logic of the class
It's a digital artist. You tell it "The moon is 25% full," and it calculates exactly how the curve of the shadow should look and draws it using geometry.
* **Use case:** Displaying a small moon icon in the calendar or a large one on the home screen.

## 8. Simplified explanation
Think of `MoonView` as a **stencil and a brush**. It knows how to cut out a circle and how to paint a curved shadow over it so it looks like a real moon in the sky.
