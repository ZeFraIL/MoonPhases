# TodayFragment

## 1. General Information
* **Class Name:** TodayFragment
* **Type:** Fragment
* **Purpose:** Displays the moon phase for the current day. It also allows the user to add notes and take photos of the moon.
* **Interactions:** `MoonViewModel`, `MoonView`, `MainActivity`.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| moonView | MoonView | The visual moon component | onCreateView, observation |
| tvPhaseName | TextView | Text showing phase name | onCreateView, observation |
| currentDay | MoonPhaseDay | Holds data for the day being displayed | observation, addNote |
| takePictureLauncher | ActivityResultLauncher | Handles opening the camera | onCreate, showAddNoteDialog |

## 3. Classroom Methods
* **onViewCreated(View view, Bundle savedInstanceState)**
    * **Type:** Public
    * **Logic:** Sets up the connection to the `MoonViewModel` and starts observing changes to today's moon data.
    * **When called:** After the fragment's view is created.
* **showAddNoteDialog(MoonViewModel viewModel)**
    * **Type:** Private
    * **Logic:** Shows a popup window (Dialog) where the user can type a note and click a button to take a photo.
    * **When called:** When the "Add Note" button is clicked.
* **createImageFile()**
    * **Type:** Private
    * **Logic:** Creates a temporary file on the phone's storage to save a moon photo.

## 4. Lifecycle
* **onCreate:** Initializes the camera launcher.
* **onCreateView:** Inflates the layout.
* **onViewCreated:** Starts loading data.

## 5. Interface Interaction
* **MaterialButton (btnAddNote):** Triggers the note dialog.
* **ImageButton (btnMainMenu):** Shows a popup menu for exiting.
* **PopupMenu:** Used for the main menu.

## 6. Interaction with other components
* **MoonViewModel:** Used to get today's data and save notes.
* **Intent (MediaStore):** Used to launch the camera app.
* **FileProvider:** Securely shares file access with the camera.

## 7. General logic of the class
It's the "Front Page" of the app. It shows you what the moon is doing right now and provides the main tools for interacting with the app.
* **Use case:** Checking if it's a full moon tonight and writing a note about it.

## 8. Simplified explanation
Think of `TodayFragment` as a **dashboard**. It has the biggest gauges (the moon image) and the most important buttons (Add Note) right where you can see them.
