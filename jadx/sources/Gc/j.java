package Gc;

import Cc.A;
import Cc.AbstractC0703a;
import Cc.B;
import Ma.D;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.AbstractC1954l;
import p026bb.n;
import p336xc.AbstractC3161q;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;
import p336xc.a1;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f6436c = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f6437d = AtomicLongFieldUpdater.newUpdater(j.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f6438e = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f6439f = AtomicLongFieldUpdater.newUpdater(j.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f6440g = AtomicIntegerFieldUpdater.newUpdater(j.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f6442b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* synthetic */ class a extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final a f6443z = new a();

        a() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m J(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J(((Number) obj).longValue(), (m) obj2);
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements Function2 {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public static final b f6444z = new b();

        b() {
            super(2, l.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        public final m J(long j10, m mVar) {
            return l.j(j10, mVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            return J(((Number) obj).longValue(), (m) obj2);
        }
    }

    public j(int i10, int i11) {
        this.f6441a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        m mVar = new m(0L, null, 2);
        this.head$volatile = mVar;
        this.tail$volatile = mVar;
        this._availablePermits$volatile = i10 - i11;
        this.f6442b = new o() { // from class: Gc.i
            @Override // p012ab.o
            public final Object r(Object obj, Object obj2, Object obj3) {
                return j.s(this.f6435q, (Throwable) obj, (D) obj2, (Qa.i) obj3);
            }
        };
    }

    private final Object i(Qa.e eVar) {
        C3157o c3157oB = AbstractC3161q.b(Ra.b.c(eVar));
        try {
            if (!j(c3157oB)) {
                h(c3157oB);
            }
            Object objW = c3157oB.w();
            if (objW == Ra.b.e()) {
                Sa.h.c(eVar);
            }
            return objW == Ra.b.e() ? objW : D.f10906a;
        } catch (Throwable th) {
            c3157oB.R();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j(a1 a1Var) {
        Object objC;
        m mVar = (m) f6438e.get(this);
        long andIncrement = f6439f.getAndIncrement(this);
        a aVar = a.f6443z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6438e;
        long j10 = andIncrement / ((long) l.f6450f);
        loop0: while (true) {
            objC = AbstractC0703a.c(mVar, j10, aVar);
            if (!B.c(objC)) {
                A aB = B.b(objC);
                while (true) {
                    A a10 = (A) atomicReferenceFieldUpdater.get(this);
                    if (a10.f2601c >= aB.f2601c) {
                        break loop0;
                    }
                    if (!aB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, a10, aB)) {
                        if (!a10.p()) {
                            break loop0;
                        }
                        a10.n();
                        break loop0;
                    }
                    if (aB.p()) {
                        aB.n();
                    }
                }
            } else {
                break;
            }
        }
        m mVar2 = (m) B.b(objC);
        int i10 = (int) (andIncrement % ((long) l.f6450f));
        if (p364zc.l.a(mVar2.v(), i10, null, a1Var)) {
            a1Var.c(mVar2, i10);
            return true;
        }
        if (!p364zc.l.a(mVar2.v(), i10, l.f6446b, l.f6447c)) {
            return false;
        }
        if (a1Var instanceof InterfaceC3153m) {
            n.e(a1Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((InterfaceC3153m) a1Var).I(D.f10906a, this.f6442b);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + a1Var).toString());
    }

    private final void k() {
        int i10;
        do {
            i10 = f6440g.get(this);
            if (i10 <= this.f6441a) {
                return;
            }
        } while (!f6440g.compareAndSet(this, i10, this.f6441a));
    }

    private final int l() {
        int andDecrement;
        do {
            andDecrement = f6440g.getAndDecrement(this);
        } while (andDecrement > this.f6441a);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D s(j jVar, Throwable th, D d10, Qa.i iVar) {
        jVar.a();
        return D.f10906a;
    }

    private final boolean u(Object obj) {
        if (!(obj instanceof InterfaceC3153m)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        InterfaceC3153m interfaceC3153m = (InterfaceC3153m) obj;
        Object objU = interfaceC3153m.U(D.f10906a, null, this.f6442b);
        if (objU == null) {
            return false;
        }
        interfaceC3153m.V(objU);
        return true;
    }

    private final boolean v() {
        Object objC;
        m mVar = (m) f6436c.get(this);
        long andIncrement = f6437d.getAndIncrement(this);
        long j10 = andIncrement / ((long) l.f6450f);
        b bVar = b.f6444z;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6436c;
        loop0: while (true) {
            objC = AbstractC0703a.c(mVar, j10, bVar);
            if (B.c(objC)) {
                break;
            }
            A aB = B.b(objC);
            while (true) {
                A a10 = (A) atomicReferenceFieldUpdater.get(this);
                if (a10.f2601c >= aB.f2601c) {
                    break loop0;
                }
                if (!aB.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, a10, aB)) {
                    if (!a10.p()) {
                        break loop0;
                    }
                    a10.n();
                    break loop0;
                }
                if (aB.p()) {
                    aB.n();
                }
            }
        }
        m mVar2 = (m) B.b(objC);
        mVar2.c();
        if (mVar2.f2601c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) l.f6450f));
        Object andSet = mVar2.v().getAndSet(i10, l.f6446b);
        if (andSet != null) {
            if (andSet == l.f6449e) {
                return false;
            }
            return u(andSet);
        }
        int i11 = l.f6445a;
        for (int i12 = 0; i12 < i11; i12++) {
            if (mVar2.v().get(i10) == l.f6447c) {
                return true;
            }
        }
        return !p364zc.l.a(mVar2.v(), i10, l.f6446b, l.f6448d);
    }

    public final void a() {
        do {
            int andIncrement = f6440g.getAndIncrement(this);
            if (andIncrement >= this.f6441a) {
                k();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f6441a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!v());
    }

    public final Object b(Qa.e eVar) {
        if (l() > 0) {
            return D.f10906a;
        }
        Object objI = i(eVar);
        return objI == Ra.b.e() ? objI : D.f10906a;
    }

    protected final void h(InterfaceC3153m interfaceC3153m) {
        while (l() <= 0) {
            n.e(interfaceC3153m, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (j((a1) interfaceC3153m)) {
                return;
            }
        }
        interfaceC3153m.I(D.f10906a, this.f6442b);
    }

    public final int m() {
        return Math.max(f6440g.get(this), 0);
    }

    public final boolean t() {
        while (true) {
            int i10 = f6440g.get(this);
            if (i10 > this.f6441a) {
                k();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f6440g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}
