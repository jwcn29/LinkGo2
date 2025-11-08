package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result; import com.linkgo.domain.entity.LocationPoint; import com.linkgo.domain.repository.RideRepository;
public class RequestRideUseCase implements UseCase<RequestRideUseCase.Input,String>{
    public static class Input{ public final LocationPoint origin,dest; public final double price;
        public Input(LocationPoint o,LocationPoint d,double p){ origin=o; dest=d; price=p; } }
    private final RideRepository repo; public RequestRideUseCase(RideRepository r){ repo=r; }
    @Override public Result<String> execute(Input in){ return repo.createRide(in.origin,in.dest,in.price); } }
