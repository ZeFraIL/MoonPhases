package zeev.fraiman.moonphases.data;

public class ObservationNote {
    private int id;
    private int dateId;
    private String noteText;
    private long createdAt;
    private String photoPath;

    public ObservationNote() {}

    public ObservationNote(int dateId, String noteText, long createdAt, String photoPath) {
        this.dateId = dateId;
        this.noteText = noteText;
        this.createdAt = createdAt;
        this.photoPath = photoPath;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getDateId() { return dateId; }
    public void setDateId(int dateId) { this.dateId = dateId; }

    public String getNoteText() { return noteText; }
    public void setNoteText(String noteText) { this.noteText = noteText; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
}
