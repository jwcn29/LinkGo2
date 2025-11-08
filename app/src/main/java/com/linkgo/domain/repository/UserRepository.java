package com.linkgo.domain.repository;
import com.linkgo.core.functional.Result; import com.linkgo.domain.entity.User;
public interface UserRepository { Result<User> getCurrentUser(); }
