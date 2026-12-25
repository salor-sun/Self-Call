package com.google.common.util.concurrent;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import p023b8.AbstractC1933p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends AbstractC1933p implements Future {
    protected f() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return g().cancel(z10);
    }

    protected abstract Future g();

    @Override // java.util.concurrent.Future
    public Object get() {
        return g().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return g().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return g().isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return g().get(j10, timeUnit);
    }
}
