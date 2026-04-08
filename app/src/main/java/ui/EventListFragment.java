package com.example.personaleventplannerjava.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.personaleventplannerjava.R;
import com.example.personaleventplannerjava.data.Event;
import com.example.personaleventplannerjava.data.EventDatabase;
import com.example.personaleventplannerjava.data.EventRepository;

public class EventListFragment extends Fragment {
    private RecyclerView recyclerView;
    private EventListAdapter adapter;
    private EventListViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_event_list, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new EventListAdapter();
        recyclerView.setAdapter(adapter);

        EventRepository repository = new EventRepository(EventDatabase.getInstance(requireContext()));
        ViewModelFactory factory = new ViewModelFactory(repository);
        viewModel = new ViewModelProvider(this, factory).get(EventListViewModel.class);

        viewModel.getAllEvents().observe(getViewLifecycleOwner(), events -> {
            if (events != null) adapter.setEvents(events);
        });

        adapter.setOnItemClickListener(new EventListAdapter.OnItemClickListener() {
            @Override
            public void onEditClick(Event event) {
                Bundle args = new Bundle();
                args.putLong("eventId", event.getId());
                Navigation.findNavController(view).navigate(R.id.action_eventListFragment_to_addEditEventFragment, args);
            }

            @Override
            public void onDeleteClick(Event event) {
                viewModel.deleteEvent(event);
                Toast.makeText(getContext(), "Event deleted", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}
