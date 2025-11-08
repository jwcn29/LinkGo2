package com.linkgo.domain.repository;
import com.linkgo.core.functional.Result; import com.linkgo.domain.entity.LocationPoint;
public interface RideRepository { Result<String> createRide(LocationPoint origin, LocationPoint dest, double price); }
