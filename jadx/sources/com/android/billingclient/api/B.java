package com.android.billingclient.api;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class B implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadFactory f27945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f27946b;

    B(C1992b c1992b) {
        Objects.requireNonNull(c1992b);
        this.f27945a = Executors.defaultThreadFactory();
        this.f27946b = new AtomicInteger(1);
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AtomicInteger atomicInteger = this.f27946b;
        Thread threadNewThread = this.f27945a.newThread(runnable);
        threadNewThread.setName("PlayBillingLibrary-" + atomicInteger.getAndIncrement());
        return threadNewThread;
    }
}
