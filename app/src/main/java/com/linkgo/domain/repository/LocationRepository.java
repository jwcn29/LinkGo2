package com.linkgo.domain.repository;
import androidx.lifecycle.LiveData; import com.linkgo.domain.entity.LocationPoint;
public interface LocationRepository { LiveData<LocationPoint> observeLocation(); }
