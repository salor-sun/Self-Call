package Wc;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Wc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1571f extends b0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a f18339i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f18340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Condition f18341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f18342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f18343m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static C1571f f18344n;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f18345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1571f f18346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f18347h;

    /* JADX INFO: renamed from: Wc.f$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(C1571f c1571f, long j10, boolean z10) {
            if (C1571f.f18344n == null) {
                C1571f.f18344n = new C1571f();
                new b().start();
            }
            long jNanoTime = System.nanoTime();
            if (j10 != 0 && z10) {
                c1571f.f18347h = Math.min(j10, c1571f.c() - jNanoTime) + jNanoTime;
            } else if (j10 != 0) {
                c1571f.f18347h = j10 + jNanoTime;
            } else {
                if (!z10) {
                    throw new AssertionError();
                }
                c1571f.f18347h = c1571f.c();
            }
            long jY = c1571f.y(jNanoTime);
            C1571f c1571f2 = C1571f.f18344n;
            p026bb.n.d(c1571f2);
            while (c1571f2.f18346g != null) {
                C1571f c1571f3 = c1571f2.f18346g;
                p026bb.n.d(c1571f3);
                if (jY < c1571f3.y(jNanoTime)) {
                    break;
                }
                c1571f2 = c1571f2.f18346g;
                p026bb.n.d(c1571f2);
            }
            c1571f.f18346g = c1571f2.f18346g;
            c1571f2.f18346g = c1571f;
            if (c1571f2 == C1571f.f18344n) {
                d().signal();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(C1571f c1571f) {
            for (C1571f c1571f2 = C1571f.f18344n; c1571f2 != null; c1571f2 = c1571f2.f18346g) {
                if (c1571f2.f18346g == c1571f) {
                    c1571f2.f18346g = c1571f.f18346g;
                    c1571f.f18346g = null;
                    return;
                }
            }
            throw new IllegalStateException("node was not found in the queue");
        }

        public final C1571f c() throws InterruptedException {
            C1571f c1571f = C1571f.f18344n;
            p026bb.n.d(c1571f);
            C1571f c1571f2 = c1571f.f18346g;
            if (c1571f2 == null) {
                long jNanoTime = System.nanoTime();
                d().await(C1571f.f18342l, TimeUnit.MILLISECONDS);
                C1571f c1571f3 = C1571f.f18344n;
                p026bb.n.d(c1571f3);
                if (c1571f3.f18346g != null || System.nanoTime() - jNanoTime < C1571f.f18343m) {
                    return null;
                }
                return C1571f.f18344n;
            }
            long jY = c1571f2.y(System.nanoTime());
            if (jY > 0) {
                d().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            C1571f c1571f4 = C1571f.f18344n;
            p026bb.n.d(c1571f4);
            c1571f4.f18346g = c1571f2.f18346g;
            c1571f2.f18346g = null;
            c1571f2.f18345f = 2;
            return c1571f2;
        }

        public final Condition d() {
            return C1571f.f18341k;
        }

        public final ReentrantLock e() {
            return C1571f.f18340j;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: Wc.f$b */
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    ReentrantLock reentrantLockE = C1571f.f18339i.e();
                    reentrantLockE.lock();
                    try {
                        C1571f c1571fC = C1571f.f18339i.c();
                        if (c1571fC == C1571f.f18344n) {
                            a unused = C1571f.f18339i;
                            C1571f.f18344n = null;
                            reentrantLockE.unlock();
                            return;
                        } else {
                            Ma.D d10 = Ma.D.f10906a;
                            reentrantLockE.unlock();
                            if (c1571fC != null) {
                                c1571fC.B();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockE.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused2) {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: Wc.f$c */
    public static final class c implements Y {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Y f18349r;

        c(Y y10) {
            this.f18349r = y10;
        }

        @Override // Wc.Y
        public void C(C1573h c1573h, long j10) throws IOException {
            p026bb.n.g(c1573h, "source");
            AbstractC1570e.b(c1573h.size(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                V v10 = c1573h.f18352q;
                p026bb.n.d(v10);
                while (j11 < 65536) {
                    j11 += (long) (v10.f18307c - v10.f18306b);
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    } else {
                        v10 = v10.f18310f;
                        p026bb.n.d(v10);
                    }
                }
                C1571f c1571f = C1571f.this;
                Y y10 = this.f18349r;
                c1571f.v();
                try {
                    try {
                        y10.C(c1573h, j11);
                        Ma.D d10 = Ma.D.f10906a;
                        if (c1571f.w()) {
                            throw c1571f.p(null);
                        }
                        j10 -= j11;
                    } catch (IOException e10) {
                        if (!c1571f.w()) {
                            throw e10;
                        }
                        throw c1571f.p(e10);
                    }
                } catch (Throwable th) {
                    c1571f.w();
                    throw th;
                }
            }
        }

        @Override // Wc.Y
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1571f g() {
            return C1571f.this;
        }

        @Override // Wc.Y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C1571f c1571f = C1571f.this;
            Y y10 = this.f18349r;
            c1571f.v();
            try {
                try {
                    y10.close();
                    Ma.D d10 = Ma.D.f10906a;
                    if (c1571f.w()) {
                        throw c1571f.p(null);
                    }
                } catch (IOException e10) {
                    if (!c1571f.w()) {
                        throw e10;
                    }
                    throw c1571f.p(e10);
                }
            } catch (Throwable th) {
                c1571f.w();
                throw th;
            }
        }

        @Override // Wc.Y, java.io.Flushable
        public void flush() throws IOException {
            C1571f c1571f = C1571f.this;
            Y y10 = this.f18349r;
            c1571f.v();
            try {
                try {
                    y10.flush();
                    Ma.D d10 = Ma.D.f10906a;
                    if (c1571f.w()) {
                        throw c1571f.p(null);
                    }
                } catch (IOException e10) {
                    if (!c1571f.w()) {
                        throw e10;
                    }
                    throw c1571f.p(e10);
                }
            } catch (Throwable th) {
                c1571f.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f18349r + ')';
        }
    }

    /* JADX INFO: renamed from: Wc.f$d */
    public static final class d implements a0 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ a0 f18351r;

        d(a0 a0Var) {
            this.f18351r = a0Var;
        }

        @Override // Wc.a0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C1571f g() {
            return C1571f.this;
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C1571f c1571f = C1571f.this;
            a0 a0Var = this.f18351r;
            c1571f.v();
            try {
                try {
                    a0Var.close();
                    Ma.D d10 = Ma.D.f10906a;
                    if (c1571f.w()) {
                        throw c1571f.p(null);
                    }
                } catch (IOException e10) {
                    if (!c1571f.w()) {
                        throw e10;
                    }
                    throw c1571f.p(e10);
                }
            } catch (Throwable th) {
                c1571f.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f18351r + ')';
        }

        @Override // Wc.a0
        public long x(C1573h c1573h, long j10) throws IOException {
            p026bb.n.g(c1573h, "sink");
            C1571f c1571f = C1571f.this;
            a0 a0Var = this.f18351r;
            c1571f.v();
            try {
                try {
                    long jX = a0Var.x(c1573h, j10);
                    if (c1571f.w()) {
                        throw c1571f.p(null);
                    }
                    return jX;
                } catch (IOException e10) {
                    if (c1571f.w()) {
                        throw c1571f.p(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th) {
                c1571f.w();
                throw th;
            }
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f18340j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        p026bb.n.f(conditionNewCondition, "newCondition(...)");
        f18341k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f18342l = millis;
        f18343m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long j10) {
        return this.f18347h - j10;
    }

    public final a0 A(a0 a0Var) {
        p026bb.n.g(a0Var, "source");
        return new d(a0Var);
    }

    public final IOException p(IOException iOException) {
        return x(iOException);
    }

    public final void v() {
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            ReentrantLock reentrantLock = f18340j;
            reentrantLock.lock();
            try {
                if (this.f18345f != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f18345f = 1;
                f18339i.f(this, jH, zE);
                Ma.D d10 = Ma.D.f10906a;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
    }

    public final boolean w() {
        ReentrantLock reentrantLock = f18340j;
        reentrantLock.lock();
        try {
            int i10 = this.f18345f;
            this.f18345f = 0;
            if (i10 != 1) {
                return i10 == 2;
            }
            f18339i.g(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    protected IOException x(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final Y z(Y y10) {
        p026bb.n.g(y10, "sink");
        return new c(y10);
    }

    protected void B() {
    }
}
