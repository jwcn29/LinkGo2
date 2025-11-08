package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result; import com.linkgo.domain.entity.User; import com.linkgo.domain.repository.UserRepository;
public class GetCurrentUserUseCase implements UseCase<Void,User>{
    private final UserRepository repo; public GetCurrentUserUseCase(UserRepository r){ repo=r; }
    @Override public Result<User> execute(Void input){ return repo.getCurrentUser(); } }
