package com.facebook.imagepipeline.producers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f29010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f29011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Deque f29012c;

    public q0(Executor executor) {
        p026bb.n.g(executor, "executor");
        this.f29010a = executor;
        this.f29012c = new ArrayDeque();
    }

    @Override // com.facebook.imagepipeline.producers.p0
    public synchronized void a(Runnable runnable) {
        p026bb.n.g(runnable, "runnable");
        this.f29012c.remove(runnable);
    }

    @Override // com.facebook.imagepipeline.producers.p0
    public synchronized void b(Runnable runnable) {
        try {
            p026bb.n.g(runnable, "runnable");
            if (this.f29011b) {
                this.f29012c.add(runnable);
            } else {
                this.f29010a.execute(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
