package com.linkgo.data.repository;
import com.linkgo.core.functional.Result; import com.linkgo.domain.entity.User; import com.linkgo.domain.repository.UserRepository;
public class UserRepositoryImpl implements UserRepository {
    @Override public Result<User> getCurrentUser(){ return Result.ok(new User("u1","Demo","demo@linkgo.app","passenger")); } }
