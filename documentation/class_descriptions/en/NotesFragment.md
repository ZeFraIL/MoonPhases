# NotesFragment

## 1. General Information
* **Class Name:** NotesFragment
* **Type:** Fragment
* **Purpose:** Displays a scrolling list of all notes and observations the user has saved.
* **Interactions:** `MoonViewModel`, `NotesAdapter`, `RecyclerView`.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| viewModel | MoonViewModel | Access to user notes | onViewCreated, interaction |
| adapter | NotesAdapter | Manages the list of notes | onCreateView, observation |
| tvEmpty | TextView | Message shown when there are no notes | onCreateView, observation |

## 3. Classroom Methods
* **onCreateView(LayoutInflater inflater, ...)**
    * **Type:** Public
    * **Logic:** Initializes the vertical list (RecyclerView) and sets up a "Delete" listener. When a delete button is clicked in the list, it tells the ViewModel to remove that note.
* **onViewCreated(View view, Bundle savedInstanceState)**
    * **Type:** Public
    * **Logic:** Connects to the `MoonViewModel` and observes the list of notes. If the list is empty, it shows a "No notes yet" message.

## 4. Lifecycle
* **onCreateView:** UI initialization.
* **onViewCreated:** Data loading.

## 5. Interface Interaction
* **RecyclerView (rvNotes):** Shows the vertical list of notes.
* **TextView (tvEmptyNotes):** A hint for the user when they haven't written anything yet.

## 6. Interaction with other components
* **MoonViewModel:** Fetches all notes from the database.
* **ObservationNote:** Each item in the list represents one note object.

## 7. General logic of the class
It's an "Observation Journal". It collects all your past thoughts and photos into one place so you can scroll through them.
* **Use case:** Looking back at the photo you took last month during the eclipse.

## 8. Simplified explanation
Think of `NotesFragment` as the **Table of Contents** or the **Archive** of your journal. It lists every entry you've ever made in order, so you can easily find and read them.
