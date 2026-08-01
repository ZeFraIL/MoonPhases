# ObservationNote

## 1. General Information
* **Class Name:** ObservationNote
* **Type:** Data Model (POJO)
* **Purpose:** Represents a personal note or observation made by the user about the moon on a specific date.
* **Interactions:** Used by `MoonViewModel` and `NotesAdapter` to manage and display user notes.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| id | int | Unique database identifier | Getters/Setters, DB |
| dateId | int | ID linking this note to a specific MoonPhaseDay | Getters/Setters, DB |
| noteText | String | The content of the user's note | Getters/Setters, DB, UI |
| createdAt | long | Timestamp when the note was created | Getters/Setters, DB, UI |
| photoPath | String | File path to an attached moon photo | Getters/Setters, DB, UI |

## 3. Classroom Methods
* **Constructors**
    * **Type:** Public
    * **Logic:** Initializes a new note object with provided data.
* **Getters and Setters**
    * **Type:** Public
    * **Logic:** Provide access to private fields.

## 4. Lifecycle
(Not applicable)

## 5. Interface Interaction
(None directly - data is displayed in `NotesAdapter`)

## 6. Interaction with other components
* **SQLite Database:** Stored in the `observation_notes` table.
* **Camera/Files:** Stores the path to images taken by the user.

## 7. General logic of the class
It's a "Sticky Note" for your moon observations. It links your thoughts and photos to a specific moment in time.
* **Use case:** Storing the text "The moon looks very bright tonight!" and a photo you took.

## 8. Simplified explanation
Think of `ObservationNote` as a **journal entry**. Each entry has a date, some text, and maybe a photo taped to the page. This class is the digital version of that journal page.
