package com.linkgo.data.repository;
import androidx.lifecycle.LiveData; import androidx.lifecycle.MutableLiveData; import com.linkgo.domain.entity.LocationPoint; import com.linkgo.domain.repository.LocationRepository;
public class LocationRepositoryImpl implements LocationRepository {
    private final MutableLiveData<LocationPoint> live = new MutableLiveData<>();
    @Override public LiveData<LocationPoint> observeLocation(){ return live; } }
