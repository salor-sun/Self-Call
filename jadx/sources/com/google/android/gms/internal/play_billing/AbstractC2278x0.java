package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC2278x0 extends U0 implements O0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final Object f31827t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final N0 f31828u = new N0(AbstractC2248r0.class);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final boolean f31829v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final AbstractC2253s0 f31830w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile Object f31831q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    volatile C2239p0 f31832r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    volatile C2273w0 f31833s;

    static {
        boolean z10;
        Throwable th;
        Throwable th2;
        AbstractC2253s0 c2263u0;
        try {
            z10 = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z10 = false;
        }
        f31829v = z10;
        String property = System.getProperty("java.runtime.name", "");
        C0 c10 = null;
        if (property == null || property.contains("Android")) {
            try {
                c2263u0 = new C2268v0(c10);
            } catch (Error | Exception e10) {
                try {
                    c2263u0 = new C2258t0(c10);
                    th = null;
                    th2 = e10;
                } catch (Error | Exception e11) {
                    th = e11;
                    th2 = e10;
                    c2263u0 = new C2263u0(c10);
                }
            }
        } else {
            try {
                c2263u0 = new C2258t0(c10);
            } catch (NoClassDefFoundError unused2) {
                c2263u0 = new C2263u0(c10);
            }
        }
        th = null;
        th2 = null;
        f31830w = c2263u0;
        if (th != null) {
            N0 n10 = f31828u;
            Logger loggerA = n10.a();
            Level level = Level.SEVERE;
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            n10.a().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    AbstractC2278x0() {
    }

    private final void b(C2273w0 c2273w0) {
        c2273w0.f31822a = null;
        while (true) {
            C2273w0 c2273w1 = this.f31833s;
            if (c2273w1 != C2273w0.f31821c) {
                C2273w0 c2273w2 = null;
                while (c2273w1 != null) {
                    C2273w0 c2273w3 = c2273w1.f31823b;
                    if (c2273w1.f31822a != null) {
                        c2273w2 = c2273w1;
                    } else if (c2273w2 != null) {
                        c2273w2.f31823b = c2273w3;
                        if (c2273w2.f31822a == null) {
                        }
                    } else if (!f31830w.g(this, c2273w1, c2273w3)) {
                    }
                    c2273w1 = c2273w3;
                }
                return;
            }
            return;
        }
    }

    static boolean i(AbstractC2278x0 abstractC2278x0, Object obj, Object obj2) {
        return f31830w.f(abstractC2278x0, obj, obj2);
    }

    final C2239p0 c(C2239p0 c2239p0) {
        return f31830w.a(this, c2239p0);
    }

    final Object d() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f31831q;
        if ((obj2 != null) && AbstractC2248r0.q(obj2)) {
            return AbstractC2248r0.k(obj2);
        }
        C2273w0 c2273w0 = this.f31833s;
        if (c2273w0 != C2273w0.f31821c) {
            C2273w0 c2273w1 = new C2273w0();
            do {
                AbstractC2253s0 abstractC2253s0 = f31830w;
                abstractC2253s0.c(c2273w1, c2273w0);
                if (abstractC2253s0.g(this, c2273w0, c2273w1)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            b(c2273w1);
                            throw new InterruptedException();
                        }
                        obj = this.f31831q;
                    } while (!((obj != null) & AbstractC2248r0.q(obj)));
                    return AbstractC2248r0.k(obj);
                }
                c2273w0 = this.f31833s;
            } while (c2273w0 != C2273w0.f31821c);
        }
        Object obj3 = this.f31831q;
        Objects.requireNonNull(obj3);
        return AbstractC2248r0.k(obj3);
    }

    final Object e(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f31831q;
        boolean z10 = true;
        if ((obj != null) && AbstractC2248r0.q(obj)) {
            return AbstractC2248r0.k(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            C2273w0 c2273w0 = this.f31833s;
            if (c2273w0 != C2273w0.f31821c) {
                C2273w0 c2273w1 = new C2273w0();
                while (true) {
                    AbstractC2253s0 abstractC2253s0 = f31830w;
                    abstractC2253s0.c(c2273w1, c2273w0);
                    if (abstractC2253s0.g(this, c2273w0, c2273w1)) {
                        do {
                            LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                            if (Thread.interrupted()) {
                                b(c2273w1);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f31831q;
                            if ((obj2 != null) && AbstractC2248r0.q(obj2)) {
                                return AbstractC2248r0.k(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        b(c2273w1);
                        break;
                    }
                    c2273w0 = this.f31833s;
                    if (c2273w0 == C2273w0.f31821c) {
                    }
                }
            }
            Object obj3 = this.f31831q;
            Objects.requireNonNull(obj3);
            return AbstractC2248r0.k(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f31831q;
            if ((obj4 != null) && AbstractC2248r0.q(obj4)) {
                return AbstractC2248r0.k(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            if (jConvert != 0 && nanos2 <= 1000) {
                z10 = false;
            }
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z10) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z10) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(strConcat + " for " + string);
    }

    final void g() {
        for (C2273w0 c2273w0B = f31830w.b(this, C2273w0.f31821c); c2273w0B != null; c2273w0B = c2273w0B.f31823b) {
            Thread thread = c2273w0B.f31822a;
            if (thread != null) {
                c2273w0B.f31822a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    final boolean h(C2239p0 c2239p0, C2239p0 c2239p1) {
        return f31830w.e(this, c2239p0, c2239p1);
    }
}
