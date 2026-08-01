# MoonDatabaseHelper

## 1. General Information
* **Class Name:** MoonDatabaseHelper
* **Type:** SQLiteOpenHelper
* **Purpose:** Manages the creation and versioning of the app's local SQLite database. It defines the tables where moon data and user notes are stored.
* **Interactions:** Used by `MoonDatabaseManager` to access the database.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| DATABASE_NAME | String | Filename of the database | Constructor |
| DATABASE_VERSION | int | Version number for upgrades | Constructor |
| TABLE_PHASES | String | Name of the table for moon data | onCreate, Manager |
| TABLE_NOTES | String | Name of the table for user notes | onCreate, Manager |
| COLUMN_ID | String | Column name for primary keys | Table definitions |

## 3. Classroom Methods
* **onCreate(SQLiteDatabase db)**
    * **Type:** Public
    * **Return:** void
    * **Parameters:** `SQLiteDatabase db`
    * **Logic:** Executes SQL commands to create the `moon_phase_days` and `observation_notes` tables with their respective columns and constraints.
    * **When called:** When the database is created for the first time.
* **onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)**
    * **Type:** Public
    * **Return:** void
    * **Parameters:** `db`, `oldVersion`, `newVersion`
    * **Logic:** Handles changes to the database structure when the app is updated. For example, it adds the `photo_path` column if moving from version 1 to 2.
    * **When called:** When the database version increases.

## 4. Lifecycle
* **onCreate:** Creates the tables.
* **onUpgrade:** Updates the tables.

## 5. Interface Interaction
(None - this is a background component)

## 6. Interaction with other components
* **SQLiteDatabase:** Provides the API to execute SQL.
* **MoonDatabaseManager:** The primary user of this helper.

## 7. General logic of the class
It's the "Architect" of the database. It knows how the "house" (database) should be built and how to add new "rooms" (columns) if the plan changes later.
* **Use case:** Setting up the database when the user installs the app for the first time.

## 8. Simplified explanation
Think of `MoonDatabaseHelper` as a **blueprint for a filing cabinet**. It decides how many drawers (tables) there are and what labels (columns) are on the folders inside.
