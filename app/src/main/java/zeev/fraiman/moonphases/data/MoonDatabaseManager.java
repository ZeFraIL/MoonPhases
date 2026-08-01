package zeev.fraiman.moonphases.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class MoonDatabaseManager {

    private final MoonDatabaseHelper dbHelper;
    private SQLiteDatabase database;

    public MoonDatabaseManager(Context context) {
        dbHelper = new MoonDatabaseHelper(context);
    }

    public void open() {
        database = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    public long addOrUpdateMoonPhase(MoonPhaseDay day) {
        ContentValues values = new ContentValues();
        values.put(MoonDatabaseHelper.COLUMN_DATE, day.getDate());
        values.put(MoonDatabaseHelper.COLUMN_PHASE_NAME, day.getPhaseName());
        values.put(MoonDatabaseHelper.COLUMN_ILLUMINATION, day.getIlluminationPercent());
        values.put(MoonDatabaseHelper.COLUMN_MOON_AGE, day.getMoonAgeDays());
        values.put(MoonDatabaseHelper.COLUMN_MOONRISE, day.getMoonriseTime());
        values.put(MoonDatabaseHelper.COLUMN_MOONSET, day.getMoonsetTime());
        values.put(MoonDatabaseHelper.COLUMN_IS_FAVORITE, day.isFavorite() ? 1 : 0);

        return database.insertWithOnConflict(MoonDatabaseHelper.TABLE_PHASES, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public MoonPhaseDay getMoonPhaseByDate(String date) {
        Cursor cursor = database.query(MoonDatabaseHelper.TABLE_PHASES, null,
                MoonDatabaseHelper.COLUMN_DATE + "=?", new String[]{date}, null, null, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                MoonPhaseDay day = cursorToMoonPhaseDay(cursor);
                cursor.close();
                return day;
            }
            cursor.close();
        }
        return null;
    }

    public List<MoonPhaseDay> getMoonPhasesForMonth(String yearMonth) {
        List<MoonPhaseDay> days = new ArrayList<>();
        Cursor cursor = database.query(MoonDatabaseHelper.TABLE_PHASES, null,
                MoonDatabaseHelper.COLUMN_DATE + " LIKE ?", new String[]{yearMonth + "%"}, null, null, MoonDatabaseHelper.COLUMN_DATE + " ASC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                days.add(cursorToMoonPhaseDay(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        return days;
    }

    public long addNote(ObservationNote note) {
        ContentValues values = new ContentValues();
        values.put(MoonDatabaseHelper.COLUMN_DATE_ID, note.getDateId());
        values.put(MoonDatabaseHelper.COLUMN_NOTE_TEXT, note.getNoteText());
        values.put(MoonDatabaseHelper.COLUMN_CREATED_AT, note.getCreatedAt());
        values.put(MoonDatabaseHelper.COLUMN_PHOTO_PATH, note.getPhotoPath());

        return database.insert(MoonDatabaseHelper.TABLE_NOTES, null, values);
    }

    public List<ObservationNote> getAllNotes() {
        List<ObservationNote> notes = new ArrayList<>();
        Cursor cursor = database.query(MoonDatabaseHelper.TABLE_NOTES, null, null, null, null, null, 
                MoonDatabaseHelper.COLUMN_CREATED_AT + " DESC");

        if (cursor != null && cursor.moveToFirst()) {
            do {
                notes.add(cursorToNote(cursor));
            } while (cursor.moveToNext());
            cursor.close();
        }
        return notes;
    }

    public void deleteNote(int noteId) {
        database.delete(MoonDatabaseHelper.TABLE_NOTES, 
                MoonDatabaseHelper.COLUMN_ID + "=?", new String[]{String.valueOf(noteId)});
    }

    public ObservationNote getNoteByDateId(int dateId) {
        Cursor cursor = database.query(MoonDatabaseHelper.TABLE_NOTES, null,
                MoonDatabaseHelper.COLUMN_DATE_ID + "=?", new String[]{String.valueOf(dateId)}, null, null, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                ObservationNote note = cursorToNote(cursor);
                cursor.close();
                return note;
            }
            cursor.close();
        }
        return null;
    }

    private MoonPhaseDay cursorToMoonPhaseDay(Cursor cursor) {
        MoonPhaseDay day = new MoonPhaseDay();
        day.setId(cursor.getInt(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_ID)));
        day.setDate(cursor.getString(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_DATE)));
        day.setPhaseName(cursor.getString(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_PHASE_NAME)));
        day.setIlluminationPercent(cursor.getDouble(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_ILLUMINATION)));
        day.setMoonAgeDays(cursor.getDouble(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_MOON_AGE)));
        day.setMoonriseTime(cursor.getString(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_MOONRISE)));
        day.setMoonsetTime(cursor.getString(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_MOONSET)));
        day.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_IS_FAVORITE)) == 1);
        return day;
    }

    private ObservationNote cursorToNote(Cursor cursor) {
        ObservationNote note = new ObservationNote();
        note.setId(cursor.getInt(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_ID)));
        note.setDateId(cursor.getInt(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_DATE_ID)));
        note.setNoteText(cursor.getString(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_NOTE_TEXT)));
        note.setCreatedAt(cursor.getLong(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_CREATED_AT)));
        note.setPhotoPath(cursor.getString(cursor.getColumnIndexOrThrow(MoonDatabaseHelper.COLUMN_PHOTO_PATH)));
        return note;
    }
}
