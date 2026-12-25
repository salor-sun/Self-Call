package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class T0 extends F0 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private O0 f31578x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ScheduledFuture f31579y;

    private T0(O0 o10) {
        this.f31578x = o10;
    }

    static O0 z(O0 o10, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        T0 t10 = new T0(o10);
        Q0 q10 = new Q0(t10);
        t10.f31579y = scheduledExecutorService.schedule(q10, 28500L, timeUnit);
        o10.o(q10, E0.INSTANCE);
        return t10;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2248r0
    protected final String m() {
        O0 o10 = this.f31578x;
        ScheduledFuture scheduledFuture = this.f31579y;
        if (o10 == null) {
            return null;
        }
        String str = "inputFuture=[" + o10.toString() + "]";
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2248r0
    protected final void p() {
        O0 o10 = this.f31578x;
        if ((this.f31831q instanceof C2224m0) & (o10 != null)) {
            Object obj = this.f31831q;
            o10.cancel((obj instanceof C2224m0) && ((C2224m0) obj).f31716a);
        }
        ScheduledFuture scheduledFuture = this.f31579y;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f31578x = null;
        this.f31579y = null;
    }
}
