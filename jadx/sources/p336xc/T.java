package p336xc;

import Qa.i;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import p026bb.n;
import p111hb.g;

/* JADX INFO: loaded from: classes2.dex */
public final class T extends AbstractC3146i0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final T f45319y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final long f45320z;

    static {
        Long l10;
        T t10 = new T();
        f45319y = t10;
        AbstractC3144h0.f1(t10, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f45320z = timeUnit.toNanos(l10.longValue());
    }

    private T() {
    }

    private final synchronized void F1() {
        if (I1()) {
            debugStatus = 3;
            z1();
            n.e(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread G1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f45319y.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean H1() {
        return debugStatus == 4;
    }

    private final boolean I1() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean J1() {
        if (I1()) {
            return false;
        }
        debugStatus = 1;
        n.e(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void K1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // p336xc.AbstractC3146i0, p336xc.X
    public InterfaceC3136d0 B0(long j10, Runnable runnable, i iVar) {
        return C1(j10, runnable);
    }

    @Override // p336xc.AbstractC3148j0
    protected Thread l1() {
        Thread thread = _thread;
        return thread == null ? G1() : thread;
    }

    @Override // p336xc.AbstractC3148j0
    protected void m1(long j10, AbstractC3146i0.c cVar) {
        K1();
    }

    @Override // p336xc.AbstractC3146i0
    public void r1(Runnable runnable) {
        if (H1()) {
            K1();
        }
        super.r1(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zX1;
        S0.f45317a.d(this);
        AbstractC3133c.a();
        try {
            if (!J1()) {
                if (zX1) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jI1 = i1();
                if (jI1 == Long.MAX_VALUE) {
                    AbstractC3133c.a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == Long.MAX_VALUE) {
                        j10 = f45320z + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zX1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jI1 = g.j(jI1, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jI1 > 0) {
                    if (I1()) {
                        if (zX1) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        AbstractC3133c.a();
                        LockSupport.parkNanos(this, jI1);
                    }
                }
            }
        } finally {
            _thread = null;
            F1();
            AbstractC3133c.a();
            if (!x1()) {
                l1();
            }
        }
    }

    @Override // p336xc.AbstractC3146i0, p336xc.AbstractC3144h0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // p336xc.J
    public String toString() {
        return "DefaultExecutor";
    }
}
