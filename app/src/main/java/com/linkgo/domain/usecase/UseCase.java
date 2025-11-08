package com.linkgo.domain.usecase;
import com.linkgo.core.functional.Result;
public interface UseCase<I,O>{ Result<O> execute(I input); }
