package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result; import com.linkgo.domain.repository.AuthRepository;
public class LogoutUseCase implements UseCase<Void,Void>{
    private final AuthRepository repo; public LogoutUseCase(AuthRepository r){ repo=r; }
    @Override public Result<Void> execute(Void input){ return repo.logout(); } }
