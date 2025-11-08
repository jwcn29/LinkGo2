package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result;
public class AcceptRideUseCase implements UseCase<String,Boolean>{
    @Override public Result<Boolean> execute(String rideId){ return Result.ok(true); } }
