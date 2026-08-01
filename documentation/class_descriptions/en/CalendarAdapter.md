# CalendarAdapter

## 1. General Information
* **Class Name:** CalendarAdapter
* **Type:** RecyclerView Adapter
* **Purpose:** Takes a list of moon data for a month and turns it into individual "cards" or "cells" for the calendar grid.
* **Interactions:** `MoonPhaseDay`, `MoonView`, `CalendarFragment`.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| days | List<MoonPhaseDay> | The data to be displayed | onBindViewHolder, getItemCount |

## 3. Classroom Methods
* **onCreateViewHolder(ViewGroup parent, int viewType)**
    * **Type:** Public
    * **Logic:** Creates a new visual cell from the `item_calendar_day` layout file.
* **onBindViewHolder(CalendarViewHolder holder, int position)**
    * **Type:** Public
    * **Logic:** Fills a cell with data. If the day is valid, it shows the day number and sets the phase in the `MoonView`. If it's a "padding" day, it leaves the cell empty.
* **getItemCount()**
    * **Type:** Public
    * **Logic:** Tells the list how many total squares (including empty ones) to draw.

## 4. Lifecycle
(Managed by the RecyclerView)

## 5. Interface Interaction
* **TextView (tvDayNumber):** Shows 1, 2, 3, etc.
* **MoonView (moonViewSmall):** Shows a tiny version of the moon phase.

## 6. Interaction with other components
* **MoonPhaseDay:** Extracts date and phase information for each cell.

## 7. General logic of the class
It's a "Data Translator". It takes a long list of information and translates it into a format that the screen can understand and display as a grid of squares.
* **Use case:** Showing "15" and a full moon image in the middle of the calendar.

## 8. Simplified explanation
Think of `CalendarAdapter` as a **factory worker** on an assembly line. Each blank square of the calendar comes to them, and they "stamp" it with the correct day number and moon picture according to the list they were given.
