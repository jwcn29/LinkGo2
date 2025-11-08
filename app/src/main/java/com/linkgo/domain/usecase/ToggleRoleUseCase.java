package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result;
public class ToggleRoleUseCase implements UseCase<String,String>{
    @Override public Result<String> execute(String currentRole){ return Result.ok("toggled:"+currentRole); } }
