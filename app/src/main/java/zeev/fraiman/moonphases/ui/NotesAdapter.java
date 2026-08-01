package zeev.fraiman.moonphases.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import zeev.fraiman.moonphases.R;
import zeev.fraiman.moonphases.data.ObservationNote;

public class NotesAdapter extends RecyclerView.Adapter<NotesAdapter.NoteViewHolder> {

    private List<ObservationNote> notes;
    private final OnNoteInteractionListener listener;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());

    public interface OnNoteInteractionListener {
        void onDeleteClick(ObservationNote note);
    }

    public NotesAdapter(List<ObservationNote> notes, OnNoteInteractionListener listener) {
        this.notes = notes;
        this.listener = listener;
    }

    public void setNotes(List<ObservationNote> notes) {
        this.notes = notes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_note, parent, false);
        return new NoteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        ObservationNote note = notes.get(position);
        holder.tvNoteText.setText(note.getNoteText());
        holder.tvNoteDate.setText(sdf.format(new Date(note.getCreatedAt())));
        
        if (note.getPhotoPath() != null) {
            holder.ivPhoto.setVisibility(View.VISIBLE);
            // Simple loading - in real app use Glide/Picasso
            Bitmap bitmap = BitmapFactory.decodeFile(note.getPhotoPath());
            holder.ivPhoto.setImageBitmap(bitmap);
        } else {
            holder.ivPhoto.setVisibility(View.GONE);
        }

        holder.btnDelete.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(note);
            }
        });
    }

    @Override
    public int getItemCount() {
        return notes != null ? notes.size() : 0;
    }

    static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvNoteDate, tvNoteText;
        ImageButton btnDelete;
        ImageView ivPhoto;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNoteDate = itemView.findViewById(R.id.tvNoteDate);
            tvNoteText = itemView.findViewById(R.id.tvNoteText);
            btnDelete = itemView.findViewById(R.id.btnDeleteNote);
            ivPhoto = itemView.findViewById(R.id.ivNotePhoto);
        }
    }
}
