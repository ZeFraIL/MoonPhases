# CalendarFragment

## 1. General Information
* **Class Name:** CalendarFragment
* **Type:** Fragment
* **Purpose:** Displays a monthly calendar showing the moon phase for each day. It allows users to browse different months.
* **Interactions:** `MoonViewModel`, `CalendarAdapter`, `RecyclerView`.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| viewModel | MoonViewModel | Access to lunar data | onViewCreated, updateCalendar |
| tvMonthYear | TextView | Header showing current month/year | onCreateView, updateCalendar |
| rvCalendar | RecyclerView | Grid showing calendar days | onCreateView |
| adapter | CalendarAdapter | Manages the list of days for the grid | onCreateView, observation |
| currentCalendar | Calendar | Tracks which month is currently being viewed | onCreateView, updateCalendar |

## 3. Classroom Methods
* **onCreateView(LayoutInflater inflater, ...)**
    * **Type:** Public
    * **Logic:** Inflates the layout, sets up the grid (7 columns for days of the week), and handles month navigation buttons.
* **updateCalendar()**
    * **Type:** Private
    * **Logic:** Updates the header text and tells the `MoonViewModel` to load data for the selected month.
* **padDays(List<MoonPhaseDay> days)**
    * **Type:** Private
    * **Logic:** Adds empty spaces (nulls) to the start of the list so that the 1st of the month aligns with the correct day of the week (e.g., if the 1st is a Wednesday).

## 4. Lifecycle
* **onCreateView:** Layout setup.
* **onViewCreated:** Connects to data and triggers first load.

## 5. Interface Interaction
* **RecyclerView (rvCalendar):** Displays the 7-column grid.
* **ImageButtons (btnPrev, btnNext):** Change the current month.
* **GridLayoutManager:** Ensures the calendar looks like a table.

## 6. Interaction with other components
* **MoonViewModel:** Fetches data for the specific year and month.
* **Calendar (Java Utility):** Used for date math.

## 7. General logic of the class
It's a "Monthly Planner". It organizes moon data into a grid so you can see the whole cycle from start to finish at a glance.
* **Use case:** Checking when the next full moon will be this month.

## 8. Simplified explanation
Think of `CalendarFragment` as a **wall calendar**. You can flip the pages to see different months, and each day has a little picture of what the moon looks like on that date.
