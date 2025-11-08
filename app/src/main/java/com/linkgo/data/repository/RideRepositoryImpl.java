package com.linkgo.data.repository;
import com.linkgo.core.functional.Result; import com.linkgo.domain.entity.LocationPoint; import com.linkgo.domain.repository.RideRepository;
public class RideRepositoryImpl implements RideRepository {
    @Override public Result<String> createRide(LocationPoint origin,LocationPoint dest,double price){ return Result.ok("ride_demo_id"); } }
