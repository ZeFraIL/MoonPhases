package zeev.fraiman.moonphases.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class MoonDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "moon_phases.db";
    private static final int DATABASE_VERSION = 2;

    // Table names
    public static final String TABLE_PHASES = "moon_phase_days";
    public static final String TABLE_NOTES = "observation_notes";

    // Common columns
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_DATE = "date";

    // moon_phase_days columns
    public static final String COLUMN_PHASE_NAME = "phase_name";
    public static final String COLUMN_ILLUMINATION = "illumination_percent";
    public static final String COLUMN_MOON_AGE = "moon_age_days";
    public static final String COLUMN_MOONRISE = "moonrise_time";
    public static final String COLUMN_MOONSET = "moonset_time";
    public static final String COLUMN_IS_FAVORITE = "is_favorite";

    // observation_notes columns
    public static final String COLUMN_DATE_ID = "date_id";
    public static final String COLUMN_NOTE_TEXT = "note_text";
    public static final String COLUMN_CREATED_AT = "created_at";
    public static final String COLUMN_PHOTO_PATH = "photo_path";

    // Create table statements
    private static final String CREATE_TABLE_PHASES = "CREATE TABLE " + TABLE_PHASES + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_DATE + " TEXT UNIQUE, " +
            COLUMN_PHASE_NAME + " TEXT, " +
            COLUMN_ILLUMINATION + " REAL, " +
            COLUMN_MOON_AGE + " REAL, " +
            COLUMN_MOONRISE + " TEXT, " +
            COLUMN_MOONSET + " TEXT, " +
            COLUMN_IS_FAVORITE + " INTEGER DEFAULT 0);";

    private static final String CREATE_TABLE_NOTES = "CREATE TABLE " + TABLE_NOTES + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_DATE_ID + " INTEGER, " +
            COLUMN_NOTE_TEXT + " TEXT, " +
            COLUMN_CREATED_AT + " INTEGER, " +
            COLUMN_PHOTO_PATH + " TEXT, " +
            "FOREIGN KEY(" + COLUMN_DATE_ID + ") REFERENCES " + TABLE_PHASES + "(" + COLUMN_ID + "));";

    public MoonDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_PHASES);
        db.execSQL(CREATE_TABLE_NOTES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_NOTES + " ADD COLUMN " + COLUMN_PHOTO_PATH + " TEXT");
        }
    }
}
