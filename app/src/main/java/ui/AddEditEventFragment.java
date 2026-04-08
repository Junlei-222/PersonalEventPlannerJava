package com.example.personaleventplannerjava.ui;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.example.personaleventplannerjava.R;
import com.example.personaleventplannerjava.data.Event;
import com.example.personaleventplannerjava.data.EventDatabase;
import com.example.personaleventplannerjava.data.EventRepository;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;

public class AddEditEventFragment extends Fragment {
    private TextInputEditText editTitle, editLocation;
    private Spinner categorySpinner;
    private Button buttonDateTime, buttonSave;
    private TextView selectedDateTimeText;
    private long eventId = 0;
    private Long selectedTimestamp = null;
    private AddEditEventViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_edit, container, false);

        editTitle = view.findViewById(R.id.editTitle);
        editLocation = view.findViewById(R.id.editLocation);
        categorySpinner = view.findViewById(R.id.categorySpinner);
        buttonDateTime = view.findViewById(R.id.buttonDateTime);
        buttonSave = view.findViewById(R.id.buttonSave);
        selectedDateTimeText = view.findViewById(R.id.selectedDateTimeText);

        if (getArguments() != null) {
            eventId = getArguments().getLong("eventId", 0L);
        }

        String[] categories = getResources().getStringArray(R.array.categories);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        categorySpinner.setAdapter(adapter);

        EventRepository repository = new EventRepository(EventDatabase.getInstance(requireContext()));
        ViewModelFactory factory = new ViewModelFactory(repository);
        viewModel = new ViewModelProvider(this, factory).get(AddEditEventViewModel.class);

        if (eventId != 0) {
            viewModel.loadEvent(eventId);
        }

        viewModel.getEvent().observe(getViewLifecycleOwner(), event -> {
            if (event != null) {
                editTitle.setText(event.getTitle());
                editLocation.setText(event.getLocation());
                String[] cats = getResources().getStringArray(R.array.categories);
                for (int i = 0; i < cats.length; i++) {
                    if (cats[i].equals(event.getCategory())) {
                        categorySpinner.setSelection(i);
                        break;
                    }
                }
                selectedTimestamp = event.getDateTime();
                updateDateTimeText(selectedTimestamp);
            }
        });

        buttonDateTime.setOnClickListener(v -> showDateTimePicker());
        buttonSave.setOnClickListener(v -> saveEvent());

        return view;
    }

    private void showDateTimePicker() {
        final Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePicker = new DatePickerDialog(requireContext(),
                (view, year, month, dayOfMonth) -> {
                    TimePickerDialog timePicker = new TimePickerDialog(requireContext(),
                            (view1, hourOfDay, minute) -> {
                                calendar.set(year, month, dayOfMonth, hourOfDay, minute);
                                selectedTimestamp = calendar.getTimeInMillis();
                                updateDateTimeText(selectedTimestamp);
                            }, calendar.get(Calendar.HOUR_OF_DAY), calendar.get(Calendar.MINUTE), true);
                    timePicker.show();
                }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));
        datePicker.show();
    }

    private void updateDateTimeText(long timestamp) {
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm", java.util.Locale.getDefault());
        selectedDateTimeText.setText(sdf.format(new java.util.Date(timestamp)));
    }

    private void saveEvent() {
        String title = editTitle.getText().toString().trim();
        String location = editLocation.getText().toString().trim();
        String category = categorySpinner.getSelectedItem().toString();

        if (title.isEmpty()) {
            editTitle.setError("Title cannot be empty");
            return;
        }
        if (selectedTimestamp == null) {
            Toast.makeText(getContext(), "Please select date & time", Toast.LENGTH_SHORT).show();
            return;
        }
        if (selectedTimestamp < System.currentTimeMillis()) {
            Toast.makeText(getContext(), "Cannot select past date/time", Toast.LENGTH_SHORT).show();
            return;
        }

        Event event = new Event(title, category, location, selectedTimestamp);
        if (eventId != 0) {
            event.setId(eventId);
        }

        viewModel.saveEvent(event, () -> {
            Toast.makeText(getContext(), "Event saved", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(requireView()).popBackStack();
        });
    }
}
