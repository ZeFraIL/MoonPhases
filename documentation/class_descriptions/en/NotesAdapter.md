# NotesAdapter

## 1. General Information
* **Class Name:** NotesAdapter
* **Type:** RecyclerView Adapter
* **Purpose:** Converts the list of user observations into visual list items, including text, dates, and photos.
* **Interactions:** `ObservationNote`, `NotesFragment`.

## 2. Variables
| Name | Type | Purpose | Where used |
|---|---|---|---|
| notes | List<ObservationNote> | The list of user notes | onBindViewHolder, getItemCount |
| listener | OnNoteInteractionListener | Handles clicks (like Delete) | onBindViewHolder |
| sdf | SimpleDateFormat | Formats the timestamp into a readable date | onBindViewHolder |

## 3. Classroom Methods
* **onCreateViewHolder(ViewGroup parent, int viewType)**
    * **Type:** Public
    * **Logic:** Creates a new list item view from the `item_note` layout.
* **onBindViewHolder(NoteViewHolder holder, int position)**
    * **Type:** Public
    * **Logic:** Fills the item with the note's text and formatted date. If a photo exists at the stored path, it loads and displays it in an `ImageView`. It also sets up the delete button click.
* **getItemCount()**
    * **Type:** Public
    * **Logic:** Returns the number of notes in the list.

## 4. Lifecycle
(Managed by RecyclerView)

## 5. Interface Interaction
* **TextViews (tvNoteDate, tvNoteText):** Display the content.
* **ImageView (ivPhoto):** Displays the attached moon picture.
* **ImageButton (btnDelete):** Allows the user to remove the note.

## 6. Interaction with other components
* **ObservationNote:** The source of data for each list item.
* **BitmapFactory:** Used to load image files from the phone's storage.

## 7. General logic of the class
It's a "List Builder". It takes each journal entry and decides how to arrange the text and photo inside a box so it looks good in the scrolling list.
* **Use case:** Displaying a note with the text "Beautiful crescent!" alongside the photo you took.

## 8. Simplified explanation
Think of `NotesAdapter` as a **scrapbooker**. They take your raw notes and photos and carefully paste them into identical boxes, then stack those boxes one on top of another to make a long, neat column.
