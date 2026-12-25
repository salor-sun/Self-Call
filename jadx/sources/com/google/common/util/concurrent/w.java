package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes2.dex */
class w extends e.a implements RunnableFuture {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private volatile m f33194x;

    private final class a extends m {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final Callable f33195s;

        a(Callable callable) {
            this.f33195s = (Callable) p009a8.l.j(callable);
        }

        @Override // com.google.common.util.concurrent.m
        void a(Throwable th) {
            w.this.F(th);
        }

        @Override // com.google.common.util.concurrent.m
        void b(Object obj) {
            w.this.E(obj);
        }

        @Override // com.google.common.util.concurrent.m
        final boolean d() {
            return w.this.isDone();
        }

        @Override // com.google.common.util.concurrent.m
        Object e() {
            return this.f33195s.call();
        }

        @Override // com.google.common.util.concurrent.m
        String f() {
            return this.f33195s.toString();
        }
    }

    w(Callable callable) {
        this.f33194x = new a(callable);
    }

    static w I(Runnable runnable, Object obj) {
        return new w(Executors.callable(runnable, obj));
    }

    static w J(Callable callable) {
        return new w(callable);
    }

    @Override // com.google.common.util.concurrent.a
    protected String B() {
        m mVar = this.f33194x;
        if (mVar == null) {
            return super.B();
        }
        return "task=[" + mVar + "]";
    }

    @Override // com.google.common.util.concurrent.a
    protected void q() {
        m mVar;
        super.q();
        if (H() && (mVar = this.f33194x) != null) {
            mVar.c();
        }
        this.f33194x = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        m mVar = this.f33194x;
        if (mVar != null) {
            mVar.run();
        }
        this.f33194x = null;
    }
}
