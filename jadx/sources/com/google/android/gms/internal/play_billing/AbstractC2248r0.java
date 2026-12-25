package com.google.android.gms.internal.play_billing;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2248r0 extends AbstractC2278x0 {
    protected AbstractC2248r0() {
    }

    static Object k(Object obj) throws ExecutionException {
        if (obj instanceof C2224m0) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((C2224m0) obj).f31717b);
            throw cancellationException;
        }
        if (obj instanceof C2234o0) {
            throw new ExecutionException(((C2234o0) obj).f31734a);
        }
        if (obj == AbstractC2278x0.f31827t) {
            return null;
        }
        return obj;
    }

    static boolean q(Object obj) {
        return !(obj instanceof RunnableC2229n0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object t(O0 o10) {
        Throwable thA;
        if (o10 instanceof InterfaceC2244q0) {
            Object c2224m0 = ((AbstractC2248r0) o10).f31831q;
            if (c2224m0 instanceof C2224m0) {
                C2224m0 c2224m1 = (C2224m0) c2224m0;
                if (c2224m1.f31716a) {
                    Throwable th = c2224m1.f31717b;
                    c2224m0 = th != null ? new C2224m0(false, th) : C2224m0.f31715d;
                }
            }
            Objects.requireNonNull(c2224m0);
            return c2224m0;
        }
        if ((o10 instanceof U0) && (thA = ((U0) o10).a()) != null) {
            return new C2234o0(thA);
        }
        boolean zIsCancelled = o10.isCancelled();
        if ((!AbstractC2278x0.f31829v) && zIsCancelled) {
            C2224m0 c2224m2 = C2224m0.f31715d;
            Objects.requireNonNull(c2224m2);
            return c2224m2;
        }
        try {
            Object objU = u(o10);
            if (!zIsCancelled) {
                return objU == null ? AbstractC2278x0.f31827t : objU;
            }
            return new C2224m0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: " + String.valueOf(o10)));
        } catch (Error | Exception e10) {
            return new C2234o0(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new C2234o0(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(o10)), e11)) : new C2224m0(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new C2224m0(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(o10)), e12)) : new C2234o0(e12.getCause());
        }
    }

    private static Object u(Future future) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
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
        return obj;
    }

    private final void v(StringBuilder sb2) {
        try {
            Object objU = u(this);
            sb2.append("SUCCESS, result=[");
            if (objU == null) {
                sb2.append("null");
            } else if (objU == this) {
                sb2.append("this future");
            } else {
                sb2.append(objU.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objU)));
            }
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void w(AbstractC2248r0 abstractC2248r0, boolean z10) {
        C2239p0 c2239p0 = null;
        while (true) {
            abstractC2248r0.g();
            abstractC2248r0.p();
            C2239p0 c2239p1 = c2239p0;
            C2239p0 c2239p0C = abstractC2248r0.c(C2239p0.f31753d);
            C2239p0 c2239p2 = c2239p1;
            while (c2239p0C != null) {
                C2239p0 c2239p3 = c2239p0C.f31756c;
                c2239p0C.f31756c = c2239p2;
                c2239p2 = c2239p0C;
                c2239p0C = c2239p3;
            }
            while (c2239p2 != null) {
                Runnable runnable = c2239p2.f31754a;
                C2239p0 c2239p4 = c2239p2.f31756c;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof RunnableC2229n0) {
                    RunnableC2229n0 runnableC2229n0 = (RunnableC2229n0) runnable2;
                    abstractC2248r0 = runnableC2229n0.f31718q;
                    if (abstractC2248r0.f31831q == runnableC2229n0 && AbstractC2278x0.i(abstractC2248r0, runnableC2229n0, t(runnableC2229n0.f31719r))) {
                        c2239p0 = c2239p4;
                    }
                } else {
                    Executor executor = c2239p2.f31755b;
                    Objects.requireNonNull(executor);
                    x(runnable2, executor);
                }
                c2239p2 = c2239p4;
            }
            return;
        }
    }

    private static void x(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            AbstractC2278x0.f31828u.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", "RuntimeException while executing runnable " + String.valueOf(runnable) + " with executor " + String.valueOf(executor), (Throwable) e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.U0
    protected final Throwable a() {
        if (!(this instanceof InterfaceC2244q0)) {
            return null;
        }
        Object obj = this.f31831q;
        if (obj instanceof C2234o0) {
            return ((C2234o0) obj).f31734a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C2224m0 c2224m0;
        Object obj = this.f31831q;
        if (!(obj instanceof RunnableC2229n0) && !(obj == null)) {
            return false;
        }
        if (AbstractC2278x0.f31829v) {
            c2224m0 = new C2224m0(z10, new CancellationException("Future.cancel() was called."));
        } else {
            c2224m0 = z10 ? C2224m0.f31714c : C2224m0.f31715d;
            Objects.requireNonNull(c2224m0);
        }
        AbstractC2248r0 abstractC2248r0 = this;
        boolean z11 = false;
        while (true) {
            if (AbstractC2278x0.i(abstractC2248r0, obj, c2224m0)) {
                w(abstractC2248r0, z10);
                if (obj instanceof RunnableC2229n0) {
                    O0 o10 = ((RunnableC2229n0) obj).f31719r;
                    if (o10 instanceof InterfaceC2244q0) {
                        abstractC2248r0 = (AbstractC2248r0) o10;
                        obj = abstractC2248r0.f31831q;
                        if (!(obj == null) && !(obj instanceof RunnableC2229n0)) {
                            return true;
                        }
                        z11 = true;
                    } else {
                        o10.cancel(z10);
                    }
                }
                return true;
            }
            obj = abstractC2248r0.f31831q;
            if (q(obj)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return d();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f31831q instanceof C2224m0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f31831q;
        return (obj != null) & q(obj);
    }

    protected abstract String m();

    @Override // com.google.android.gms.internal.play_billing.O0
    public final void o(Runnable runnable, Executor executor) {
        C2239p0 c2239p0;
        B.c(executor, "Executor was null.");
        if (!isDone() && (c2239p0 = this.f31832r) != C2239p0.f31753d) {
            C2239p0 c2239p1 = new C2239p0(runnable, executor);
            do {
                c2239p1.f31756c = c2239p0;
                if (h(c2239p0, c2239p1)) {
                    return;
                } else {
                    c2239p0 = this.f31832r;
                }
            } while (c2239p0 != C2239p0.f31753d);
        }
        x(runnable, executor);
    }

    protected abstract void p();

    protected final boolean r(Throwable th) {
        if (!AbstractC2278x0.i(this, null, new C2234o0(th))) {
            return false;
        }
        w(this, false);
        return true;
    }

    protected final boolean s(O0 o10) {
        C2234o0 c2234o0;
        Object obj = this.f31831q;
        if (obj == null) {
            if (o10.isDone()) {
                if (!AbstractC2278x0.i(this, null, t(o10))) {
                    return false;
                }
                w(this, false);
                return true;
            }
            RunnableC2229n0 runnableC2229n0 = new RunnableC2229n0(this, o10);
            if (AbstractC2278x0.i(this, null, runnableC2229n0)) {
                try {
                    o10.o(runnableC2229n0, E0.INSTANCE);
                } catch (Throwable th) {
                    try {
                        c2234o0 = new C2234o0(th);
                    } catch (Error | Exception unused) {
                        c2234o0 = C2234o0.f31733b;
                    }
                    AbstractC2278x0.i(this, runnableC2229n0, c2234o0);
                }
                return true;
            }
            obj = this.f31831q;
        }
        if (obj instanceof C2224m0) {
            o10.cancel(((C2224m0) obj).f31716a);
        }
        return false;
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.f31831q instanceof C2224m0) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            v(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f31831q;
            if (obj instanceof RunnableC2229n0) {
                sb2.append(", setFuture=[");
                O0 o10 = ((RunnableC2229n0) obj).f31719r;
                try {
                    if (o10 == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(o10);
                    }
                } catch (Throwable th) {
                    P0.a(th);
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strConcat = E.a(m());
                } catch (Throwable th2) {
                    P0.a(th2);
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th2.getClass()));
                }
                if (strConcat != null) {
                    sb2.append(", info=[");
                    sb2.append(strConcat);
                    sb2.append("]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                v(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return e(j10, timeUnit);
    }
}
