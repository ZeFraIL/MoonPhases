package zeev.fraiman.moonphases.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import zeev.fraiman.moonphases.R;
import zeev.fraiman.moonphases.data.MoonPhaseDay;
import zeev.fraiman.moonphases.viewmodel.MoonViewModel;

public class CalendarFragment extends Fragment {

    private MoonViewModel viewModel;
    private TextView tvMonthYear;
    private RecyclerView rvCalendar;
    private CalendarAdapter adapter;
    private Calendar currentCalendar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calendar, container, false);

        tvMonthYear = view.findViewById(R.id.tvMonthYear);
        rvCalendar = view.findViewById(R.id.rvCalendar);
        ImageButton btnPrev = view.findViewById(R.id.btnPrevMonth);
        ImageButton btnNext = view.findViewById(R.id.btnNextMonth);

        currentCalendar = Calendar.getInstance();

        btnPrev.setOnClickListener(v -> {
            currentCalendar.add(Calendar.MONTH, -1);
            updateCalendar();
        });

        btnNext.setOnClickListener(v -> {
            currentCalendar.add(Calendar.MONTH, 1);
            updateCalendar();
        });

        rvCalendar.setLayoutManager(new GridLayoutManager(getContext(), 7));
        adapter = new CalendarAdapter(new ArrayList<>());
        rvCalendar.setAdapter(adapter);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(MoonViewModel.class);

        viewModel.getMonthData().observe(getViewLifecycleOwner(), days -> {
            if (days != null) {
                adapter.setDays(padDays(days));
            }
        });

        updateCalendar();
    }

    private void updateCalendar() {
        SimpleDateFormat sdf = new SimpleDateFormat("LLLL yyyy", Locale.getDefault());
        String monthYear = sdf.format(currentCalendar.getTime());
        // Capitalize first letter
        monthYear = monthYear.substring(0, 1).toUpperCase() + monthYear.substring(1);
        tvMonthYear.setText(monthYear);

        viewModel.loadMonthData(currentCalendar.get(Calendar.YEAR), currentCalendar.get(Calendar.MONTH));
    }

    private List<MoonPhaseDay> padDays(List<MoonPhaseDay> days) {
        List<MoonPhaseDay> paddedList = new ArrayList<>();
        Calendar cal = (Calendar) currentCalendar.clone();
        cal.set(Calendar.DAY_OF_MONTH, 1);
        
        // Monday is 2 in Calendar.DAY_OF_WEEK, Sunday is 1
        // We want Monday (2) to be index 0, Tuesday (3) -> 1, ..., Sunday (1) -> 6
        int firstDayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        int offset = (firstDayOfWeek + 5) % 7; 

        for (int i = 0; i < offset; i++) {
            paddedList.add(null);
        }
        paddedList.addAll(days);
        return paddedList;
    }
}
