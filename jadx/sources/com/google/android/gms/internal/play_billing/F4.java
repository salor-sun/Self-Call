package com.google.android.gms.internal.play_billing;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class F4 implements O0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final WeakReference f31503q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final A4 f31504r = new E4(this);

    F4(B4 b10) {
        this.f31503q = new WeakReference(b10);
    }

    final boolean a(Object obj) {
        return this.f31504r.c(obj);
    }

    final boolean b(Throwable th) {
        P1 p10 = new P1(th);
        D0 d10 = A4.f31317v;
        A4 a10 = this.f31504r;
        if (!d10.d(a10, null, p10)) {
            return false;
        }
        A4.b(a10);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        B4 b10 = (B4) this.f31503q.get();
        boolean zCancel = this.f31504r.cancel(z10);
        if (!zCancel || b10 == null) {
            return zCancel;
        }
        b10.a();
        return true;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.f31504r.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31504r.f31319q instanceof W0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f31504r.isDone();
    }

    @Override // com.google.android.gms.internal.play_billing.O0
    public final void o(Runnable runnable, Executor executor) {
        this.f31504r.o(runnable, executor);
    }

    public final String toString() {
        return this.f31504r.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return this.f31504r.get(j10, timeUnit);
    }
}
