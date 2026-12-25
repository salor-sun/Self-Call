package Q;

import G.S0;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p225q.c0;

/* JADX INFO: renamed from: Q.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1223d extends AbstractC1231l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f13208p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f13209q = 8;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f13210r = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Function1 f13211g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Function1 f13212h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f13213i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p225q.P f13214j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f13215k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C1236q f13216l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int[] f13217m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f13218n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f13219o;

    /* JADX INFO: renamed from: Q.d$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1223d(long j10, C1236q c1236q, Function1 function1, Function1 function2) {
        super(j10, c1236q, null);
        this.f13211g = function1;
        this.f13212h = function2;
        this.f13216l = C1236q.f13244u.a();
        this.f13217m = f13210r;
        this.f13218n = 1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[LOOP:0: B:7:0x001e->B:24:0x007c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x007f A[EDGE_INSN: B:28:0x007f->B:25:0x007f BREAK  A[LOOP:0: B:7:0x001e->B:24:0x007c], SYNTHETIC] */
    private final void A() {
        p225q.P pE = E();
        if (pE != null) {
            S();
            Q(null);
            long jI = i();
            Object[] objArr = pE.f41724b;
            long[] jArr = pE.f41723a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                for (X x10 = ((V) objArr[(i10 << 3) + i12]).x(); x10 != null; x10 = x10.e()) {
                                    if (x10.f() == jI || AbstractC1199u.b0(this.f13216l, Long.valueOf(x10.f()))) {
                                        x10.h(AbstractC1241w.f13262b);
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        b();
    }

    private final void O() {
        int length = this.f13217m.length;
        for (int i10 = 0; i10 < length; i10++) {
            AbstractC1241w.f0(this.f13217m[i10]);
        }
    }

    private final void S() {
        if (this.f13219o) {
            S0.b("Unsupported operation on a snapshot that has been applied");
        }
    }

    private final void T() {
        if (!this.f13219o || ((AbstractC1231l) this).f13234d >= 0) {
            return;
        }
        S0.b("Unsupported operation on a disposed or applied snapshot");
    }

    public final void B() {
        long j10;
        K(i());
        Ma.D d10 = Ma.D.f10906a;
        if (D() || e()) {
            return;
        }
        long jI = i();
        synchronized (AbstractC1241w.O()) {
            long j11 = AbstractC1241w.f13266f;
            j10 = 1;
            AbstractC1241w.f13266f += j10;
            v(j11);
            AbstractC1241w.f13265e = AbstractC1241w.f13265e.z(i());
        }
        u(AbstractC1241w.E(f(), jI + j10, i()));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017a A[EDGE_INSN: B:102:0x017a->B:77:0x017a BREAK  A[LOOP:4: B:66:0x014b->B:76:0x0177], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x0138 A[Catch: all -> 0x012d, LOOP:2: B:48:0x0105->B:60:0x0138, LOOP_END, TryCatch #1 {all -> 0x012d, blocks: (B:43:0x00e9, B:45:0x00f9, B:48:0x0105, B:50:0x0111, B:52:0x011b, B:54:0x0121, B:57:0x0130, B:63:0x0141, B:66:0x014b, B:68:0x0155, B:70:0x015f, B:72:0x0165, B:73:0x016f, B:76:0x0177, B:77:0x017a, B:79:0x017e, B:81:0x0185, B:82:0x0191, B:60:0x0138), top: B:92:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x013b  */
    /* JADX WARN: Code duplicated, block: B:75:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0177 A[Catch: all -> 0x012d, LOOP:4: B:66:0x014b->B:76:0x0177, LOOP_END, TryCatch #1 {all -> 0x012d, blocks: (B:43:0x00e9, B:45:0x00f9, B:48:0x0105, B:50:0x0111, B:52:0x011b, B:54:0x0121, B:57:0x0130, B:63:0x0141, B:66:0x014b, B:68:0x0155, B:70:0x015f, B:72:0x0165, B:73:0x016f, B:76:0x0177, B:77:0x017a, B:79:0x017e, B:81:0x0185, B:82:0x0191, B:60:0x0138), top: B:92:0x00e9 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x013f A[EDGE_INSN: B:97:0x013f->B:62:0x013f BREAK  A[LOOP:2: B:48:0x0105->B:60:0x0138], SYNTHETIC] */
    public AbstractC1233n C() {
        Map mapY;
        List list;
        p225q.P pE;
        long j10;
        long j11;
        p225q.P pE2 = E();
        if (pE2 != null) {
            C1221b c1221b = AbstractC1241w.f13271k;
            mapY = AbstractC1241w.Y(c1221b.i(), this, AbstractC1241w.f13265e.r(c1221b.i()));
        } else {
            mapY = null;
        }
        List listL = AbstractC1199u.l();
        synchronized (AbstractC1241w.O()) {
            try {
                AbstractC1241w.o0(this);
                if (pE2 == null || pE2.c() == 0) {
                    c();
                    C1221b c1221b2 = AbstractC1241w.f13271k;
                    p225q.P pE3 = c1221b2.E();
                    AbstractC1241w.h0(c1221b2, AbstractC1241w.f13261a);
                    if (pE3 == null || !pE3.e()) {
                        list = listL;
                        pE = null;
                    } else {
                        list = AbstractC1241w.f13269i;
                        pE = pE3;
                    }
                } else {
                    C1221b c1221b3 = AbstractC1241w.f13271k;
                    AbstractC1233n abstractC1233nJ = J(AbstractC1241w.f13266f, pE2, mapY, AbstractC1241w.f13265e.r(c1221b3.i()));
                    if (!p026bb.n.c(abstractC1233nJ, AbstractC1233n.b.f13237a)) {
                        return abstractC1233nJ;
                    }
                    c();
                    pE = c1221b3.E();
                    AbstractC1241w.h0(c1221b3, AbstractC1241w.f13261a);
                    Q(null);
                    c1221b3.Q(null);
                    list = AbstractC1241w.f13269i;
                }
                Ma.D d10 = Ma.D.f10906a;
                this.f13219o = true;
                if (pE != null) {
                    Set setA = I.f.a(pE);
                    if (!setA.isEmpty()) {
                        int size = list.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            ((Function2) list.get(i10)).w(setA, this);
                        }
                    }
                }
                if (pE2 != null && pE2.e()) {
                    Set setA2 = I.f.a(pE2);
                    int size2 = list.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((Function2) list.get(i11)).w(setA2, this);
                    }
                }
                R.b.c(this, pE2);
                synchronized (AbstractC1241w.O()) {
                    try {
                        r();
                        AbstractC1241w.H();
                        if (pE != null) {
                            Object[] objArr = pE.f41724b;
                            long[] jArr = pE.f41723a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i12 = 0;
                                j10 = 128;
                                while (true) {
                                    long j12 = jArr[i12];
                                    j11 = 255;
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i12 != length) {
                                            break;
                                            break;
                                        }
                                        i12++;
                                    } else {
                                        int i13 = 8 - ((~(i12 - length)) >>> 31);
                                        for (int i14 = 0; i14 < i13; i14++) {
                                            if ((j12 & 255) < 128) {
                                                AbstractC1241w.b0((V) objArr[(i12 << 3) + i14]);
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i13 != 8) {
                                            break;
                                        }
                                        if (i12 != length) {
                                            break;
                                        }
                                        i12++;
                                    }
                                }
                            } else {
                                j10 = 128;
                                j11 = 255;
                            }
                        } else {
                            j10 = 128;
                            j11 = 255;
                        }
                        if (pE2 != null) {
                            Object[] objArr2 = pE2.f41724b;
                            long[] jArr2 = pE2.f41723a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i15 = 0;
                                while (true) {
                                    long j13 = jArr2[i15];
                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i15 != length2) {
                                            break;
                                            break;
                                        }
                                        i15++;
                                    } else {
                                        int i16 = 8 - ((~(i15 - length2)) >>> 31);
                                        for (int i17 = 0; i17 < i16; i17++) {
                                            if ((j13 & j11) < j10) {
                                                AbstractC1241w.b0((V) objArr2[(i15 << 3) + i17]);
                                            }
                                            j13 >>= 8;
                                        }
                                        if (i16 != 8) {
                                            break;
                                        }
                                        if (i15 != length2) {
                                            break;
                                        }
                                        i15++;
                                    }
                                }
                            }
                        }
                        List list2 = this.f13215k;
                        if (list2 != null) {
                            int size3 = list2.size();
                            for (int i18 = 0; i18 < size3; i18++) {
                                AbstractC1241w.b0((V) list2.get(i18));
                            }
                        }
                        this.f13215k = null;
                        Ma.D d11 = Ma.D.f10906a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return AbstractC1233n.b.f13237a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean D() {
        return this.f13219o;
    }

    public p225q.P E() {
        return this.f13214j;
    }

    public final C1236q F() {
        return this.f13216l;
    }

    public final int[] G() {
        return this.f13217m;
    }

    @Override // Q.AbstractC1231l
    /* JADX INFO: renamed from: H */
    public Function1 g() {
        return this.f13211g;
    }

    public boolean I() {
        p225q.P pE = E();
        return pE != null && pE.e();
    }

    public final AbstractC1233n J(long j10, p225q.P p10, Map map, C1236q c1236q) {
        C1236q c1236q2;
        Object[] objArr;
        long[] jArr;
        C1236q c1236q3;
        Object[] objArr2;
        long[] jArr2;
        int i10;
        long j11;
        int i11;
        X xS;
        C1236q c1236qY = f().z(i()).y(this.f13216l);
        Object[] objArr3 = p10.f41724b;
        long[] jArr3 = p10.f41723a;
        int length = jArr3.length - 2;
        ArrayList arrayList = null;
        List listF0 = null;
        if (length >= 0) {
            int i12 = 0;
            while (true) {
                long j12 = jArr3[i12];
                List arrayList2 = listF0;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i13 = 8;
                    int i14 = 8 - ((~(i12 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j12 & 255) < 128) {
                            i10 = i13;
                            V v10 = (V) objArr3[(i12 << 3) + i15];
                            objArr2 = objArr3;
                            X x10 = v10.x();
                            jArr2 = jArr3;
                            ArrayList arrayList3 = arrayList;
                            X xD0 = AbstractC1241w.d0(x10, j10, c1236q);
                            if (xD0 == null) {
                                j11 = j12;
                            } else {
                                j11 = j12;
                                X xD1 = AbstractC1241w.d0(x10, i(), c1236qY);
                                if (xD1 != null && xD1.f() != r.c(1) && !p026bb.n.c(xD0, xD1)) {
                                    i11 = i15;
                                    c1236q3 = c1236qY;
                                    X xD2 = AbstractC1241w.d0(x10, i(), f());
                                    if (xD2 == null) {
                                        AbstractC1241w.c0();
                                        throw new Ma.g();
                                    }
                                    if (map == null || (xS = (X) map.get(xD0)) == null) {
                                        xS = v10.s(xD1, xD0, xD2);
                                    }
                                    if (xS == null) {
                                        return new AbstractC1233n.a(this);
                                    }
                                    if (!p026bb.n.c(xS, xD2)) {
                                        if (p026bb.n.c(xS, xD0)) {
                                            ArrayList arrayList4 = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList4.add(Ma.v.a(v10, xD0.d(i())));
                                            if (arrayList2 == null) {
                                                arrayList2 = new ArrayList();
                                            }
                                            List list = arrayList2;
                                            list.add(v10);
                                            arrayList = arrayList4;
                                            arrayList2 = list;
                                        } else {
                                            arrayList = arrayList3 == null ? new ArrayList() : arrayList3;
                                            arrayList.add(!p026bb.n.c(xS, xD1) ? Ma.v.a(v10, xS) : Ma.v.a(v10, xD1.d(i())));
                                        }
                                    }
                                }
                                arrayList = arrayList3;
                            }
                            c1236q3 = c1236qY;
                            i11 = i15;
                            arrayList = arrayList3;
                        } else {
                            c1236q3 = c1236qY;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            i10 = i13;
                            j11 = j12;
                            i11 = i15;
                        }
                        j12 = j11 >> i10;
                        i15 = i11 + 1;
                        objArr3 = objArr2;
                        i13 = i10;
                        jArr3 = jArr2;
                        c1236qY = c1236q3;
                    }
                    c1236q2 = c1236qY;
                    objArr = objArr3;
                    jArr = jArr3;
                    ArrayList arrayList5 = arrayList;
                    if (i14 != i13) {
                        listF0 = arrayList2;
                        arrayList = arrayList5;
                        break;
                    }
                    arrayList = arrayList5;
                } else {
                    c1236q2 = c1236qY;
                    objArr = objArr3;
                    jArr = jArr3;
                }
                listF0 = arrayList2;
                if (i12 == length) {
                    break;
                }
                i12++;
                objArr3 = objArr;
                jArr3 = jArr;
                c1236qY = c1236q2;
            }
        }
        if (arrayList != null) {
            B();
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                Pair pair = (Pair) arrayList.get(i16);
                V v11 = (V) pair.getFirst();
                X x11 = (X) pair.getSecond();
                x11.h(j10);
                synchronized (AbstractC1241w.O()) {
                    x11.g(v11.x());
                    v11.z(x11);
                    Ma.D d10 = Ma.D.f10906a;
                }
            }
        }
        if (listF0 != null) {
            int size2 = listF0.size();
            for (int i17 = 0; i17 < size2; i17++) {
                p10.y((V) listF0.get(i17));
            }
            List list2 = this.f13215k;
            if (list2 != null) {
                listF0 = AbstractC1199u.F0(list2, listF0);
            }
            this.f13215k = listF0;
        }
        return AbstractC1233n.b.f13237a;
    }

    public final void K(long j10) {
        synchronized (AbstractC1241w.O()) {
            this.f13216l = this.f13216l.z(j10);
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    public final void L(C1236q c1236q) {
        synchronized (AbstractC1241w.O()) {
            this.f13216l = this.f13216l.y(c1236q);
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    public final void M(int i10) {
        if (i10 >= 0) {
            this.f13217m = AbstractC1193n.z(this.f13217m, i10);
        }
    }

    public final void N(int[] iArr) {
        if (iArr.length == 0) {
            return;
        }
        int[] iArr2 = this.f13217m;
        if (iArr2.length != 0) {
            iArr = AbstractC1193n.A(iArr2, iArr);
        }
        this.f13217m = iArr;
    }

    public final void P(boolean z10) {
        this.f13219o = z10;
    }

    public void Q(p225q.P p10) {
        this.f13214j = p10;
    }

    public C1223d R(Function1 function1, Function1 function2) {
        Map map;
        long j10;
        C1224e c1224e;
        z();
        T();
        J.e eVar = R.b.f13967a;
        Function1 function3 = function1;
        Function1 function1B = function2;
        if (eVar != null) {
            Pair pairE = R.b.e(eVar, this, false, function3, function1B);
            R.a aVar = (R.a) pairE.c();
            Function1 function1A = aVar.a();
            function1B = aVar.b();
            map = (Map) pairE.d();
            function3 = function1A;
        } else {
            map = null;
        }
        K(i());
        synchronized (AbstractC1241w.O()) {
            long j11 = AbstractC1241w.f13266f;
            j10 = 1;
            AbstractC1241w.f13266f += j10;
            AbstractC1241w.f13265e = AbstractC1241w.f13265e.z(j11);
            C1236q c1236qF = f();
            u(c1236qF.z(j11));
            c1224e = new C1224e(j11, AbstractC1241w.E(c1236qF, i() + j10, j11), AbstractC1241w.Q(function3, g(), false, 4, null), AbstractC1241w.S(function1B, k()), this);
        }
        if (!D() && !e()) {
            long jI = i();
            synchronized (AbstractC1241w.O()) {
                long j12 = AbstractC1241w.f13266f;
                AbstractC1241w.f13266f += j10;
                v(j12);
                AbstractC1241w.f13265e = AbstractC1241w.f13265e.z(i());
                Ma.D d10 = Ma.D.f10906a;
            }
            u(AbstractC1241w.E(f(), jI + j10, i()));
        }
        if (eVar != null) {
            R.b.b(eVar, this, c1224e, map);
        }
        return c1224e;
    }

    @Override // Q.AbstractC1231l
    public void c() {
        AbstractC1241w.f13265e = AbstractC1241w.f13265e.r(i()).q(this.f13216l);
    }

    @Override // Q.AbstractC1231l
    public void d() {
        if (e()) {
            return;
        }
        super.d();
        n(this);
        R.b.d(this);
    }

    @Override // Q.AbstractC1231l
    public boolean h() {
        return false;
    }

    @Override // Q.AbstractC1231l
    public int j() {
        return this.f13213i;
    }

    @Override // Q.AbstractC1231l
    public Function1 k() {
        return this.f13212h;
    }

    @Override // Q.AbstractC1231l
    public void m(AbstractC1231l abstractC1231l) {
        this.f13218n++;
    }

    @Override // Q.AbstractC1231l
    public void n(AbstractC1231l abstractC1231l) {
        if (!(this.f13218n > 0)) {
            S0.a("no pending nested snapshots");
        }
        int i10 = this.f13218n - 1;
        this.f13218n = i10;
        if (i10 != 0 || this.f13219o) {
            return;
        }
        A();
    }

    @Override // Q.AbstractC1231l
    public void o() {
        if (this.f13219o || e()) {
            return;
        }
        B();
    }

    @Override // Q.AbstractC1231l
    public void p(V v10) {
        p225q.P pE = E();
        if (pE == null) {
            pE = c0.b();
            Q(pE);
        }
        pE.h(v10);
    }

    @Override // Q.AbstractC1231l
    public void r() {
        O();
        super.r();
    }

    @Override // Q.AbstractC1231l
    public void w(int i10) {
        this.f13213i = i10;
    }

    @Override // Q.AbstractC1231l
    public AbstractC1231l x(Function1 function1) {
        Map map;
        long j10;
        C1225f c1225f;
        z();
        T();
        long jI = i();
        C1223d c1223d = this instanceof C1221b ? null : this;
        J.e eVar = R.b.f13967a;
        Function1 function2 = function1;
        if (eVar != null) {
            Pair pairE = R.b.e(eVar, c1223d, true, function2, null);
            R.a aVar = (R.a) pairE.c();
            Function1 function1A = aVar.a();
            aVar.b();
            map = (Map) pairE.d();
            function2 = function1A;
        } else {
            map = null;
        }
        K(i());
        synchronized (AbstractC1241w.O()) {
            long j11 = AbstractC1241w.f13266f;
            j10 = 1;
            AbstractC1241w.f13266f += j10;
            AbstractC1241w.f13265e = AbstractC1241w.f13265e.z(j11);
            c1225f = new C1225f(j11, AbstractC1241w.E(f(), jI + j10, j11), AbstractC1241w.Q(function2, g(), false, 4, null), this);
        }
        if (!D() && !e()) {
            long jI2 = i();
            synchronized (AbstractC1241w.O()) {
                long j12 = AbstractC1241w.f13266f;
                AbstractC1241w.f13266f += j10;
                v(j12);
                AbstractC1241w.f13265e = AbstractC1241w.f13265e.z(i());
                Ma.D d10 = Ma.D.f10906a;
            }
            u(AbstractC1241w.E(f(), jI2 + j10, i()));
        }
        if (eVar != null) {
            R.b.b(eVar, c1223d, c1225f, map);
        }
        return c1225f;
    }
}
