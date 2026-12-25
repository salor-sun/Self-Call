package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class Q0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    T0 f31561q;

    Q0(T0 t10) {
        this.f31561q = t10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        O0 o10;
        T0 t10 = this.f31561q;
        if (t10 == null || (o10 = t10.f31578x) == null) {
            return;
        }
        this.f31561q = null;
        if (o10.isDone()) {
            t10.s(o10);
            return;
        }
        try {
            ScheduledFuture scheduledFuture = t10.f31579y;
            t10.f31579y = null;
            String str = "Timed out";
            if (scheduledFuture != null) {
                try {
                    long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                    if (jAbs > 10) {
                        str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                    }
                } catch (Throwable th) {
                    t10.r(new R0(str, null));
                    throw th;
                }
            }
            t10.r(new R0(str + ": " + o10.toString(), null));
            o10.cancel(true);
        } catch (Throwable th2) {
            o10.cancel(true);
            throw th2;
        }
    }
}
