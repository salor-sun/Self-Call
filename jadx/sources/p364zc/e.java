package p364zc;

import Cc.A;
import Cc.AbstractC0703a;
import Cc.AbstractC0704b;
import Cc.AbstractC0712j;
import Cc.B;
import Cc.C;
import Cc.P;
import Cc.w;
import Ma.AbstractC1151c;
import Ma.D;
import Ma.q;
import Ma.r;
import Na.AbstractC1199u;
import Qa.i;
import Sa.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p012ab.o;
import p026bb.AbstractC1954l;
import p026bb.n;
import p125ib.g;
import p336xc.AbstractC3161q;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;
import p336xc.a1;

/* JADX INFO: loaded from: classes2.dex */
public class e implements g {
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f46154q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Function1 f46155r;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final o f46156s;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f46147t = AtomicLongFieldUpdater.newUpdater(e.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f46148u = AtomicLongFieldUpdater.newUpdater(e.class, "receivers$volatile");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f46149v = AtomicLongFieldUpdater.newUpdater(e.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f46150w = AtomicLongFieldUpdater.newUpdater(e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f46151x = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f46152y = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f46153z = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f46145A = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f46146B = AtomicReferenceFieldUpdater.newUpdater(e.class, Object.class, "closeHandler$volatile");

    private final class a implements i, a1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Object f46157q = f.f46175p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private C3157o f46158r;

        public a() {
        }

        private final Object f(m mVar, int i10, long j10, Qa.e eVar) throws Throwable {
            Boolean boolA;
            m mVarO;
            e eVar2 = e.this;
            C3157o c3157oB = AbstractC3161q.b(Ra.b.c(eVar));
            try {
                this.f46158r = c3157oB;
                try {
                    Object objV0 = eVar2.V0(mVar, i10, j10, this);
                    if (objV0 != f.f46172m) {
                        o oVarA = null;
                        if (objV0 == f.f46174o) {
                            if (j10 < eVar2.d0()) {
                                mVar.c();
                            }
                            m mVar2 = (m) e.X().get(eVar2);
                            while (true) {
                                if (eVar2.l0()) {
                                    h();
                                    break;
                                }
                                long andIncrement = e.Y().getAndIncrement(eVar2);
                                int i11 = f.f46161b;
                                long j11 = andIncrement / ((long) i11);
                                int i12 = (int) (andIncrement % ((long) i11));
                                if (mVar2.f2601c != j11) {
                                    mVarO = eVar2.O(j11, mVar2);
                                    if (mVarO == null) {
                                    }
                                } else {
                                    mVarO = mVar2;
                                }
                                Object objV1 = eVar2.V0(mVarO, i12, andIncrement, this);
                                if (objV1 == f.f46172m) {
                                    eVar2.F0(this, mVarO, i12);
                                    break;
                                }
                                if (objV1 == f.f46174o) {
                                    if (andIncrement < eVar2.d0()) {
                                        mVarO.c();
                                    }
                                    mVar2 = mVarO;
                                } else {
                                    if (objV1 == f.f46173n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    mVarO.c();
                                    this.f46157q = objV1;
                                    this.f46158r = null;
                                    boolA = Sa.b.a(true);
                                    Function1 function1 = eVar2.f46155r;
                                    if (function1 != null) {
                                        oVarA = eVar2.A(function1, objV1);
                                    }
                                }
                            }
                        } else {
                            mVar.c();
                            this.f46157q = objV0;
                            this.f46158r = null;
                            boolA = Sa.b.a(true);
                            Function1 function2 = eVar2.f46155r;
                            if (function2 != null) {
                                oVarA = eVar2.A(function2, objV0);
                            }
                        }
                        c3157oB.I(boolA, oVarA);
                        break;
                    }
                    eVar2.F0(this, mVar, i10);
                    Object objW = c3157oB.w();
                    if (objW == Ra.b.e()) {
                        h.c(eVar);
                    }
                    return objW;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    c3157oB.R();
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        private final boolean g() throws Throwable {
            this.f46157q = f.z();
            Throwable thT = e.this.T();
            if (thT == null) {
                return false;
            }
            throw C.a(thT);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            C3157o c3157o = this.f46158r;
            n.d(c3157o);
            this.f46158r = null;
            this.f46157q = f.z();
            Throwable thT = e.this.T();
            if (thT == null) {
                q.a aVar = q.f10928r;
                c3157o.H(q.b(Boolean.FALSE));
            } else {
                q.a aVar2 = q.f10928r;
                c3157o.H(q.b(r.a(thT)));
            }
        }

        @Override // p364zc.i
        public Object a(Qa.e eVar) throws Throwable {
            m mVarO;
            boolean zG = true;
            if (this.f46157q == f.f46175p || this.f46157q == f.z()) {
                e eVar2 = e.this;
                m mVar = (m) e.X().get(eVar2);
                while (!eVar2.l0()) {
                    long andIncrement = e.Y().getAndIncrement(eVar2);
                    int i10 = f.f46161b;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (mVar.f2601c != j10) {
                        mVarO = eVar2.O(j10, mVar);
                        if (mVarO == null) {
                            continue;
                        }
                    } else {
                        mVarO = mVar;
                    }
                    Object objV0 = eVar2.V0(mVarO, i11, andIncrement, null);
                    if (objV0 == f.f46172m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objV0 == f.f46174o) {
                        if (andIncrement < eVar2.d0()) {
                            mVarO.c();
                        }
                        mVar = mVarO;
                    } else {
                        if (objV0 == f.f46173n) {
                            return f(mVarO, i11, andIncrement, eVar);
                        }
                        mVarO.c();
                        this.f46157q = objV0;
                    }
                }
                zG = g();
            }
            return Sa.b.a(zG);
        }

        @Override // p336xc.a1
        public void c(A a10, int i10) {
            C3157o c3157o = this.f46158r;
            if (c3157o != null) {
                c3157o.c(a10, i10);
            }
        }

        public final boolean i(Object obj) {
            C3157o c3157o = this.f46158r;
            n.d(c3157o);
            this.f46158r = null;
            this.f46157q = obj;
            Boolean bool = Boolean.TRUE;
            e eVar = e.this;
            Function1 function1 = eVar.f46155r;
            return f.B(c3157o, bool, function1 != null ? eVar.A(function1, obj) : null);
        }

        public final void j() {
            C3157o c3157o = this.f46158r;
            n.d(c3157o);
            this.f46158r = null;
            this.f46157q = f.z();
            Throwable thT = e.this.T();
            if (thT == null) {
                q.a aVar = q.f10928r;
                c3157o.H(q.b(Boolean.FALSE));
            } else {
                q.a aVar2 = q.f10928r;
                c3157o.H(q.b(r.a(thT)));
            }
        }

        @Override // p364zc.i
        public Object next() throws Throwable {
            Object obj = this.f46157q;
            if (obj == f.f46175p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f46157q = f.f46175p;
            if (obj != f.z()) {
                return obj;
            }
            throw C.a(e.this.W());
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements o {
        b(Object obj) {
            super(3, obj, e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        public final void J(Throwable th, Object obj, i iVar) {
            ((e) this.f27342r).w0(th, obj, iVar);
        }

        @Override // p012ab.o
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
            J((Throwable) obj, obj2, (i) obj3);
            return D.f10906a;
        }
    }

    public e(int i10, Function1 function1) {
        this.f46154q = i10;
        this.f46155r = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = f.A(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = R();
        m mVar = new m(0L, null, this, 3);
        this.sendSegment$volatile = mVar;
        this.receiveSegment$volatile = mVar;
        if (q0()) {
            mVar = f.f46160a;
            n.e(mVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar;
        this.f46156s = function1 != null ? new o() { // from class: zc.b
            @Override // p012ab.o
            public final Object r(Object obj, Object obj2, Object obj3) {
                e eVar = this.f46140q;
                android.support.v4.media.session.b.a(obj);
                return e.D0(eVar, null, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = f.f46178s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final o A(final Function1 function1, final Object obj) {
        return new o() { // from class: zc.c
            @Override // p012ab.o
            public final Object r(Object obj2, Object obj3, Object obj4) {
                return e.C(function1, obj, (Throwable) obj2, obj3, (i) obj4);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A0(Object obj, InterfaceC3153m interfaceC3153m) {
        Function1 function1 = this.f46155r;
        if (function1 != null) {
            w.a(function1, obj, interfaceC3153m.a());
        }
        Throwable thA0 = a0();
        q.a aVar = q.f10928r;
        interfaceC3153m.H(q.b(r.a(thA0)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g B(Function1 function1) {
        return new b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D C(Function1 function1, Object obj, Throwable th, Object obj2, i iVar) {
        w.a(function1, obj, iVar);
        return D.f10906a;
    }

    private final boolean D(long j10) {
        return j10 < R() || j10 < Z() + ((long) this.f46154q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o D0(final e eVar, final Fc.a aVar, Object obj, final Object obj2) {
        return new o(obj2, eVar, aVar) { // from class: zc.d

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public final /* synthetic */ Object f46143q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public final /* synthetic */ e f46144r;

            @Override // p012ab.o
            public final Object r(Object obj3, Object obj4, Object obj5) {
                return e.E0(this.f46143q, this.f46144r, null, (Throwable) obj3, obj4, (i) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D E0(Object obj, e eVar, Fc.a aVar, Throwable th, Object obj2, i iVar) {
        if (obj != f.z()) {
            w.a(eVar.f46155r, obj, aVar.a());
        }
        return D.f10906a;
    }

    private final void F(m mVar, long j10) {
        Object objB = AbstractC0712j.b(null, 1, null);
        loop0: while (mVar != null) {
            for (int i10 = f.f46161b - 1; -1 < i10; i10--) {
                if ((mVar.f2601c * ((long) f.f46161b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = mVar.B(i10);
                    if (objB2 != null && objB2 != f.f46164e) {
                        if (!(objB2 instanceof x)) {
                            if (!(objB2 instanceof a1)) {
                                break;
                            }
                            if (mVar.v(i10, objB2, f.z())) {
                                objB = AbstractC0712j.c(objB, objB2);
                                mVar.C(i10, true);
                                break;
                            }
                        } else {
                            if (mVar.v(i10, objB2, f.z())) {
                                objB = AbstractC0712j.c(objB, ((x) objB2).f46192a);
                                mVar.C(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar.v(i10, objB2, f.z())) {
                            mVar.t();
                            break;
                        }
                    }
                }
            }
            mVar = (m) mVar.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                K0((a1) objB);
                return;
            }
            n.e(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                K0((a1) arrayList.get(size));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(a1 a1Var, m mVar, int i10) {
        C0();
        a1Var.c(mVar, i10);
    }

    private final m G() {
        Object obj = f46153z.get(this);
        m mVar = (m) f46151x.get(this);
        if (mVar.f2601c > ((m) obj).f2601c) {
            obj = mVar;
        }
        m mVar2 = (m) f46152y.get(this);
        if (mVar2.f2601c > ((m) obj).f2601c) {
            obj = mVar2;
        }
        return (m) AbstractC0703a.b((AbstractC0704b) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G0(a1 a1Var, m mVar, int i10) {
        a1Var.c(mVar, i10 + f.f46161b);
    }

    static /* synthetic */ Object H0(e eVar, Qa.e eVar2) throws Throwable {
        m mVar;
        m mVar2 = (m) X().get(eVar);
        while (!eVar.l0()) {
            long andIncrement = Y().getAndIncrement(eVar);
            int i10 = f.f46161b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (mVar2.f2601c != j10) {
                m mVarO = eVar.O(j10, mVar2);
                if (mVarO == null) {
                    continue;
                } else {
                    mVar = mVarO;
                }
            } else {
                mVar = mVar2;
            }
            e eVar3 = eVar;
            Object objV0 = eVar3.V0(mVar, i11, andIncrement, null);
            if (objV0 == f.f46172m) {
                throw new IllegalStateException("unexpected");
            }
            if (objV0 != f.f46174o) {
                if (objV0 == f.f46173n) {
                    return eVar3.I0(mVar, i11, andIncrement, eVar2);
                }
                mVar.c();
                return objV0;
            }
            if (andIncrement < eVar3.d0()) {
                mVar.c();
            }
            eVar = eVar3;
            mVar2 = mVar;
        }
        throw C.a(eVar.W());
    }

    private final void I(long j10) {
        J0(J(j10));
    }

    private final Object I0(m mVar, int i10, long j10, Qa.e eVar) {
        o oVar;
        m mVar2;
        C3157o c3157oB = AbstractC3161q.b(Ra.b.c(eVar));
        try {
            Object objV0 = V0(mVar, i10, j10, c3157oB);
            if (objV0 != f.f46172m) {
                if (objV0 == f.f46174o) {
                    if (j10 < d0()) {
                        mVar.c();
                    }
                    m mVar3 = (m) X().get(this);
                    while (true) {
                        if (l0()) {
                            y0(c3157oB);
                            break;
                        }
                        long andIncrement = Y().getAndIncrement(this);
                        int i11 = f.f46161b;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (mVar3.f2601c != j11) {
                            m mVarO = O(j11, mVar3);
                            if (mVarO != null) {
                                mVar2 = mVarO;
                            }
                        } else {
                            mVar2 = mVar3;
                        }
                        objV0 = V0(mVar2, i12, andIncrement, c3157oB);
                        m mVar4 = mVar2;
                        if (objV0 == f.f46172m) {
                            C3157o c3157o = c3157oB != null ? c3157oB : null;
                            if (c3157o == null) {
                                break;
                            }
                            F0(c3157o, mVar4, i12);
                            break;
                        }
                        if (objV0 == f.f46174o) {
                            if (andIncrement < d0()) {
                                mVar4.c();
                            }
                            mVar3 = mVar4;
                        } else {
                            if (objV0 == f.f46173n) {
                                throw new IllegalStateException("unexpected");
                            }
                            mVar4.c();
                            Function1 function1 = this.f46155r;
                            oVar = (o) (function1 != null ? B(function1) : null);
                        }
                    }
                } else {
                    mVar.c();
                    Function1 function2 = this.f46155r;
                    oVar = (o) (function2 != null ? B(function2) : null);
                }
                c3157oB.I(objV0, oVar);
                break;
            }
            F0(c3157oB, mVar, i10);
            Object objW = c3157oB.w();
            if (objW == Ra.b.e()) {
                h.c(eVar);
            }
            return objW;
        } catch (Throwable th) {
            c3157oB.R();
            throw th;
        }
    }

    private final m J(long j10) {
        m mVarG = G();
        if (p0()) {
            long jR0 = r0(mVarG);
            if (jR0 != -1) {
                L(jR0);
            }
        }
        F(mVarG, j10);
        return mVarG;
    }

    private final void J0(m mVar) {
        Function1 function1 = this.f46155r;
        P pB = null;
        Object objB = AbstractC0712j.b(null, 1, null);
        loop0: do {
            for (int i10 = f.f46161b - 1; -1 < i10; i10--) {
                long j10 = (mVar.f2601c * ((long) f.f46161b)) + ((long) i10);
                while (true) {
                    Object objB2 = mVar.B(i10);
                    if (objB2 == f.f46168i) {
                        break loop0;
                    }
                    if (objB2 != f.f46163d) {
                        if (objB2 != f.f46164e && objB2 != null) {
                            if (!(objB2 instanceof a1) && !(objB2 instanceof x)) {
                                if (objB2 != f.f46166g && objB2 != f.f46165f) {
                                    if (objB2 != f.f46166g) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < Z()) {
                                    break loop0;
                                }
                                a1 a1Var = objB2 instanceof x ? ((x) objB2).f46192a : (a1) objB2;
                                if (mVar.v(i10, objB2, f.z())) {
                                    if (function1 != null) {
                                        pB = w.b(function1, mVar.A(i10), pB);
                                    }
                                    objB = AbstractC0712j.c(objB, a1Var);
                                    mVar.w(i10);
                                    mVar.t();
                                    break;
                                }
                            }
                        } else {
                            if (mVar.v(i10, objB2, f.z())) {
                                mVar.t();
                                break;
                            }
                        }
                    } else {
                        if (j10 < Z()) {
                            break loop0;
                        }
                        if (mVar.v(i10, objB2, f.z())) {
                            if (function1 != null) {
                                pB = w.b(function1, mVar.A(i10), pB);
                            }
                            mVar.w(i10);
                            mVar.t();
                            break;
                        }
                    }
                }
            }
            mVar = (m) mVar.h();
        } while (mVar != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                n.e(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    L0((a1) arrayList.get(size));
                }
            } else {
                L0((a1) objB);
            }
        }
        if (pB != null) {
            throw pB;
        }
    }

    private final void K() {
        n0();
    }

    private final void K0(a1 a1Var) {
        M0(a1Var, true);
    }

    private final void L0(a1 a1Var) {
        M0(a1Var, false);
    }

    private final void M() {
        if (q0()) {
            return;
        }
        m mVar = (m) f46153z.get(this);
        while (true) {
            long andIncrement = f46149v.getAndIncrement(this);
            int i10 = f.f46161b;
            long j10 = andIncrement / ((long) i10);
            if (d0() <= andIncrement) {
                if (mVar.f2601c < j10 && mVar.f() != null) {
                    v0(j10, mVar);
                }
                h0(this, 0L, 1, null);
                return;
            }
            if (mVar.f2601c != j10) {
                m mVarN = N(j10, mVar, andIncrement);
                if (mVarN == null) {
                    continue;
                } else {
                    mVar = mVarN;
                }
            }
            if (T0(mVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                h0(this, 0L, 1, null);
                return;
            }
            h0(this, 0L, 1, null);
        }
    }

    private final void M0(a1 a1Var, boolean z10) {
        if (a1Var instanceof InterfaceC3153m) {
            Qa.e eVar = (Qa.e) a1Var;
            q.a aVar = q.f10928r;
            eVar.H(q.b(r.a(z10 ? W() : a0())));
        } else {
            if (a1Var instanceof a) {
                ((a) a1Var).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + a1Var).toString());
        }
    }

    private final m N(long j10, m mVar, long j11) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46153z;
        Function2 function2 = (Function2) f.y();
        loop0: while (true) {
            objC = AbstractC0703a.c(mVar, j10, function2);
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
        if (B.c(objC)) {
            K();
            v0(j10, mVar);
            h0(this, 0L, 1, null);
            return null;
        }
        m mVar2 = (m) B.b(objC);
        if (mVar2.f2601c <= j10) {
            return mVar2;
        }
        long j12 = mVar2.f2601c;
        int i10 = f.f46161b;
        if (f46149v.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            g0((mVar2.f2601c * ((long) i10)) - j11);
        } else {
            h0(this, 0L, 1, null);
        }
        return null;
    }

    static /* synthetic */ Object N0(e eVar, Object obj, Qa.e eVar2) {
        m mVar;
        m mVar2 = (m) b0().get(eVar);
        while (true) {
            long andIncrement = c0().getAndIncrement(eVar);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zO0 = eVar.o0(andIncrement);
            int i10 = f.f46161b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (mVar2.f2601c != j11) {
                m mVarP = eVar.P(j11, mVar2);
                if (mVarP != null) {
                    mVar = mVarP;
                } else if (zO0) {
                    Object objZ0 = eVar.z0(obj, eVar2);
                    if (objZ0 != Ra.b.e()) {
                        break;
                    }
                    return objZ0;
                }
            } else {
                mVar = mVar2;
            }
            e eVar3 = eVar;
            Object obj2 = obj;
            int iX0 = eVar3.X0(mVar, i11, obj2, j10, null, zO0);
            if (iX0 == 0) {
                mVar.c();
                break;
            }
            if (iX0 != 1) {
                if (iX0 == 2) {
                    if (!zO0) {
                        break;
                    }
                    mVar.t();
                    Object objZ1 = eVar3.z0(obj2, eVar2);
                    if (objZ1 != Ra.b.e()) {
                        break;
                    }
                    return objZ1;
                }
                if (iX0 == 3) {
                    Object objO0 = eVar3.O0(mVar, i11, obj2, j10, eVar2);
                    if (objO0 != Ra.b.e()) {
                        break;
                    }
                    return objO0;
                }
                if (iX0 == 4) {
                    if (j10 < eVar3.Z()) {
                        mVar.c();
                    }
                    Object objZ2 = eVar3.z0(obj2, eVar2);
                    if (objZ2 != Ra.b.e()) {
                        break;
                    }
                    return objZ2;
                }
                if (iX0 == 5) {
                    mVar.c();
                }
                eVar = eVar3;
                mVar2 = mVar;
                obj = obj2;
            } else {
                break;
            }
        }
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m O(long j10, m mVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46152y;
        Function2 function2 = (Function2) f.y();
        loop0: while (true) {
            objC = AbstractC0703a.c(mVar, j10, function2);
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
        if (B.c(objC)) {
            K();
            if (mVar.f2601c * ((long) f.f46161b) < d0()) {
                mVar.c();
            }
            return null;
        }
        m mVar2 = (m) B.b(objC);
        if (!q0() && j10 <= R() / ((long) f.f46161b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f46153z;
            while (true) {
                A a11 = (A) atomicReferenceFieldUpdater2.get(this);
                if (a11.f2601c >= mVar2.f2601c || !mVar2.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, a11, mVar2)) {
                    if (!a11.p()) {
                        break;
                    }
                    a11.n();
                    break;
                }
                if (mVar2.p()) {
                    mVar2.n();
                }
            }
        }
        long j11 = mVar2.f2601c;
        if (j11 <= j10) {
            return mVar2;
        }
        int i10 = f.f46161b;
        Z0(j11 * ((long) i10));
        if (mVar2.f2601c * ((long) i10) < d0()) {
            mVar2.c();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x010a  */
    private final Object O0(m mVar, int i10, Object obj, long j10, Qa.e eVar) {
        Object objB;
        Object objW;
        m mVarP;
        C3157o c3157oB = AbstractC3161q.b(Ra.b.c(eVar));
        try {
            int iX0 = X0(mVar, i10, obj, j10, c3157oB, false);
            if (iX0 == 0) {
                mVar.c();
                q.a aVar = q.f10928r;
                objB = q.b(D.f10906a);
            } else {
                if (iX0 != 1) {
                    if (iX0 != 2) {
                        if (iX0 != 4) {
                            String str = "unexpected";
                            if (iX0 != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            mVar.c();
                            m mVar2 = (m) b0().get(this);
                            while (true) {
                                long andIncrement = c0().getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zO0 = o0(andIncrement);
                                int i11 = f.f46161b;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                str = str;
                                if (mVar2.f2601c != j12) {
                                    mVarP = P(j12, mVar2);
                                    if (mVarP == null) {
                                        if (zO0) {
                                        }
                                    }
                                } else {
                                    mVarP = mVar2;
                                }
                                int iX1 = X0(mVarP, i12, obj, j11, c3157oB, zO0);
                                if (iX1 == 0) {
                                    mVarP.c();
                                    q.a aVar2 = q.f10928r;
                                    objB = q.b(D.f10906a);
                                } else if (iX1 == 1) {
                                    q.a aVar3 = q.f10928r;
                                    objB = q.b(D.f10906a);
                                } else if (iX1 == 2) {
                                    if (!zO0) {
                                        C3157o c3157o = c3157oB != null ? c3157oB : null;
                                        if (c3157o == null) {
                                            break;
                                        }
                                        G0(c3157o, mVarP, i12);
                                        break;
                                    }
                                    mVarP.t();
                                } else {
                                    if (iX1 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iX1 != 4) {
                                        if (iX1 == 5) {
                                            mVarP.c();
                                        }
                                        mVar2 = mVarP;
                                    } else if (j11 < Z()) {
                                        mVarP.c();
                                    }
                                }
                            }
                        } else if (j10 < Z()) {
                            mVar.c();
                        }
                        A0(obj, c3157oB);
                        break;
                    } else {
                        G0(c3157oB, mVar, i10);
                    }
                    objW = c3157oB.w();
                    if (objW == Ra.b.e()) {
                        h.c(eVar);
                    }
                    if (objW == Ra.b.e()) {
                        return objW;
                    }
                    return D.f10906a;
                }
                q.a aVar4 = q.f10928r;
                objB = q.b(D.f10906a);
            }
            c3157oB.H(objB);
            objW = c3157oB.w();
            if (objW == Ra.b.e()) {
                h.c(eVar);
            }
            if (objW == Ra.b.e()) {
                return objW;
            }
            return D.f10906a;
        } catch (Throwable th) {
            c3157oB.R();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m P(long j10, m mVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46151x;
        Function2 function2 = (Function2) f.y();
        loop0: while (true) {
            objC = AbstractC0703a.c(mVar, j10, function2);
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
        if (B.c(objC)) {
            K();
            if (mVar.f2601c * ((long) f.f46161b) < Z()) {
                mVar.c();
            }
            return null;
        }
        m mVar2 = (m) B.b(objC);
        long j11 = mVar2.f2601c;
        if (j11 <= j10) {
            return mVar2;
        }
        int i10 = f.f46161b;
        a1(j11 * ((long) i10));
        if (mVar2.f2601c * ((long) i10) < Z()) {
            mVar2.c();
        }
        return null;
    }

    private final boolean P0(long j10) {
        if (o0(j10)) {
            return false;
        }
        return !D(j10 & 1152921504606846975L);
    }

    private final boolean Q0(Object obj, Object obj2) {
        if (obj instanceof a) {
            n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (obj instanceof InterfaceC3153m) {
            n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC3153m interfaceC3153m = (InterfaceC3153m) obj;
            Function1 function1 = this.f46155r;
            return f.B(interfaceC3153m, obj2, (o) (function1 != null ? B(function1) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    private final long R() {
        return f46149v.get(this);
    }

    private final boolean R0(Object obj, m mVar, int i10) {
        if (obj instanceof InterfaceC3153m) {
            n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return f.C((InterfaceC3153m) obj, D.f10906a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    private final boolean T0(m mVar, int i10, long j10) {
        Object objB = mVar.B(i10);
        if (!(objB instanceof a1) || j10 < f46148u.get(this) || !mVar.v(i10, objB, f.f46166g)) {
            return U0(mVar, i10, j10);
        }
        if (R0(objB, mVar, i10)) {
            mVar.F(i10, f.f46163d);
            return true;
        }
        mVar.F(i10, f.f46169j);
        mVar.C(i10, false);
        return false;
    }

    private final boolean U0(m mVar, int i10, long j10) {
        while (true) {
            Object objB = mVar.B(i10);
            if (objB instanceof a1) {
                if (j10 < f46148u.get(this)) {
                    if (mVar.v(i10, objB, new x((a1) objB))) {
                        return true;
                    }
                } else if (mVar.v(i10, objB, f.f46166g)) {
                    if (R0(objB, mVar, i10)) {
                        mVar.F(i10, f.f46163d);
                        return true;
                    }
                    mVar.F(i10, f.f46169j);
                    mVar.C(i10, false);
                    return false;
                }
            } else {
                if (objB == f.f46169j) {
                    return false;
                }
                if (objB == null) {
                    if (mVar.v(i10, objB, f.f46164e)) {
                        return true;
                    }
                } else {
                    if (objB == f.f46163d || objB == f.f46167h || objB == f.f46168i || objB == f.f46170k || objB == f.z()) {
                        return true;
                    }
                    if (objB != f.f46165f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object V0(m mVar, int i10, long j10, Object obj) {
        Object objB = mVar.B(i10);
        if (objB == null) {
            if (j10 >= (f46147t.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return f.f46173n;
                }
                if (mVar.v(i10, objB, obj)) {
                    M();
                    return f.f46172m;
                }
            }
        } else if (objB == f.f46163d && mVar.v(i10, objB, f.f46168i)) {
            M();
            return mVar.D(i10);
        }
        return W0(mVar, i10, j10, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable W() {
        Throwable thT = T();
        return thT == null ? new p("Channel was closed") : thT;
    }

    private final Object W0(m mVar, int i10, long j10, Object obj) {
        while (true) {
            Object objB = mVar.B(i10);
            if (objB == null || objB == f.f46164e) {
                if (j10 < (f46147t.get(this) & 1152921504606846975L)) {
                    if (mVar.v(i10, objB, f.f46167h)) {
                        M();
                        return f.f46174o;
                    }
                } else {
                    if (obj == null) {
                        return f.f46173n;
                    }
                    if (mVar.v(i10, objB, obj)) {
                        M();
                        return f.f46172m;
                    }
                }
            } else {
                if (objB != f.f46163d) {
                    if (objB != f.f46169j && objB != f.f46167h) {
                        if (objB == f.z()) {
                            M();
                            return f.f46174o;
                        }
                        if (objB != f.f46166g && mVar.v(i10, objB, f.f46165f)) {
                            boolean z10 = objB instanceof x;
                            if (z10) {
                                objB = ((x) objB).f46192a;
                            }
                            if (R0(objB, mVar, i10)) {
                                mVar.F(i10, f.f46168i);
                                M();
                                return mVar.D(i10);
                            }
                            mVar.F(i10, f.f46169j);
                            mVar.C(i10, false);
                            if (z10) {
                                M();
                            }
                            return f.f46174o;
                        }
                    }
                    return f.f46174o;
                }
                if (mVar.v(i10, objB, f.f46168i)) {
                    M();
                    return mVar.D(i10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater X() {
        return f46152y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int X0(m mVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        mVar.G(i10, obj);
        if (z10) {
            return Y0(mVar, i10, obj, j10, obj2, z10);
        }
        Object objB = mVar.B(i10);
        if (objB == null) {
            if (D(j10)) {
                if (mVar.v(i10, null, f.f46163d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.v(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objB instanceof a1) {
            mVar.w(i10);
            if (Q0(objB, obj)) {
                mVar.F(i10, f.f46168i);
                B0();
                return 0;
            }
            if (mVar.x(i10, f.f46170k) == f.f46170k) {
                return 5;
            }
            mVar.C(i10, true);
            return 5;
        }
        return Y0(mVar, i10, obj, j10, obj2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater Y() {
        return f46148u;
    }

    private final int Y0(m mVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object objB = mVar.B(i10);
            if (objB == null) {
                if (!D(j10) || z10) {
                    if (z10) {
                        if (mVar.v(i10, null, f.f46169j)) {
                            mVar.C(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (mVar.v(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (mVar.v(i10, null, f.f46163d)) {
                    return 1;
                }
            } else {
                if (objB != f.f46164e) {
                    if (objB == f.f46170k) {
                        mVar.w(i10);
                        return 5;
                    }
                    if (objB == f.f46167h) {
                        mVar.w(i10);
                        return 5;
                    }
                    if (objB == f.z()) {
                        mVar.w(i10);
                        K();
                        return 4;
                    }
                    mVar.w(i10);
                    if (objB instanceof x) {
                        objB = ((x) objB).f46192a;
                    }
                    if (Q0(objB, obj)) {
                        mVar.F(i10, f.f46168i);
                        B0();
                        return 0;
                    }
                    if (mVar.x(i10, f.f46170k) != f.f46170k) {
                        mVar.C(i10, true);
                    }
                    return 5;
                }
                if (mVar.v(i10, objB, f.f46163d)) {
                    return 1;
                }
            }
        }
    }

    private final void Z0(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46148u;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            long j12 = j10;
            if (f46148u.compareAndSet(this, j11, j12)) {
                return;
            } else {
                j10 = j12;
            }
        }
    }

    private final void a1(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46147t;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!f46147t.compareAndSet(this, j11, f.w(j12, (int) (j11 >> 60))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater b0() {
        return f46151x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater c0() {
        return f46147t;
    }

    private final void g0(long j10) {
        if ((f46150w.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f46150w.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void h0(e eVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        eVar.g0(j10);
    }

    private final void i0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46146B;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? f.f46176q : f.f46177r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).c(T());
    }

    private final boolean j0(m mVar, int i10, long j10) {
        Object objB;
        do {
            objB = mVar.B(i10);
            if (objB != null && objB != f.f46164e) {
                if (objB == f.f46163d) {
                    return true;
                }
                if (objB == f.f46169j || objB == f.z() || objB == f.f46168i || objB == f.f46167h) {
                    return false;
                }
                if (objB == f.f46166g) {
                    return true;
                }
                return objB != f.f46165f && j10 == Z();
            }
        } while (!mVar.v(i10, objB, f.f46167h));
        M();
        return false;
    }

    private final boolean k0(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            J(j10 & 1152921504606846975L);
            return (z10 && f0()) ? false : true;
        }
        if (i10 == 3) {
            I(j10 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }

    private final boolean m0(long j10) {
        return k0(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean o0(long j10) {
        return k0(j10, false);
    }

    private final boolean q0() {
        long jR = R();
        return jR == 0 || jR == Long.MAX_VALUE;
    }

    private final long r0(m mVar) {
        do {
            int i10 = f.f46161b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (mVar.f2601c * ((long) f.f46161b)) + ((long) i10);
                    if (j10 >= Z()) {
                        while (true) {
                            Object objB = mVar.B(i10);
                            if (objB != null && objB != f.f46164e) {
                                if (objB != f.f46163d) {
                                    break;
                                }
                                return j10;
                            }
                            if (mVar.v(i10, objB, f.z())) {
                                mVar.t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            mVar = (m) mVar.h();
        } while (mVar != null);
        return -1L;
    }

    private final void s0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46147t;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, f.w(1152921504606846975L & j10, 1)));
    }

    private final void t0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46147t;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, f.w(1152921504606846975L & j10, 3)));
    }

    private final void u0() {
        long j10;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46147t;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jW = f.w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jW = f.w(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jW));
    }

    private final void v0(long j10, m mVar) {
        m mVar2;
        m mVar3;
        while (mVar.f2601c < j10 && (mVar3 = (m) mVar.f()) != null) {
            mVar = mVar3;
        }
        while (true) {
            if (!mVar.k() || (mVar2 = (m) mVar.f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f46153z;
                while (true) {
                    A a10 = (A) atomicReferenceFieldUpdater.get(this);
                    if (a10.f2601c >= mVar.f2601c) {
                        return;
                    }
                    if (!mVar.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, a10, mVar)) {
                        if (a10.p()) {
                            a10.n();
                            return;
                        }
                        return;
                    } else if (mVar.p()) {
                        mVar.n();
                    }
                }
            } else {
                mVar = mVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0(Throwable th, Object obj, i iVar) {
        Function1 function1 = this.f46155r;
        n.d(function1);
        w.a(function1, obj, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y0(InterfaceC3153m interfaceC3153m) {
        q.a aVar = q.f10928r;
        interfaceC3153m.H(q.b(r.a(W())));
    }

    private final Object z0(Object obj, Qa.e eVar) {
        P pC;
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        Function1 function1 = this.f46155r;
        if (function1 == null || (pC = w.c(function1, obj, null, 2, null)) == null) {
            Throwable thA0 = a0();
            q.a aVar = q.f10928r;
            c3157o.H(q.b(r.a(thA0)));
        } else {
            AbstractC1151c.a(pC, a0());
            q.a aVar2 = q.f10928r;
            c3157o.H(q.b(r.a(pC)));
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            h.c(eVar);
        }
        return objW == Ra.b.e() ? objW : D.f10906a;
    }

    public boolean E(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return H(th, true);
    }

    protected boolean H(Throwable th, boolean z10) {
        if (z10) {
            s0();
        }
        boolean zA = androidx.concurrent.futures.b.a(f46145A, this, f.f46178s, th);
        if (z10) {
            t0();
        } else {
            u0();
        }
        K();
        x0();
        if (zA) {
            i0();
        }
        return zA;
    }

    protected final void L(long j10) {
        m mVarO;
        P pC;
        m mVar = (m) f46152y.get(this);
        while (true) {
            long j11 = f46148u.get(this);
            if (j10 < Math.max(((long) this.f46154q) + j11, R())) {
                return;
            }
            if (f46148u.compareAndSet(this, j11, 1 + j11)) {
                int i10 = f.f46161b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (mVar.f2601c != j12) {
                    mVarO = O(j12, mVar);
                    if (mVarO == null) {
                        continue;
                    }
                } else {
                    mVarO = mVar;
                }
                Object objV0 = V0(mVarO, i11, j11, null);
                if (objV0 != f.f46174o) {
                    mVarO.c();
                    Function1 function1 = this.f46155r;
                    if (function1 != null && (pC = w.c(function1, objV0, null, 2, null)) != null) {
                        throw pC;
                    }
                } else if (j11 < d0()) {
                    mVarO.c();
                }
                mVar = mVarO;
            }
        }
    }

    protected final Object S0(Object obj) {
        m mVarP;
        Object obj2 = f.f46163d;
        m mVar = (m) b0().get(this);
        while (true) {
            long andIncrement = c0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zO0 = o0(andIncrement);
            int i10 = f.f46161b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (mVar.f2601c != j11) {
                mVarP = P(j11, mVar);
                if (mVarP == null) {
                    if (zO0) {
                        return k.f46184b.a(a0());
                    }
                }
            } else {
                mVarP = mVar;
            }
            Object obj3 = obj;
            int iX0 = X0(mVarP, i11, obj3, j10, obj2, zO0);
            mVar = mVarP;
            if (iX0 == 0) {
                mVar.c();
                return k.f46184b.c(D.f10906a);
            }
            if (iX0 == 1) {
                return k.f46184b.c(D.f10906a);
            }
            if (iX0 == 2) {
                if (zO0) {
                    mVar.t();
                    return k.f46184b.a(a0());
                }
                a1 a1Var = obj2 instanceof a1 ? (a1) obj2 : null;
                if (a1Var != null) {
                    G0(a1Var, mVar, i11);
                }
                L((mVar.f2601c * ((long) i10)) + ((long) i11));
                return k.f46184b.c(D.f10906a);
            }
            if (iX0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iX0 == 4) {
                if (j10 < Z()) {
                    mVar.c();
                }
                return k.f46184b.a(a0());
            }
            if (iX0 == 5) {
                mVar.c();
            }
            obj = obj3;
        }
    }

    protected final Throwable T() {
        return (Throwable) f46145A.get(this);
    }

    public final long Z() {
        return f46148u.get(this);
    }

    protected final Throwable a0() {
        Throwable thT = T();
        return thT == null ? new q("Channel was closed") : thT;
    }

    public final void b1(long j10) {
        e eVar = this;
        if (eVar.q0()) {
            return;
        }
        while (eVar.R() <= j10) {
            eVar = this;
        }
        int i10 = f.f46162c;
        for (int i11 = 0; i11 < i10; i11++) {
            long jR = eVar.R();
            if (jR == (4611686018427387903L & f46150w.get(eVar)) && jR == eVar.R()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f46150w;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(eVar);
            if (atomicLongFieldUpdater.compareAndSet(eVar, j11, f.v(j11 & 4611686018427387903L, true))) {
                break;
            } else {
                eVar = this;
            }
        }
        while (true) {
            long jR2 = eVar.R();
            long j12 = f46150w.get(eVar);
            long j13 = j12 & 4611686018427387903L;
            boolean z10 = (4611686018427387904L & j12) != 0;
            if (jR2 == j13 && jR2 == eVar.R()) {
                break;
            }
            if (z10) {
                eVar = this;
            } else {
                eVar = this;
                f46150w.compareAndSet(eVar, j12, f.v(j13, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f46150w;
        while (true) {
            long j14 = atomicLongFieldUpdater2.get(eVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(eVar, j14, f.v(j14 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            eVar = this;
        }
    }

    @Override // p364zc.w
    public Object c(Object obj, Qa.e eVar) {
        return N0(this, obj, eVar);
    }

    @Override // p364zc.w
    public Object d(Object obj) {
        m mVar;
        if (P0(f46147t.get(this))) {
            return k.f46184b.b();
        }
        Object obj2 = f.f46169j;
        m mVar2 = (m) b0().get(this);
        while (true) {
            long andIncrement = c0().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zO0 = o0(andIncrement);
            int i10 = f.f46161b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (mVar2.f2601c != j11) {
                m mVarP = P(j11, mVar2);
                if (mVarP != null) {
                    mVar = mVarP;
                } else if (zO0) {
                    return k.f46184b.a(a0());
                }
            } else {
                mVar = mVar2;
            }
            int iX0 = X0(mVar, i11, obj, j10, obj2, zO0);
            mVar2 = mVar;
            if (iX0 == 0) {
                mVar2.c();
                return k.f46184b.c(D.f10906a);
            }
            if (iX0 == 1) {
                return k.f46184b.c(D.f10906a);
            }
            if (iX0 == 2) {
                if (zO0) {
                    mVar2.t();
                    return k.f46184b.a(a0());
                }
                a1 a1Var = obj2 instanceof a1 ? (a1) obj2 : null;
                if (a1Var != null) {
                    G0(a1Var, mVar2, i11);
                }
                mVar2.t();
                return k.f46184b.b();
            }
            if (iX0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iX0 == 4) {
                if (j10 < Z()) {
                    mVar2.c();
                }
                return k.f46184b.a(a0());
            }
            if (iX0 == 5) {
                mVar2.c();
            }
            obj = obj;
        }
    }

    public final long d0() {
        return f46147t.get(this) & 1152921504606846975L;
    }

    public final boolean f0() {
        while (true) {
            m mVarO = (m) f46152y.get(this);
            long jZ = Z();
            if (d0() <= jZ) {
                return false;
            }
            int i10 = f.f46161b;
            long j10 = jZ / ((long) i10);
            if (mVarO.f2601c == j10 || (mVarO = O(j10, mVarO)) != null) {
                mVarO.c();
                if (j0(mVarO, (int) (jZ % ((long) i10)), jZ)) {
                    return true;
                }
                f46148u.compareAndSet(this, jZ, 1 + jZ);
            } else if (((m) f46152y.get(this)).f2601c < j10) {
                return false;
            }
        }
    }

    @Override // p364zc.v
    public Object g(Qa.e eVar) {
        return H0(this, eVar);
    }

    @Override // p364zc.v
    public Object h() {
        m mVarO;
        long j10 = f46148u.get(this);
        long j11 = f46147t.get(this);
        if (m0(j11)) {
            return k.f46184b.a(T());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return k.f46184b.b();
        }
        Object obj = f.f46170k;
        m mVar = (m) X().get(this);
        while (!l0()) {
            long andIncrement = Y().getAndIncrement(this);
            int i10 = f.f46161b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (mVar.f2601c != j12) {
                mVarO = O(j12, mVar);
                if (mVarO == null) {
                    continue;
                }
            } else {
                mVarO = mVar;
            }
            Object objV0 = V0(mVarO, i11, andIncrement, obj);
            if (objV0 == f.f46172m) {
                a1 a1Var = obj instanceof a1 ? (a1) obj : null;
                if (a1Var != null) {
                    F0(a1Var, mVarO, i11);
                }
                b1(andIncrement);
                mVarO.t();
                return k.f46184b.b();
            }
            if (objV0 != f.f46174o) {
                if (objV0 == f.f46173n) {
                    throw new IllegalStateException("unexpected");
                }
                mVarO.c();
                return k.f46184b.c(objV0);
            }
            if (andIncrement < d0()) {
                mVarO.c();
            }
            mVar = mVarO;
        }
        return k.f46184b.a(T());
    }

    @Override // p364zc.w
    public boolean i(Throwable th) {
        return H(th, false);
    }

    @Override // p364zc.v
    public i iterator() {
        return new a();
    }

    @Override // p364zc.v
    public final void j(CancellationException cancellationException) {
        E(cancellationException);
    }

    public boolean l0() {
        return m0(f46147t.get(this));
    }

    public boolean n0() {
        return o0(f46147t.get(this));
    }

    protected boolean p0() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f46147t.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f46154q + ',');
        sb2.append("data=[");
        int i11 = 0;
        boolean z10 = true;
        List listO = AbstractC1199u.o(f46152y.get(this), f46151x.get(this), f46153z.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((m) obj) != f.f46160a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((m) next).f2601c;
            do {
                Object next2 = it.next();
                long j11 = ((m) next2).f2601c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long jZ = Z();
        long jD0 = d0();
        loop2: while (true) {
            int i12 = f.f46161b;
            int i13 = i11;
            while (i13 < i12) {
                long j12 = (mVar.f2601c * ((long) f.f46161b)) + ((long) i13);
                if (j12 >= jD0 && j12 >= jZ) {
                    break loop2;
                }
                Object objB = mVar.B(i13);
                Object objA = mVar.A(i13);
                boolean z11 = z10;
                if (objB instanceof InterfaceC3153m) {
                    string = (j12 >= jZ || j12 < jD0) ? (j12 >= jD0 || j12 < jZ) ? "cont" : "send" : "receive";
                } else if (objB instanceof x) {
                    string = "EB(" + objB + ')';
                } else if (n.c(objB, f.f46165f) || n.c(objB, f.f46166g)) {
                    string = "resuming_sender";
                } else {
                    if (objB != null && !n.c(objB, f.f46164e) && !n.c(objB, f.f46168i) && !n.c(objB, f.f46167h) && !n.c(objB, f.f46170k) && !n.c(objB, f.f46169j) && !n.c(objB, f.z())) {
                        string = objB.toString();
                    }
                    i13++;
                    z10 = z11;
                }
                if (objA != null) {
                    sb2.append('(' + string + ',' + objA + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
                z10 = z11;
            }
            boolean z12 = z10;
            mVar = (m) mVar.f();
            if (mVar == null) {
                break;
            }
            z10 = z12;
            i11 = 0;
        }
        if (p308vc.q.l1(sb2) == ',') {
            n.f(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    protected void B0() {
    }

    protected void C0() {
    }

    protected void x0() {
    }
}
