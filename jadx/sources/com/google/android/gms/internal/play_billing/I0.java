package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
final class I0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final O0 f31513q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final H0 f31514r;

    I0(O0 o10, H0 h10) {
        this.f31513q = o10;
        this.f31514r = h10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Throwable thA;
        O0 o10 = this.f31513q;
        if ((o10 instanceof U0) && (thA = V0.a((U0) o10)) != null) {
            this.f31514r.b(thA);
            return;
        }
        try {
            if (!o10.isDone()) {
                throw new IllegalStateException(E.b("Future was expected to be done: %s", o10));
            }
            boolean z10 = false;
            Future future = o10;
            while (true) {
                try {
                    obj = future.get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                    future = future;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            this.f31514r.a(obj);
        } catch (ExecutionException e10) {
            this.f31514r.b(e10.getCause());
        } catch (Throwable th2) {
            this.f31514r.b(th2);
        }
    }

    public final String toString() {
        C2277x c2277xA = AbstractC2287z.a(this);
        c2277xA.a(this.f31514r);
        return c2277xA.toString();
    }
}
