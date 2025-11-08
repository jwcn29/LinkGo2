package com.linkgo.data.repository;
import com.linkgo.core.functional.Result; import com.linkgo.domain.repository.AuthRepository;
public class AuthRepositoryImpl implements AuthRepository {
    @Override public Result<String> login(String email,String password){ return Result.ok("token"); }
    @Override public Result<Void> logout(){ return Result.ok(null); } }
