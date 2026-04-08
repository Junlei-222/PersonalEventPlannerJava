package com.example.personaleventplannerjava.ui;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.example.personaleventplannerjava.data.Event;
import com.example.personaleventplannerjava.data.EventRepository;
import java.util.List;

public class EventListViewModel extends ViewModel {
    private EventRepository repository;
    private LiveData<List<Event>> allEvents;

    public EventListViewModel(EventRepository repository) {
        this.repository = repository;
        this.allEvents = repository.getAllEvents();
    }

    public LiveData<List<Event>> getAllEvents() {
        return allEvents;
    }

    public void deleteEvent(Event event) {
        repository.delete(event);
    }
}
