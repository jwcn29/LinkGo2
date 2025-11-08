package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result; import com.linkgo.domain.value.RideStatus;
public class UpdateRideStatusUseCase implements UseCase<UpdateRideStatusUseCase.Input,Boolean>{
    public static class Input{ public final String rideId; public final RideStatus status; public Input(String id,RideStatus s){ rideId=id; status=s; } }
    @Override public Result<Boolean> execute(Input in){ return Result.ok(true); } }
