package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class A4 implements O0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final boolean f31315t = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Logger f31316u = Logger.getLogger(A4.class.getName());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final D0 f31317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Object f31318w;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile Object f31319q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    volatile C2216k2 f31320r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    volatile y4 f31321s;

    static {
        D0 j4Var;
        try {
            j4Var = new C2212j3(AtomicReferenceFieldUpdater.newUpdater(y4.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(y4.class, y4.class, "b"), AtomicReferenceFieldUpdater.newUpdater(A4.class, y4.class, "s"), AtomicReferenceFieldUpdater.newUpdater(A4.class, C2216k2.class, "r"), AtomicReferenceFieldUpdater.newUpdater(A4.class, Object.class, "q"));
            th = null;
        } catch (Throwable th) {
            th = th;
            j4Var = new j4();
        }
        Throwable th2 = th;
        f31317v = j4Var;
        if (th2 != null) {
            f31316u.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        f31318w = new Object();
    }

    protected A4() {
    }

    static void b(A4 a10) {
        y4 y4Var;
        D0 d10;
        C2216k2 c2216k2;
        C2216k2 c2216k3;
        C2216k2 c2216k4;
        do {
            y4Var = a10.f31321s;
            d10 = f31317v;
        } while (!d10.e(a10, y4Var, y4.f31838c));
        while (true) {
            c2216k2 = null;
            if (y4Var == null) {
                break;
            }
            Thread thread = y4Var.f31839a;
            if (thread != null) {
                y4Var.f31839a = null;
                LockSupport.unpark(thread);
            }
            y4Var = y4Var.f31840b;
        }
        do {
            c2216k3 = a10.f31320r;
        } while (!d10.c(a10, c2216k3, C2216k2.f31707d));
        while (true) {
            c2216k4 = c2216k2;
            c2216k2 = c2216k3;
            if (c2216k2 == null) {
                break;
            }
            c2216k3 = c2216k2.f31710c;
            c2216k2.f31710c = c2216k4;
        }
        while (c2216k4 != null) {
            Runnable runnable = c2216k4.f31708a;
            C2216k2 c2216k5 = c2216k4.f31710c;
            e(runnable, c2216k4.f31709b);
            c2216k4 = c2216k5;
        }
    }

    private final void d(StringBuilder sb2) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (RuntimeException e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e11.getCause());
                sb2.append("]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        sb2.append(obj == this ? "this future" : String.valueOf(obj));
        sb2.append("]");
    }

    private static void e(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f31316u.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    private final void f(y4 y4Var) {
        y4Var.f31839a = null;
        while (true) {
            y4 y4Var2 = this.f31321s;
            if (y4Var2 != y4.f31838c) {
                y4 y4Var3 = null;
                while (y4Var2 != null) {
                    y4 y4Var4 = y4Var2.f31840b;
                    if (y4Var2.f31839a != null) {
                        y4Var3 = y4Var2;
                    } else if (y4Var3 != null) {
                        y4Var3.f31840b = y4Var4;
                        if (y4Var3.f31839a == null) {
                        }
                    } else if (!f31317v.e(this, y4Var2, y4Var4)) {
                    }
                    y4Var2 = y4Var4;
                }
                return;
            }
            return;
        }
    }

    private static final Object g(Object obj) throws ExecutionException {
        if (obj instanceof W0) {
            Throwable th = ((W0) obj).f31591a;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof P1) {
            throw new ExecutionException(((P1) obj).f31555a);
        }
        if (obj == f31318w) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String a() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean c(Object obj) {
        if (obj == null) {
            obj = f31318w;
        }
        if (!f31317v.d(this, null, obj)) {
            return false;
        }
        b(this);
        return true;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        W0 w10;
        Object obj = this.f31319q;
        if (obj == null) {
            if (f31315t) {
                w10 = new W0(z10, new CancellationException("Future.cancel() was called."));
            } else {
                w10 = z10 ? W0.f31589b : W0.f31590c;
            }
            if (f31317v.d(this, obj, w10)) {
                b(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f31319q;
        if (obj2 != null) {
            return g(obj2);
        }
        y4 y4Var = this.f31321s;
        y4 y4Var2 = y4.f31838c;
        if (y4Var != y4Var2) {
            y4 y4Var3 = new y4();
            do {
                D0 d10 = f31317v;
                d10.a(y4Var3, y4Var);
                if (d10.e(this, y4Var, y4Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            f(y4Var3);
                            throw new InterruptedException();
                        }
                        obj = this.f31319q;
                    } while (!(obj != null));
                    return g(obj);
                }
                y4Var = this.f31321s;
            } while (y4Var != y4Var2);
        }
        return g(this.f31319q);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31319q instanceof W0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f31319q != null;
    }

    @Override // com.google.android.gms.internal.play_billing.O0
    public final void o(Runnable runnable, Executor executor) {
        executor.getClass();
        C2216k2 c2216k2 = this.f31320r;
        C2216k2 c2216k3 = C2216k2.f31707d;
        if (c2216k2 != c2216k3) {
            C2216k2 c2216k4 = new C2216k2(runnable, executor);
            do {
                c2216k4.f31710c = c2216k2;
                if (f31317v.c(this, c2216k2, c2216k4)) {
                    return;
                } else {
                    c2216k2 = this.f31320r;
                }
            } while (c2216k2 != c2216k3);
        }
        e(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f31319q instanceof W0) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            d(sb2);
        } else {
            try {
                strConcat = a();
            } catch (RuntimeException e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strConcat);
                sb2.append("]");
            } else if (isDone()) {
                d(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f31319q;
            if (obj != null) {
                return g(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                y4 y4Var = this.f31321s;
                y4 y4Var2 = y4.f31838c;
                if (y4Var != y4Var2) {
                    y4 y4Var3 = new y4();
                    while (true) {
                        D0 d10 = f31317v;
                        d10.a(y4Var3, y4Var);
                        if (d10.e(this, y4Var, y4Var3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f31319q;
                                    if (obj2 != null) {
                                        return g(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    f(y4Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            f(y4Var3);
                            break;
                        }
                        y4Var = this.f31321s;
                        if (y4Var == y4Var2) {
                        }
                    }
                }
                return g(this.f31319q);
            }
            while (nanos > 0) {
                Object obj3 = this.f31319q;
                if (obj3 != null) {
                    return g(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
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
                boolean z10 = jConvert == 0 || nanos2 > 1000;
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
        throw new InterruptedException();
    }
}
