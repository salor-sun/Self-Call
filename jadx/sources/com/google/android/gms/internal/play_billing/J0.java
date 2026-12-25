package com.google.android.gms.internal.play_billing;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J0 extends L0 {
    public static O0 a(Object obj) {
        return new M0(obj);
    }

    public static O0 b(O0 o10, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return o10.isDone() ? o10 : T0.z(o10, 28500L, timeUnit, scheduledExecutorService);
    }

    public static void c(O0 o10, H0 h10, Executor executor) {
        o10.o(new I0(o10, h10), executor);
    }
}
