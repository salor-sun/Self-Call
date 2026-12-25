package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
class l implements o {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final o f33181r = new l(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final n f33182s = new n(l.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f33183q;

    static final class a extends com.google.common.util.concurrent.a.j {
        a(Throwable th) {
            F(th);
        }
    }

    l(Object obj) {
        this.f33183q = obj;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f33183q;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    @Override // com.google.common.util.concurrent.o
    public void l(Runnable runnable, Executor executor) {
        p009a8.l.k(runnable, "Runnable was null.");
        p009a8.l.k(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            f33182s.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    public String toString() {
        return super.toString() + "[status=SUCCESS, result=[" + this.f33183q + "]]";
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        p009a8.l.j(timeUnit);
        return get();
    }
}
