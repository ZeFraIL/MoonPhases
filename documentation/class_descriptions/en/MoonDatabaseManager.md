# MoonDatabaseManager

## 1. General Information
* **Class Name:** MoonDatabaseManager
* **Type:** Data Manager (DAO Pattern)
* **Purpose:** Provides a high-level API for the rest of the app to interact with the database. It handles opening/closing the DB and performing CRUD (Create, Read, Update, Delete) operations.
* **Interactions:** Uses `MoonDatabaseHelper` for DB access. Used by `MoonViewModel`.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| dbHelper | MoonDatabaseHelper | Tool to manage DB creation | Constructor |
| database | SQLiteDatabase | The actual database connection | open, close, queries |

## 3. Classroom Methods
* **open() / close()**
    * **Type:** Public
    * **Logic:** Opens or closes the connection to the SQLite database.
* **addOrUpdateMoonPhase(MoonPhaseDay day)**
    * **Type:** Public
    * **Logic:** Saves moon data to the DB. If data for that date already exists, it replaces it.
* **getMoonPhaseByDate(String date)**
    * **Type:** Public
    * **Logic:** Finds moon data for a specific day in the DB.
* **addNote(ObservationNote note)**
    * **Type:** Public
    * **Logic:** Inserts a new user observation into the database.
* **cursorToMoonPhaseDay(Cursor cursor)**
    * **Type:** Private
    * **Logic:** Helper that converts a row from the database (Cursor) into a Java object.

## 4. Lifecycle
(Managed by its owner, usually the ViewModel)

## 5. Interface Interaction
(None)

## 6. Interaction with other components
* **MoonPhaseDay / ObservationNote:** Converts these objects to/from database rows.
* **MoonDatabaseHelper:** Uses it to get a writable/readable database.

## 7. General logic of the class
It's the "Librarian". If you want to save a book (data) or find one, you talk to the Librarian. They know exactly where everything is stored and how to handle the folders.
* **Use case:** Fetching all notes to show them in a list.

## 8. Simplified explanation
Think of `MoonDatabaseManager` as a **personal assistant** for the filing cabinet. You don't have to know how the cabinet works; you just tell the assistant "Save this note" or "Find me the moon for Tuesday," and they do it for you.
