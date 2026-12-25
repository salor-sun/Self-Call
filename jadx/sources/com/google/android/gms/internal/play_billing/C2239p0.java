package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2239p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C2239p0 f31753d = new C2239p0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f31754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f31755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    C2239p0 f31756c;

    C2239p0() {
        this.f31754a = null;
        this.f31755b = null;
    }

    C2239p0(Runnable runnable, Executor executor) {
        this.f31754a = runnable;
        this.f31755b = executor;
    }
}
