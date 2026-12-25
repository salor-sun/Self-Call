package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2267v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G f31807a;

    static {
        G c2262u;
        try {
            SystemClock.elapsedRealtimeNanos();
            c2262u = new C2257t();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c2262u = new C2262u();
        }
        f31807a = c2262u;
    }

    public static G a() {
        return f31807a;
    }
}
