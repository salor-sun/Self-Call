package Ec;

import Cc.D;
import Cc.y;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p336xc.AbstractC3133c;
import p336xc.S;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4792q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4793r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f4794s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f4795t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Ec.d f4796u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Ec.d f4797v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final y f4798w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final C0061a f4789x = new C0061a(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f4790y = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f4791z = AtomicLongFieldUpdater.newUpdater(a.class, "controlState$volatile");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f4787A = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final D f4788B = new D("NOT_IN_STACK");

    /* JADX INFO: renamed from: Ec.a$a, reason: collision with other inner class name */
    public static final class C0061a {
        public /* synthetic */ C0061a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0061a() {
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4799a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f4799a = iArr;
        }
    }

    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f4815w = Ta.a.a(a());
    }

    public a(int i10, int i11, long j10, String str) {
        this.f4792q = i10;
        this.f4793r = i11;
        this.f4794s = j10;
        this.f4795t = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f4796u = new Ec.d();
        this.f4797v = new Ec.d();
        this.f4798w = new y((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
        this._isTerminated$volatile = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater B() {
        return f4791z;
    }

    private final int M(c cVar) {
        Object objG = cVar.g();
        while (objG != f4788B) {
            if (objG == null) {
                return 0;
            }
            c cVar2 = (c) objG;
            int iF = cVar2.f();
            if (iF != 0) {
                return iF;
            }
            objG = cVar2.g();
        }
        return -1;
    }

    private final c P() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4790y;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f4798w.b((int) (2097151 & j10));
            if (cVar == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iM = M(cVar);
            if (iM >= 0 && f4790y.compareAndSet(this, j10, ((long) iM) | j11)) {
                cVar.o(f4788B);
                return cVar;
            }
        }
    }

    private final void a0(long j10, boolean z10) {
        if (z10 || x0() || r0(j10)) {
            return;
        }
        x0();
    }

    private final boolean e(h hVar) {
        return hVar.f4826r ? this.f4797v.a(hVar) : this.f4796u.a(hVar);
    }

    private final int j() {
        synchronized (this.f4798w) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = f4791z.get(this);
                int i10 = (int) (j10 & 2097151);
                int iE = p111hb.g.e(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iE >= this.f4792q) {
                    return 0;
                }
                if (i10 >= this.f4793r) {
                    return 0;
                }
                int i11 = ((int) (B().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f4798w.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i11);
                this.f4798w.c(i11, cVar);
                if (i11 != ((int) (2097151 & f4791z.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iE + 1;
                cVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final c o() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !n.c(a.this, this)) {
            return null;
        }
        return cVar;
    }

    private final h p0(c cVar, h hVar, boolean z10) {
        d dVar;
        if (cVar == null || (dVar = cVar.f4803s) == d.TERMINATED) {
            return hVar;
        }
        if (!hVar.f4826r && dVar == d.BLOCKING) {
            return hVar;
        }
        cVar.f4807w = true;
        return cVar.f4801q.a(hVar, z10);
    }

    private final boolean r0(long j10) {
        if (p111hb.g.e(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f4792q) {
            int iJ = j();
            if (iJ == 1 && this.f4792q > 1) {
                j();
            }
            if (iJ > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean v0(a aVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f4791z.get(aVar);
        }
        return aVar.r0(j10);
    }

    private final boolean x0() {
        c cVarP;
        do {
            cVarP = P();
            if (cVarP == null) {
                return false;
            }
        } while (!c.f4800y.compareAndSet(cVarP, -1, 0));
        LockSupport.unpark(cVarP);
        return true;
    }

    public static /* synthetic */ void z(a aVar, Runnable runnable, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        aVar.u(runnable, z10, z11);
    }

    public final boolean S(c cVar) {
        long j10;
        int iF;
        if (cVar.g() != f4788B) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4790y;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            iF = cVar.f();
            cVar.o(this.f4798w.b((int) (2097151 & j10)));
        } while (!f4790y.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) iF)));
        return true;
    }

    public final void T(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4790y;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iM = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iM == i10) {
                iM = i11 == 0 ? M(cVar) : i11;
            }
            if (iM >= 0) {
                if (f4790y.compareAndSet(this, j10, j11 | ((long) iM))) {
                    return;
                }
            }
        }
    }

    public final void W(h hVar) {
        try {
            hVar.run();
            AbstractC3133c.a();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                AbstractC3133c.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final void Y(long j10) throws InterruptedException {
        int i10;
        h hVarE;
        if (f4787A.compareAndSet(this, 0, 1)) {
            c cVarO = o();
            synchronized (this.f4798w) {
                i10 = (int) (B().get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object objB = this.f4798w.b(i11);
                    n.d(objB);
                    c cVar = (c) objB;
                    if (cVar != cVarO) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f4801q.j(this.f4797v);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f4797v.b();
            this.f4796u.b();
            while (true) {
                if (cVarO == null) {
                    hVarE = (h) this.f4796u.e();
                    if (hVarE == null && (hVarE = (h) this.f4797v.e()) == null) {
                        break;
                    }
                } else {
                    hVarE = cVarO.e(true);
                    if (hVarE == null) {
                        hVarE = (h) this.f4796u.e();
                        if (hVarE == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                W(hVarE);
            }
            if (cVarO != null) {
                cVarO.r(d.TERMINATED);
            }
            f4790y.set(this, 0L);
            f4791z.set(this, 0L);
        }
    }

    public final void b0() {
        if (x0() || v0(this, 0L, 1, null)) {
            return;
        }
        x0();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        Y(10000L);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        z(this, runnable, false, false, 6, null);
    }

    public final boolean isTerminated() {
        return f4787A.get(this) != 0;
    }

    public final h m(Runnable runnable, boolean z10) {
        long jA = j.f4833f.a();
        if (!(runnable instanceof h)) {
            return j.b(runnable, jA, z10);
        }
        h hVar = (h) runnable;
        hVar.f4825q = jA;
        hVar.f4826r = z10;
        return hVar;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f4798w.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            c cVar = (c) this.f4798w.b(i15);
            if (cVar != null) {
                int i16 = cVar.f4801q.i();
                int i17 = b.f4799a[cVar.f4803s.ordinal()];
                if (i17 == 1) {
                    i12++;
                } else if (i17 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i17 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i16);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i17 == 4) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i16);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else {
                    if (i17 != 5) {
                        throw new Ma.n();
                    }
                    i14++;
                }
            }
        }
        long j10 = f4791z.get(this);
        return this.f4795t + '@' + S.b(this) + "[Pool Size {core = " + this.f4792q + ", max = " + this.f4793r + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f4796u.c() + ", global blocking queue size = " + this.f4797v.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f4792q - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final void u(Runnable runnable, boolean z10, boolean z11) {
        AbstractC3133c.a();
        h hVarM = m(runnable, z10);
        boolean z12 = hVarM.f4826r;
        long jAddAndGet = z12 ? f4791z.addAndGet(this, 2097152L) : 0L;
        c cVarO = o();
        h hVarP0 = p0(cVarO, hVarM, z11);
        if (hVarP0 != null && !e(hVarP0)) {
            throw new RejectedExecutionException(this.f4795t + " was terminated");
        }
        boolean z13 = z11 && cVarO != null;
        if (z12) {
            a0(jAddAndGet, z13);
        } else {
            if (z13) {
                return;
            }
            b0();
        }
    }

    public final class c extends Thread {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f4800y = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final l f4801q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final p026bb.D f4802r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public d f4803s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f4804t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private long f4805u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private int f4806v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f4807w;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(a.this.getClass().getClassLoader());
            this.f4801q = new l();
            this.f4802r = new p026bb.D();
            this.f4803s = d.DORMANT;
            this.nextParkedWorker = a.f4788B;
            int iNanoTime = (int) System.nanoTime();
            this.f4806v = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final void b(h hVar) {
            this.f4804t = 0L;
            if (this.f4803s == d.PARKING) {
                this.f4803s = d.BLOCKING;
            }
            if (!hVar.f4826r) {
                a.this.W(hVar);
                return;
            }
            if (r(d.BLOCKING)) {
                a.this.b0();
            }
            a.this.W(hVar);
            a.B().addAndGet(a.this, -2097152L);
            if (this.f4803s != d.TERMINATED) {
                this.f4803s = d.DORMANT;
            }
        }

        private final h c(boolean z10) {
            h hVarL;
            h hVarL2;
            if (z10) {
                boolean z11 = j(a.this.f4792q * 2) == 0;
                if (z11 && (hVarL2 = l()) != null) {
                    return hVarL2;
                }
                h hVarK = this.f4801q.k();
                if (hVarK != null) {
                    return hVarK;
                }
                if (!z11 && (hVarL = l()) != null) {
                    return hVarL;
                }
            } else {
                h hVarL3 = l();
                if (hVarL3 != null) {
                    return hVarL3;
                }
            }
            return s(3);
        }

        private final h d() {
            h hVarL = this.f4801q.l();
            if (hVarL != null) {
                return hVarL;
            }
            h hVar = (h) a.this.f4797v.e();
            return hVar == null ? s(1) : hVar;
        }

        private final boolean i() {
            return this.nextParkedWorker != a.f4788B;
        }

        private final void k() {
            if (this.f4804t == 0) {
                this.f4804t = System.nanoTime() + a.this.f4794s;
            }
            LockSupport.parkNanos(a.this.f4794s);
            if (System.nanoTime() - this.f4804t >= 0) {
                this.f4804t = 0L;
                t();
            }
        }

        private final h l() {
            if (j(2) == 0) {
                h hVar = (h) a.this.f4796u.e();
                return hVar != null ? hVar : (h) a.this.f4797v.e();
            }
            h hVar2 = (h) a.this.f4797v.e();
            return hVar2 != null ? hVar2 : (h) a.this.f4796u.e();
        }

        private final void m() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (a.this.isTerminated() || this.f4803s == d.TERMINATED) {
                        break loop0;
                    }
                    h hVarE = e(this.f4807w);
                    if (hVarE != null) {
                        this.f4805u = 0L;
                        b(hVarE);
                        break;
                    }
                    this.f4807w = false;
                    if (this.f4805u == 0) {
                        q();
                    } else {
                        if (z10) {
                            r(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f4805u);
                            this.f4805u = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            r(d.TERMINATED);
        }

        private final boolean p() {
            long j10;
            if (this.f4803s == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterB = a.B();
            do {
                j10 = atomicLongFieldUpdaterB.get(aVar);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!a.B().compareAndSet(aVar, j10, j10 - 4398046511104L));
            this.f4803s = d.CPU_ACQUIRED;
            return true;
        }

        private final void q() {
            if (!i()) {
                a.this.S(this);
                return;
            }
            f4800y.set(this, -1);
            while (i() && f4800y.get(this) == -1 && !a.this.isTerminated() && this.f4803s != d.TERMINATED) {
                r(d.PARKING);
                Thread.interrupted();
                k();
            }
        }

        private final h s(int i10) {
            int i11 = (int) (a.B().get(a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iJ = j(i11);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iJ++;
                if (iJ > i11) {
                    iJ = 1;
                }
                c cVar = (c) aVar.f4798w.b(iJ);
                if (cVar != null && cVar != this) {
                    long jR = cVar.f4801q.r(i10, this.f4802r);
                    if (jR == -1) {
                        p026bb.D d10 = this.f4802r;
                        h hVar = (h) d10.f27317q;
                        d10.f27317q = null;
                        return hVar;
                    }
                    if (jR > 0) {
                        jMin = Math.min(jMin, jR);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.f4805u = jMin;
            return null;
        }

        private final void t() {
            a aVar = a.this;
            synchronized (aVar.f4798w) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (a.B().get(aVar) & 2097151)) <= aVar.f4792q) {
                        return;
                    }
                    if (f4800y.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        n(0);
                        aVar.T(this, i10, 0);
                        int andDecrement = (int) (a.B().getAndDecrement(aVar) & 2097151);
                        if (andDecrement != i10) {
                            Object objB = aVar.f4798w.b(andDecrement);
                            n.d(objB);
                            c cVar = (c) objB;
                            aVar.f4798w.c(i10, cVar);
                            cVar.n(i10);
                            aVar.T(cVar, andDecrement, i10);
                        }
                        aVar.f4798w.c(andDecrement, null);
                        Ma.D d10 = Ma.D.f10906a;
                        this.f4803s = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final h e(boolean z10) {
            return p() ? c(z10) : d();
        }

        public final int f() {
            return this.indexInArray;
        }

        public final Object g() {
            return this.nextParkedWorker;
        }

        public final int j(int i10) {
            int i11 = this.f4806v;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f4806v = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & Integer.MAX_VALUE) % i10;
        }

        public final void n(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f4795t);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void o(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean r(d dVar) {
            d dVar2 = this.f4803s;
            boolean z10 = dVar2 == d.CPU_ACQUIRED;
            if (z10) {
                a.B().addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f4803s = dVar;
            }
            return z10;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m();
        }

        public c(a aVar, int i10) {
            this();
            n(i10);
        }
    }
}
