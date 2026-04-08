package com.example.personaleventplannerjava.ui;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.example.personaleventplannerjava.data.EventRepository;

public class ViewModelFactory implements ViewModelProvider.Factory {
    private EventRepository repository;

    public ViewModelFactory(EventRepository repository) {
        this.repository = repository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(EventListViewModel.class)) {
            return (T) new EventListViewModel(repository);
        }
        if (modelClass.isAssignableFrom(AddEditEventViewModel.class)) {
            return (T) new AddEditEventViewModel(repository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
