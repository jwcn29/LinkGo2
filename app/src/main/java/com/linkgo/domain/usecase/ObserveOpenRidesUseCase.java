package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result;
public class ObserveOpenRidesUseCase implements UseCase<Void,String>{
    @Override public Result<String> execute(Void input){ return Result.ok("stream"); } }
