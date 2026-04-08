package com.example.personaleventplannerjava.ui;

import android.os.AsyncTask;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.personaleventplannerjava.data.Event;
import com.example.personaleventplannerjava.data.EventRepository;

public class AddEditEventViewModel extends ViewModel {
    private EventRepository repository;
    private MutableLiveData<Event> event = new MutableLiveData<>();

    public AddEditEventViewModel(EventRepository repository) {
        this.repository = repository;
    }

    public MutableLiveData<Event> getEvent() {
        return event;
    }

    public void loadEvent(long eventId) {
        new LoadEventAsyncTask(repository, event).execute(eventId);
    }

    public void saveEvent(Event event, SaveCallback callback) {
        new SaveEventAsyncTask(repository, callback).execute(event);
    }

    private static class LoadEventAsyncTask extends AsyncTask<Long, Void, Event> {
        private EventRepository repo;
        private MutableLiveData<Event> liveEvent;
        LoadEventAsyncTask(EventRepository repo, MutableLiveData<Event> liveEvent) {
            this.repo = repo;
            this.liveEvent = liveEvent;
        }
        @Override protected Event doInBackground(Long... ids) {
            return repo.getEventById(ids[0]);
        }
        @Override protected void onPostExecute(Event event) {
            liveEvent.setValue(event);
        }
    }

    private static class SaveEventAsyncTask extends AsyncTask<Event, Void, Void> {
        private EventRepository repo;
        private SaveCallback callback;
        SaveEventAsyncTask(EventRepository repo, SaveCallback callback) {
            this.repo = repo;
            this.callback = callback;
        }
        @Override protected Void doInBackground(Event... events) {
            Event event = events[0];
            if (event.getId() == 0) repo.insert(event);
            else repo.update(event);
            return null;
        }
        @Override protected void onPostExecute(Void aVoid) {
            if (callback != null) callback.onSaved();
        }
    }

    public interface SaveCallback {
        void onSaved();
    }
}