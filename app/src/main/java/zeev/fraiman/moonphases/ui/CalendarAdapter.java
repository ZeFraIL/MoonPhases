package zeev.fraiman.moonphases.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import zeev.fraiman.moonphases.MoonView;
import zeev.fraiman.moonphases.R;
import zeev.fraiman.moonphases.data.MoonPhaseDay;

public class CalendarAdapter extends RecyclerView.Adapter<CalendarAdapter.CalendarViewHolder> {

    private List<MoonPhaseDay> days;

    public CalendarAdapter(List<MoonPhaseDay> days) {
        this.days = days;
    }

    public void setDays(List<MoonPhaseDay> days) {
        this.days = days;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CalendarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_calendar_day, parent, false);
        return new CalendarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CalendarViewHolder holder, int position) {
        MoonPhaseDay day = days.get(position);
        if (day == null) {
            holder.tvDayNumber.setText("");
            holder.moonView.setVisibility(View.INVISIBLE);
        } else {
            String date = day.getDate();
            String dayNum = date.substring(date.lastIndexOf("-") + 1);
            holder.tvDayNumber.setText(dayNum);
            holder.moonView.setVisibility(View.VISIBLE);
            
            float phaseForView = (float) (day.getMoonAgeDays() / 29.530588853);
            holder.moonView.setPhase(phaseForView);
        }
    }

    @Override
    public int getItemCount() {
        return days != null ? days.size() : 0;
    }

    static class CalendarViewHolder extends RecyclerView.ViewHolder {
        TextView tvDayNumber;
        MoonView moonView;

        public CalendarViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDayNumber = itemView.findViewById(R.id.tvDayNumber);
            moonView = itemView.findViewById(R.id.moonViewSmall);
        }
    }
}
