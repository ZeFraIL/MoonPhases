package zeev.fraiman.moonphases.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import zeev.fraiman.moonphases.R;
import zeev.fraiman.moonphases.viewmodel.MoonViewModel;

public class NotesFragment extends Fragment {

    private MoonViewModel viewModel;
    private NotesAdapter adapter;
    private TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notes, container, false);

        RecyclerView rvNotes = view.findViewById(R.id.rvNotes);
        tvEmpty = view.findViewById(R.id.tvEmptyNotes);

        rvNotes.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new NotesAdapter(new ArrayList<>(), note -> {
            viewModel.deleteNote(note.getId());
        });
        rvNotes.setAdapter(adapter);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(MoonViewModel.class);

        viewModel.getNotesList().observe(getViewLifecycleOwner(), notes -> {
            if (notes == null || notes.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                adapter.setNotes(new ArrayList<>());
            } else {
                tvEmpty.setVisibility(View.GONE);
                adapter.setNotes(notes);
            }
        });

        viewModel.loadAllNotes();
    }
}
