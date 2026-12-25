package Q;

import Na.AbstractC1199u;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: Q.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1241w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f13262b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static C1236q f13265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f13266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final C1234o f13267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final N f13268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static List f13269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static List f13270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C1221b f13271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AbstractC1231l f13272l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static O.a f13273m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function1 f13261a = new Function1() { // from class: Q.t
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return AbstractC1241w.N((C1236q) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final O.p f13263c = new O.p();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f13264d = new Object();

    static {
        C1236q.a aVar = C1236q.f13244u;
        f13265e = aVar.a();
        long j10 = 1;
        f13266f = r.c(1) + j10;
        f13267g = new C1234o();
        f13268h = new N();
        f13269i = AbstractC1199u.l();
        f13270j = AbstractC1199u.l();
        long j11 = f13266f;
        f13266f = j10 + j11;
        C1221b c1221b = new C1221b(j11, aVar.a());
        f13265e = f13265e.z(c1221b.i());
        f13271k = c1221b;
        f13272l = c1221b;
        f13273m = new O.a(0);
    }

    public static final C1236q E(C1236q c1236q, long j10, long j11) {
        while (p026bb.n.i(j10, j11) < 0) {
            c1236q = c1236q.z(j10);
            j10 += (long) 1;
        }
        return c1236q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0095 A[Catch: all -> 0x008b, LOOP:1: B:30:0x005b->B:42:0x0095, LOOP_END, TryCatch #2 {all -> 0x008b, blocks: (B:25:0x004c, B:27:0x0051, B:30:0x005b, B:32:0x006b, B:34:0x0077, B:36:0x0080, B:39:0x008d, B:42:0x0095, B:43:0x0098), top: B:54:0x004c }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0098 A[EDGE_INSN: B:58:0x0098->B:43:0x0098 BREAK  A[LOOP:1: B:30:0x005b->B:42:0x0095], SYNTHETIC] */
    public static final Object F(Function1 function1) {
        p225q.P pE;
        Object objH0;
        C1221b c1221b = f13271k;
        synchronized (O()) {
            try {
                pE = c1221b.E();
                if (pE != null) {
                    f13273m.a(1);
                }
                objH0 = h0(c1221b, function1);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pE != null) {
            try {
                List list = f13269i;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Function2) list.get(i10)).w(I.f.a(pE), c1221b);
                }
                f13273m.a(-1);
            } catch (Throwable th2) {
                f13273m.a(-1);
                throw th2;
            }
        }
        synchronized (O()) {
            try {
                H();
                if (pE != null) {
                    Object[] objArr = pE.f41724b;
                    long[] jArr = pE.f41723a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j10 = jArr[i11];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((255 & j10) < 128) {
                                        b0((V) objArr[(i11 << 3) + i13]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                }
                                if (i11 != length) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                    Ma.D d10 = Ma.D.f10906a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return objH0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G() {
        F(f13261a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H() {
        N n10 = f13268h;
        int iE = n10.e();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= iE) {
                break;
            }
            O.x xVar = n10.f()[i10];
            Object obj = xVar != null ? xVar.get() : null;
            if (obj != null && a0((V) obj)) {
                if (i11 != i10) {
                    n10.f()[i11] = xVar;
                    n10.d()[i11] = n10.d()[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < iE; i12++) {
            n10.f()[i12] = null;
            n10.d()[i12] = 0;
        }
        if (i11 != iE) {
            n10.g(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC1231l I(AbstractC1231l abstractC1231l, Function1 function1, boolean z10) {
        boolean z11 = abstractC1231l instanceof C1223d;
        if (z11 || abstractC1231l == null) {
            return new Z(z11 ? (C1223d) abstractC1231l : null, function1, null, false, z10);
        }
        return new a0(abstractC1231l, function1, false, z10);
    }

    static /* synthetic */ AbstractC1231l J(AbstractC1231l abstractC1231l, Function1 function1, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return I(abstractC1231l, function1, z10);
    }

    public static final X K(X x10) {
        X xD0;
        AbstractC1231l.a aVar = AbstractC1231l.f13229e;
        AbstractC1231l abstractC1231lC = aVar.c();
        X xD1 = d0(x10, abstractC1231lC.i(), abstractC1231lC.f());
        if (xD1 != null) {
            return xD1;
        }
        synchronized (O()) {
            AbstractC1231l abstractC1231lC2 = aVar.c();
            xD0 = d0(x10, abstractC1231lC2.i(), abstractC1231lC2.f());
        }
        if (xD0 != null) {
            return xD0;
        }
        c0();
        throw new Ma.g();
    }

    public static final X L(X x10, AbstractC1231l abstractC1231l) {
        X xD0;
        X xD1 = d0(x10, abstractC1231l.i(), abstractC1231l.f());
        if (xD1 != null) {
            return xD1;
        }
        synchronized (O()) {
            xD0 = d0(x10, abstractC1231l.i(), abstractC1231l.f());
        }
        if (xD0 != null) {
            return xD0;
        }
        c0();
        throw new Ma.g();
    }

    public static final AbstractC1231l M() {
        AbstractC1231l abstractC1231l = (AbstractC1231l) f13263c.a();
        return abstractC1231l == null ? f13271k : abstractC1231l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D N(C1236q c1236q) {
        return Ma.D.f10906a;
    }

    public static final Object O() {
        return f13264d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 P(final Function1 function1, final Function1 function2, boolean z10) {
        if (!z10) {
            function2 = null;
        }
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1() { // from class: Q.s
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return AbstractC1241w.R(function1, function2, obj);
            }
        };
    }

    static /* synthetic */ Function1 Q(Function1 function1, Function1 function2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return P(function1, function2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D R(Function1 function1, Function1 function2, Object obj) {
        function1.c(obj);
        function2.c(obj);
        return Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1 S(final Function1 function1, final Function1 function2) {
        if (function1 == null || function2 == null || function1 == function2) {
            return function1 == null ? function2 : function1;
        }
        return new Function1() { // from class: Q.u
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return AbstractC1241w.T(function1, function2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D T(Function1 function1, Function1 function2, Object obj) {
        function1.c(obj);
        function2.c(obj);
        return Ma.D.f10906a;
    }

    public static final X U(X x10, V v10) {
        X xL0 = l0(v10);
        if (xL0 != null) {
            xL0.h(Long.MAX_VALUE);
            return xL0;
        }
        X xD = x10.d(Long.MAX_VALUE);
        xD.g(v10.x());
        p026bb.n.e(xD, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        v10.z(xD);
        p026bb.n.e(xD, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return xD;
    }

    public static final X V(X x10, V v10, AbstractC1231l abstractC1231l) {
        X xW;
        synchronized (O()) {
            xW = W(x10, v10, abstractC1231l);
        }
        return xW;
    }

    private static final X W(X x10, V v10, AbstractC1231l abstractC1231l) {
        X xU = U(x10, v10);
        xU.c(x10);
        xU.h(abstractC1231l.i());
        return xU;
    }

    public static final void X(AbstractC1231l abstractC1231l, V v10) {
        abstractC1231l.w(abstractC1231l.j() + 1);
        Function1 function1K = abstractC1231l.k();
        if (function1K != null) {
            function1K.c(v10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map Y(long j10, C1223d c1223d, C1236q c1236q) {
        long[] jArr;
        Map map;
        C1236q c1236q2;
        long[] jArr2;
        Map map2;
        int i10;
        p225q.P pE = c1223d.E();
        Map map3 = null;
        if (pE == null) {
            return null;
        }
        C1236q c1236qY = c1223d.f().z(c1223d.i()).y(c1223d.F());
        Object[] objArr = pE.f41724b;
        long[] jArr3 = pE.f41723a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i11 = 0;
        while (true) {
            long j11 = jArr3[i11];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((255 & j11) < 128) {
                        V v10 = (V) objArr[(i11 << 3) + i14];
                        map2 = map3;
                        X x10 = v10.x();
                        i10 = i12;
                        X xD0 = d0(x10, j10, c1236q);
                        if (xD0 == null) {
                            jArr2 = jArr3;
                        } else {
                            jArr2 = jArr3;
                            X xD1 = d0(x10, j10, c1236qY);
                            if (xD1 != null && !p026bb.n.c(xD0, xD1)) {
                                X xD2 = d0(x10, c1223d.i(), c1223d.f());
                                if (xD2 == null) {
                                    c0();
                                    throw new Ma.g();
                                }
                                X xS = v10.s(xD1, xD0, xD2);
                                if (xS == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(xD0, xS);
                                map4 = map4;
                            }
                        }
                    } else {
                        jArr2 = jArr3;
                        map2 = map3;
                        i10 = i12;
                    }
                    j11 >>= i10;
                    i14++;
                    j10 = j10;
                    map3 = map2;
                    i12 = i10;
                    jArr3 = jArr2;
                    c1236qY = c1236qY;
                }
                jArr = jArr3;
                map = map3;
                c1236q2 = c1236qY;
                if (i13 != i12) {
                    return map4;
                }
            } else {
                jArr = jArr3;
                map = map3;
                c1236q2 = c1236qY;
            }
            if (i11 == length) {
                return map4;
            }
            i11++;
            map3 = map;
            jArr3 = jArr;
            c1236qY = c1236q2;
        }
    }

    public static final X Z(X x10, V v10, AbstractC1231l abstractC1231l, X x11) {
        X xU;
        if (abstractC1231l.h()) {
            abstractC1231l.p(v10);
        }
        long jI = abstractC1231l.i();
        if (x11.f() == jI) {
            return x11;
        }
        synchronized (O()) {
            xU = U(x10, v10);
        }
        xU.h(jI);
        if (x11.f() != r.c(1)) {
            abstractC1231l.p(v10);
        }
        return xU;
    }

    private static final boolean a0(V v10) {
        X x10;
        long jE = f13267g.e(f13266f);
        X x11 = null;
        X x12 = null;
        int i10 = 0;
        for (X x13 = v10.x(); x13 != null; x13 = x13.e()) {
            long jF = x13.f();
            if (jF != f13262b) {
                if (p026bb.n.i(jF, jE) >= 0) {
                    i10++;
                } else if (x11 == null) {
                    i10++;
                    x11 = x13;
                } else {
                    if (p026bb.n.i(x13.f(), x11.f()) < 0) {
                        x10 = x11;
                        x11 = x13;
                    } else {
                        x10 = x13;
                    }
                    if (x12 == null) {
                        x12 = v10.x();
                        X x14 = x12;
                        while (true) {
                            if (x12 == null) {
                                x12 = x14;
                                break;
                            }
                            if (p026bb.n.i(x12.f(), jE) >= 0) {
                                break;
                            }
                            if (p026bb.n.i(x14.f(), x12.f()) < 0) {
                                x14 = x12;
                            }
                            x12 = x12.e();
                        }
                    }
                    x11.h(f13262b);
                    x11.c(x12);
                    x11 = x10;
                }
            }
        }
        return i10 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(V v10) {
        if (a0(v10)) {
            f13268h.a(v10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void c0() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final X d0(X x10, long j10, C1236q c1236q) {
        X x11 = null;
        while (x10 != null) {
            if (n0(x10, j10, c1236q) && (x11 == null || p026bb.n.i(x11.f(), x10.f()) < 0)) {
                x11 = x10;
            }
            x10 = x10.e();
        }
        if (x11 != null) {
            return x11;
        }
        return null;
    }

    public static final X e0(X x10, V v10) {
        X xD0;
        AbstractC1231l.a aVar = AbstractC1231l.f13229e;
        AbstractC1231l abstractC1231lC = aVar.c();
        Function1 function1G = abstractC1231lC.g();
        if (function1G != null) {
            function1G.c(v10);
        }
        X xD1 = d0(x10, abstractC1231lC.i(), abstractC1231lC.f());
        if (xD1 != null) {
            return xD1;
        }
        synchronized (O()) {
            AbstractC1231l abstractC1231lC2 = aVar.c();
            X x11 = v10.x();
            p026bb.n.e(x11, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            xD0 = d0(x11, abstractC1231lC2.i(), abstractC1231lC2.f());
            if (xD0 == null) {
                c0();
                throw new Ma.g();
            }
        }
        return xD0;
    }

    public static final void f0(int i10) {
        f13267g.f(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void g0() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h0(C1221b c1221b, Function1 function1) {
        long jI = c1221b.i();
        Object objC = function1.c(f13265e.r(jI));
        long j10 = f13266f;
        f13266f = ((long) 1) + j10;
        f13265e = f13265e.r(jI);
        c1221b.v(j10);
        c1221b.u(f13265e);
        c1221b.w(0);
        c1221b.Q(null);
        c1221b.q();
        f13265e = f13265e.z(j10);
        return objC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC1231l i0(final Function1 function1) {
        return (AbstractC1231l) F(new Function1() { // from class: Q.v
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return AbstractC1241w.j0(function1, (C1236q) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AbstractC1231l j0(Function1 function1, C1236q c1236q) {
        AbstractC1231l abstractC1231l = (AbstractC1231l) function1.c(c1236q);
        synchronized (O()) {
            f13265e = f13265e.z(abstractC1231l.i());
            Ma.D d10 = Ma.D.f10906a;
        }
        return abstractC1231l;
    }

    public static final int k0(long j10, C1236q c1236q) {
        int iA;
        long jX = c1236q.x(j10);
        synchronized (O()) {
            iA = f13267g.a(jX);
        }
        return iA;
    }

    private static final X l0(V v10) {
        long jE = f13267g.e(f13266f) - ((long) 1);
        C1236q c1236qA = C1236q.f13244u.a();
        X x10 = null;
        for (X x11 = v10.x(); x11 != null; x11 = x11.e()) {
            if (x11.f() != f13262b) {
                if (n0(x11, jE, c1236qA)) {
                    if (x10 == null) {
                        x10 = x11;
                    } else if (p026bb.n.i(x11.f(), x10.f()) >= 0) {
                        return x10;
                    }
                }
            }
            return x11;
        }
        return null;
    }

    private static final boolean m0(long j10, long j11, C1236q c1236q) {
        return (j11 == f13262b || p026bb.n.i(j11, j10) > 0 || c1236q.s(j11)) ? false : true;
    }

    private static final boolean n0(X x10, long j10, C1236q c1236q) {
        return m0(j10, x10.f(), c1236q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(AbstractC1231l abstractC1231l) {
        long jE;
        if (f13265e.s(abstractC1231l.i())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Snapshot is not open: snapshotId=");
        sb2.append(abstractC1231l.i());
        sb2.append(", disposed=");
        sb2.append(abstractC1231l.e());
        sb2.append(", applied=");
        C1223d c1223d = abstractC1231l instanceof C1223d ? (C1223d) abstractC1231l : null;
        sb2.append(c1223d != null ? Boolean.valueOf(c1223d.D()) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (O()) {
            jE = f13267g.e(-1L);
        }
        sb2.append(jE);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final X p0(X x10, V v10, AbstractC1231l abstractC1231l) {
        X xD0;
        if (abstractC1231l.h()) {
            abstractC1231l.p(v10);
        }
        long jI = abstractC1231l.i();
        X xD1 = d0(x10, jI, abstractC1231l.f());
        if (xD1 == null) {
            c0();
            throw new Ma.g();
        }
        if (xD1.f() == abstractC1231l.i()) {
            return xD1;
        }
        synchronized (O()) {
            xD0 = d0(v10.x(), jI, abstractC1231l.f());
            if (xD0 == null) {
                c0();
                throw new Ma.g();
            }
            if (xD0.f() != jI) {
                xD0 = W(xD0, v10, abstractC1231l);
            }
        }
        p026bb.n.e(xD0, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (xD1.f() != r.c(1)) {
            abstractC1231l.p(v10);
        }
        return xD0;
    }
}
