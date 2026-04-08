package com.example.personaleventplannerjava.data;

import android.os.AsyncTask;
import androidx.lifecycle.LiveData;
import java.util.List;

public class EventRepository {
    private EventDao eventDao;
    private LiveData<List<Event>> allEvents;

    public EventRepository(EventDatabase database) {
        eventDao = database.eventDao();
        allEvents = eventDao.getAllEvents();
    }

    public LiveData<List<Event>> getAllEvents() {
        return allEvents;
    }

    public void insert(Event event) {
        new InsertAsyncTask(eventDao).execute(event);
    }

    public void update(Event event) {
        new UpdateAsyncTask(eventDao).execute(event);
    }

    public void delete(Event event) {
        new DeleteAsyncTask(eventDao).execute(event);
    }

    public Event getEventById(long id) {
        return eventDao.getEventById(id);
    }

    private static class InsertAsyncTask extends AsyncTask<Event, Void, Void> {
        private EventDao dao;
        InsertAsyncTask(EventDao dao) { this.dao = dao; }
        @Override protected Void doInBackground(Event... events) {
            dao.insert(events[0]);
            return null;
        }
    }

    private static class UpdateAsyncTask extends AsyncTask<Event, Void, Void> {
        private EventDao dao;
        UpdateAsyncTask(EventDao dao) { this.dao = dao; }
        @Override protected Void doInBackground(Event... events) {
            dao.update(events[0]);
            return null;
        }
    }

    private static class DeleteAsyncTask extends AsyncTask<Event, Void, Void> {
        private EventDao dao;
        DeleteAsyncTask(EventDao dao) { this.dao = dao; }
        @Override protected Void doInBackground(Event... events) {
            dao.delete(events[0]);
            return null;
        }
    }
}