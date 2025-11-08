package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result; import com.linkgo.domain.repository.AuthRepository;
public class LoginUseCase implements UseCase<LoginUseCase.Input,String>{
    public static class Input{ public final String email,password; public Input(String e,String p){email=e;password=p;} }
    private final AuthRepository repo; public LoginUseCase(AuthRepository r){ repo=r; }
    @Override public Result<String> execute(Input in){ return repo.login(in.email,in.password); } }
