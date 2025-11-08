package com.linkgo.core.functional;
public class Either<L,R>{ public final L left; public final R right;
    private Either(L l,R r){ left=l; right=r; }
    public static <L,R> Either<L,R> left(L l){ return new Either<>(l,null); }
    public static <L,R> Either<L,R> right(R r){ return new Either<>(null,r); }
    public boolean isLeft(){ return left!=null; } public boolean isRight(){ return right!=null; } }
