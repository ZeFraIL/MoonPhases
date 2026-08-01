# MainActivity

## 1. General Information
* **Class Name:** MainActivity
* **Type:** Activity
* **Purpose:** Serves as the main entry point and navigation hub of the application after the splash screen. It manages the switching between different app sections (Today, Calendar, and Notes) using a bottom navigation bar.
* **Interactions:** Manages `TodayFragment`, `CalendarFragment`, and `NotesFragment`. Interacts with `BottomNavigationView` for user navigation.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| (No class-level variables) | - | - | - |

## 3. Classroom Methods
* **onCreate(Bundle savedInstanceState)**
    * **Type:** Protected
    * **Return:** void
    * **Parameters:** `Bundle savedInstanceState` (Saved state of the activity)
    * **Logic:** Initializes the UI, sets up the bottom navigation listener, and handles fragment transactions to swap between "Today", "Calendar", and "Notes" screens.
    * **When called:** Automatically by the Android system when the activity is starting.
    * **Features/Mistakes:** Ensure the fragment container ID exists in the layout. Using `replace` ensures only one fragment is visible at a time.

## 4. Lifecycle
* **onCreate:** Sets the content view and initializes the default fragment (`TodayFragment`) if it's the first time the activity is created.

## 5. Interface Interaction
* **findViewById(R.id.bottom_navigation):** Finds the bottom navigation view in the layout.
* **setOnItemSelectedListener:** Listens for clicks on navigation items.
* **R.id.fragment_container:** The container where fragments are loaded.

## 6. Interaction with other components
* **Fragments:** Swaps between `TodayFragment`, `CalendarFragment`, and `NotesFragment`.
* **FragmentManager:** Used to perform fragment transactions.

## 7. General logic of the class
The class acts as a traffic controller. When you click a button at the bottom of the screen, it tells the "Fragment Manager" to take out the current screen and put in the one you requested.
* **Use case:** User wants to switch from viewing today's moon to checking the monthly calendar.

## 8. Simplified explanation
Think of `MainActivity` as the **frame of a picture book**. The bottom buttons are like tabs that let you flip to different pages (Today, Calendar, Notes). The frame stays the same, but the page inside it changes.
