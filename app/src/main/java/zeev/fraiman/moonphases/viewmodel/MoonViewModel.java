package zeev.fraiman.moonphases.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import zeev.fraiman.moonphases.data.MoonDatabaseManager;
import zeev.fraiman.moonphases.data.MoonPhaseDay;
import zeev.fraiman.moonphases.data.ObservationNote;
import zeev.fraiman.moonphases.utils.MoonCalculator;

public class MoonViewModel extends AndroidViewModel {

    private final MoonDatabaseManager dbManager;
    private final ExecutorService executorService;
    private final MutableLiveData<MoonPhaseDay> todayPhase = new MutableLiveData<>();
    private final MutableLiveData<List<MoonPhaseDay>> monthData = new MutableLiveData<>();
    private final MutableLiveData<List<ObservationNote>> notesList = new MutableLiveData<>();

    public MoonViewModel(@NonNull Application application) {
        super(application);
        dbManager = new MoonDatabaseManager(application);
        executorService = Executors.newSingleThreadExecutor();
    }

    public LiveData<MoonPhaseDay> getTodayPhase() {
        return todayPhase;
    }

    public LiveData<List<MoonPhaseDay>> getMonthData() {
        return monthData;
    }

    public LiveData<List<ObservationNote>> getNotesList() {
        return notesList;
    }

    public void loadTodayData() {
        executorService.execute(() -> {
            dbManager.open();
            Calendar calendar = Calendar.getInstance();
            // Normalize to noon to get a representative phase for the day
            calendar.set(Calendar.HOUR_OF_DAY, 12);
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);
            
            String dateStr = String.format(Locale.US, "%04d-%02d-%02d", 
                    calendar.get(Calendar.YEAR), 
                    calendar.get(Calendar.MONTH) + 1, 
                    calendar.get(Calendar.DAY_OF_MONTH));

            MoonPhaseDay day = dbManager.getMoonPhaseByDate(dateStr);
            if (day == null) {
                day = MoonCalculator.calculate(calendar);
                dbManager.addOrUpdateMoonPhase(day);
            }
            
            todayPhase.postValue(day);
            dbManager.close();
        });
    }

    public void loadMonthData(int year, int month) {
        executorService.execute(() -> {
            dbManager.open();
            String yearMonth = String.format(Locale.US, "%04d-%02d", year, month + 1);
            
            // Check if we have enough data in DB for this month
            // For simplicity, we'll calculate all missing days in the month
            Calendar cal = Calendar.getInstance();
            cal.set(year, month, 1);
            int daysInMonth = cal.getActualMaximum(Calendar.DAY_OF_MONTH);
            
            for (int i = 1; i <= daysInMonth; i++) {
                cal.set(year, month, i, 12, 0, 0); // Noon
                String dateStr = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, i);
                if (dbManager.getMoonPhaseByDate(dateStr) == null) {
                    MoonPhaseDay day = MoonCalculator.calculate(cal);
                    dbManager.addOrUpdateMoonPhase(day);
                }
            }
            
            List<MoonPhaseDay> days = dbManager.getMoonPhasesForMonth(yearMonth);
            monthData.postValue(days);
            dbManager.close();
        });
    }

    public void loadAllNotes() {
        executorService.execute(() -> {
            dbManager.open();
            List<ObservationNote> notes = dbManager.getAllNotes();
            notesList.postValue(notes);
            dbManager.close();
        });
    }

    public void saveNote(String text, int dateId, String photoPath) {
        executorService.execute(() -> {
            dbManager.open();
            ObservationNote note = new ObservationNote(dateId, text, System.currentTimeMillis(), photoPath);
            dbManager.addNote(note);
            // Refresh list
            List<ObservationNote> notes = dbManager.getAllNotes();
            notesList.postValue(notes);
            dbManager.close();
        });
    }

    public void deleteNote(int noteId) {
        executorService.execute(() -> {
            dbManager.open();
            dbManager.deleteNote(noteId);
            // Refresh list
            List<ObservationNote> notes = dbManager.getAllNotes();
            notesList.postValue(notes);
            dbManager.close();
        });
    }
}
