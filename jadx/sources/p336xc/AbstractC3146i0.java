package p336xc;

import Cc.M;
import Cc.N;
import Cc.q;
import Ma.D;
import Qa.i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p026bb.n;
import p111hb.g;

/* JADX INFO: renamed from: xc.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3146i0 extends AbstractC3148j0 implements X {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f45362v = AtomicReferenceFieldUpdater.newUpdater(AbstractC3146i0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f45363w = AtomicReferenceFieldUpdater.newUpdater(AbstractC3146i0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f45364x = AtomicIntegerFieldUpdater.newUpdater(AbstractC3146i0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: xc.i0$a */
    private final class a extends c {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final InterfaceC3153m f45365s;

        public a(long j10, InterfaceC3153m interfaceC3153m) {
            super(j10);
            this.f45365s = interfaceC3153m;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45365s.K(AbstractC3146i0.this, D.f10906a);
        }

        @Override // p336xc.AbstractC3146i0.c
        public String toString() {
            return super.toString() + this.f45365s;
        }
    }

    /* JADX INFO: renamed from: xc.i0$b */
    private static final class b extends c {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final Runnable f45367s;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.f45367s = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f45367s.run();
        }

        @Override // p336xc.AbstractC3146i0.c
        public String toString() {
            return super.toString() + this.f45367s;
        }
    }

    /* JADX INFO: renamed from: xc.i0$c */
    public static abstract class c implements Runnable, Comparable, InterfaceC3136d0, N {
        private volatile Object _heap;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f45368q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f45369r = -1;

        public c(long j10) {
            this.f45368q = j10;
        }

        @Override // p336xc.InterfaceC3136d0
        public final void a() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == AbstractC3152l0.f45372a) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    this._heap = AbstractC3152l0.f45372a;
                    D d10 = D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // Cc.N
        public M g() {
            Object obj = this._heap;
            if (obj instanceof M) {
                return (M) obj;
            }
            return null;
        }

        @Override // Cc.N
        public int getIndex() {
            return this.f45369r;
        }

        @Override // Cc.N
        public void h(M m10) {
            if (this._heap == AbstractC3152l0.f45372a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = m10;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            long j10 = this.f45368q - cVar.f45368q;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        public final int l(long j10, d dVar, AbstractC3146i0 abstractC3146i0) {
            synchronized (this) {
                if (this._heap == AbstractC3152l0.f45372a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.b();
                        if (abstractC3146i0.o()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f45370c = j10;
                        } else {
                            long j11 = cVar.f45368q;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f45370c > 0) {
                                dVar.f45370c = j10;
                            }
                        }
                        long j12 = this.f45368q;
                        long j13 = dVar.f45370c;
                        if (j12 - j13 < 0) {
                            this.f45368q = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean m(long j10) {
            return j10 - this.f45368q >= 0;
        }

        @Override // Cc.N
        public void setIndex(int i10) {
            this.f45369r = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f45368q + ']';
        }
    }

    /* JADX INFO: renamed from: xc.i0$d */
    public static final class d extends M {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f45370c;

        public d(long j10) {
            this.f45370c = j10;
        }
    }

    private final int B1(long j10, c cVar) {
        if (o()) {
            return 1;
        }
        d dVar = (d) f45363w.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.b.a(f45363w, this, null, new d(j10));
            Object obj = f45363w.get(this);
            n.d(obj);
            dVar = (d) obj;
        }
        return cVar.l(j10, dVar, this);
    }

    private final void D1(boolean z10) {
        f45364x.set(this, z10 ? 1 : 0);
    }

    private final boolean E1(c cVar) {
        d dVar = (d) f45363w.get(this);
        return (dVar != null ? (c) dVar.f() : null) == cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o() {
        return f45364x.get(this) != 0;
    }

    private final void p1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45362v;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f45362v, this, null, AbstractC3152l0.f45373b)) {
                    return;
                }
            } else if (obj instanceof q) {
                ((q) obj).d();
                return;
            } else {
                if (obj == AbstractC3152l0.f45373b) {
                    return;
                }
                q qVar = new q(8, true);
                n.e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                qVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f45362v, this, obj, qVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable q1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45362v;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof q) {
                n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                q qVar = (q) obj;
                Object objM = qVar.m();
                if (objM != q.f2647h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(f45362v, this, obj, qVar.l());
            } else {
                if (obj == AbstractC3152l0.f45373b) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f45362v, this, obj, null)) {
                    n.e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final void s1() {
        N nI;
        d dVar = (d) f45363w.get(this);
        if (dVar == null || dVar.e()) {
            return;
        }
        AbstractC3133c.a();
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    N nB = dVar.b();
                    nI = null;
                    if (nB != null) {
                        c cVar = (c) nB;
                        nI = cVar.m(jNanoTime) ? t1(cVar) : false ? dVar.i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((c) nI) != null);
    }

    private final boolean t1(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f45362v;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (o()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f45362v, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof q) {
                n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                q qVar = (q) obj;
                int iA = qVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f45362v, this, obj, qVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == AbstractC3152l0.f45373b) {
                    return false;
                }
                q qVar2 = new q(8, true);
                n.e(obj, "null cannot be cast to non-null type java.lang.Runnable");
                qVar2.a((Runnable) obj);
                qVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f45362v, this, obj, qVar2)) {
                    return true;
                }
            }
        }
    }

    private final void y1() {
        c cVar;
        AbstractC3133c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f45363w.get(this);
            if (dVar == null || (cVar = (c) dVar.j()) == null) {
                return;
            } else {
                m1(jNanoTime, cVar);
            }
        }
    }

    public final void A1(long j10, c cVar) {
        int iB1 = B1(j10, cVar);
        if (iB1 == 0) {
            if (E1(cVar)) {
                n1();
            }
        } else if (iB1 == 1) {
            m1(j10, cVar);
        } else if (iB1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    public InterfaceC3136d0 B0(long j10, Runnable runnable, i iVar) {
        return X.a.a(this, j10, runnable, iVar);
    }

    protected final InterfaceC3136d0 C1(long j10, Runnable runnable) {
        long jC = AbstractC3152l0.c(j10);
        if (jC >= 4611686018427387903L) {
            return J0.f45303q;
        }
        AbstractC3133c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, runnable);
        A1(jNanoTime, bVar);
        return bVar;
    }

    @Override // p336xc.J
    public final void V0(i iVar, Runnable runnable) {
        r1(runnable);
    }

    @Override // p336xc.AbstractC3144h0
    protected long d1() {
        c cVar;
        if (super.d1() == 0) {
            return 0L;
        }
        Object obj = f45362v.get(this);
        if (obj != null) {
            if (!(obj instanceof q)) {
                return obj == AbstractC3152l0.f45373b ? Long.MAX_VALUE : 0L;
            }
            if (!((q) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) f45363w.get(this);
        if (dVar == null || (cVar = (c) dVar.f()) == null) {
            return Long.MAX_VALUE;
        }
        long j10 = cVar.f45368q;
        AbstractC3133c.a();
        return g.f(j10 - System.nanoTime(), 0L);
    }

    @Override // p336xc.AbstractC3144h0
    public long i1() {
        if (j1()) {
            return 0L;
        }
        s1();
        Runnable runnableQ1 = q1();
        if (runnableQ1 == null) {
            return d1();
        }
        runnableQ1.run();
        return 0L;
    }

    @Override // p336xc.X
    public void r0(long j10, InterfaceC3153m interfaceC3153m) {
        long jC = AbstractC3152l0.c(j10);
        if (jC < 4611686018427387903L) {
            AbstractC3133c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, interfaceC3153m);
            A1(jNanoTime, aVar);
            AbstractC3161q.a(interfaceC3153m, aVar);
        }
    }

    public void r1(Runnable runnable) {
        s1();
        if (t1(runnable)) {
            n1();
        } else {
            T.f45319y.r1(runnable);
        }
    }

    @Override // p336xc.AbstractC3144h0
    public void shutdown() {
        S0.f45317a.c();
        D1(true);
        p1();
        while (i1() <= 0) {
        }
        y1();
    }

    protected boolean x1() {
        if (!h1()) {
            return false;
        }
        d dVar = (d) f45363w.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = f45362v.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof q) {
            return ((q) obj).j();
        }
        return obj == AbstractC3152l0.f45373b;
    }

    protected final void z1() {
        f45362v.set(this, null);
        f45363w.set(this, null);
    }
}
