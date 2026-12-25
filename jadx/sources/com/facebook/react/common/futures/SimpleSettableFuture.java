package com.facebook.react.common.futures;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class SimpleSettableFuture implements Future {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final CountDownLatch f29289q = new CountDownLatch(1);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f29290r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Exception f29291s;

    private final void a() {
        if (this.f29289q.getCount() == 0) {
            throw new RuntimeException("Result has already been set!");
        }
    }

    public final Object b() {
        try {
            return get();
        } catch (InterruptedException e10) {
            throw new RuntimeException(e10);
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        }
    }

    public final void c(Object obj) {
        a();
        this.f29290r = obj;
        this.f29289q.countDown();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        throw new UnsupportedOperationException();
    }

    public final void d(Exception exc) {
        n.g(exc, "exception");
        a();
        this.f29291s = exc;
        this.f29289q.countDown();
    }

    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException, InterruptedException {
        this.f29289q.await();
        if (this.f29291s == null) {
            return this.f29290r;
        }
        throw new ExecutionException(this.f29291s);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f29289q.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        n.g(timeUnit, "unit");
        if (this.f29289q.await(j10, timeUnit)) {
            if (this.f29291s == null) {
                return this.f29290r;
            }
            throw new ExecutionException(this.f29291s);
        }
        throw new TimeoutException("Timed out waiting for result");
    }
}
