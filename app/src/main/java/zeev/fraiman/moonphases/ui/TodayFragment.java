package zeev.fraiman.moonphases.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.button.MaterialButton;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import zeev.fraiman.moonphases.MoonView;
import zeev.fraiman.moonphases.R;
import zeev.fraiman.moonphases.data.MoonPhaseDay;
import zeev.fraiman.moonphases.viewmodel.MoonViewModel;

public class TodayFragment extends Fragment {

    private MoonView moonView;
    private TextView tvPhaseName;
    private TextView tvIllumination;
    private MaterialButton btnAddNote;
    private ImageButton btnMainMenu;
    private MoonPhaseDay currentDay;
    
    private String currentPhotoPath;
    private ActivityResultLauncher<Uri> takePictureLauncher;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        takePictureLauncher = registerForActivityResult(new ActivityResultContracts.TakePicture(), result -> {
            if (!result) {
                currentPhotoPath = null;
            }
        });
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_today, container, false);
        
        moonView = view.findViewById(R.id.moonViewToday);
        tvPhaseName = view.findViewById(R.id.tvPhaseName);
        tvIllumination = view.findViewById(R.id.tvIllumination);
        btnAddNote = view.findViewById(R.id.btnAddNote);
        btnMainMenu = view.findViewById(R.id.btnMainMenu);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        MoonViewModel viewModel = new ViewModelProvider(requireActivity()).get(MoonViewModel.class);
        
        viewModel.getTodayPhase().observe(getViewLifecycleOwner(), day -> {
            if (day != null) {
                currentDay = day;
                // MoonView expects 0.0 to 1.0, age/cycle
                // Our calculator returns illumination * 100, so we use age
                float phaseForView = (float) (day.getMoonAgeDays() / 29.530588853);
                moonView.setPhase(phaseForView);
                
                tvPhaseName.setText(day.getPhaseName());
                tvIllumination.setText(String.format(Locale.US, "Освещенность: %.1f%%", day.getIlluminationPercent()));
                btnAddNote.setVisibility(View.VISIBLE);
            }
        });

        btnAddNote.setOnClickListener(v -> {
            if (currentDay != null) {
                showAddNoteDialog(viewModel);
            }
        });

        btnMainMenu.setOnClickListener(this::showPopupMenu);

        viewModel.loadTodayData();
    }

    private void showPopupMenu(View view) {
        PopupMenu popup = new PopupMenu(getContext(), view);
        popup.getMenuInflater().inflate(R.menu.main_popup_menu, popup.getMenu());
        popup.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.menu_exit) {
                showExitConfirmationDialog();
                return true;
            }
            return false;
        });
        popup.show();
    }

    private void showExitConfirmationDialog() {
        new AlertDialog.Builder(getContext())
                .setTitle(R.string.exit_confirm_title)
                .setMessage(R.string.exit_confirm_msg)
                .setPositiveButton(R.string.yes, (dialog, which) -> {
                    if (getActivity() != null) {
                        getActivity().finishAffinity();
                    }
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    private void showAddNoteDialog(MoonViewModel viewModel) {
        currentPhotoPath = null;
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R.string.add_note);

        LinearLayout layout = new LinearLayout(getContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 20, 40, 20);

        final EditText input = new EditText(getContext());
        input.setHint(R.string.note_hint);
        layout.addView(input);

        final Button btnPhoto = new Button(getContext());
        btnPhoto.setText("Добавить фото");
        layout.addView(btnPhoto);

        builder.setView(layout);

        btnPhoto.setOnClickListener(v -> {
            try {
                File photoFile = createImageFile();
                if (photoFile != null) {
                    Uri photoURI = FileProvider.getUriForFile(requireContext(), 
                            "zeev.fraiman.moonphases.fileprovider", photoFile);
                    takePictureLauncher.launch(photoURI);
                    btnPhoto.setText("Фото прикреплено");
                    btnPhoto.setEnabled(false);
                }
            } catch (IOException ex) {
                Toast.makeText(getContext(), "Ошибка при создании файла", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setPositiveButton(R.string.save, (dialog, which) -> {
            String text = input.getText().toString();
            if (!text.isEmpty()) {
                viewModel.saveNote(text, currentDay.getId(), currentPhotoPath);
            }
        });
        builder.setNegativeButton(R.string.cancel, (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private File createImageFile() throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        String imageFileName = "MOON_" + timeStamp + "_";
        File storageDir = requireContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(imageFileName, ".jpg", storageDir);
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
}
