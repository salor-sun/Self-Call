package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import M1.InterfaceC0978a;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: androidx.media3.exoplayer.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1856u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0978a f25291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final G1.r f25292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C1850r0.a f25293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f25294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f25295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ExoPlayer.c f25297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private C1850r0 f25298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C1850r0 f25299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private C1850r0 f25300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private C1850r0 f25301m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C1850r0 f25302n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f25303o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object f25304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25305q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D1.V.b f25289a = new D1.V.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D1.V.d f25290b = new D1.V.d();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f25306r = new ArrayList();

    public C1856u0(InterfaceC0978a interfaceC0978a, G1.r rVar, C1850r0.a aVar, ExoPlayer.c cVar) {
        this.f25291c = interfaceC0978a;
        this.f25292d = rVar;
        this.f25293e = aVar;
        this.f25297i = cVar;
    }

    private boolean A(Object obj, D1.V v10) {
        int iD = v10.l(obj, this.f25289a).d();
        int iP = this.f25289a.p();
        if (iD <= 0 || !this.f25289a.s(iP)) {
            return false;
        }
        return iD > 1 || this.f25289a.g(iP) != Long.MIN_VALUE;
    }

    private boolean C(Z1.D.b bVar) {
        return !bVar.b() && bVar.f19098e == -1;
    }

    private boolean D(D1.V v10, Z1.D.b bVar, boolean z10) {
        int iF = v10.f(bVar.f19094a);
        return !v10.r(v10.j(iF, this.f25289a).f2994c, this.f25290b).f3027i && v10.v(iF, this.f25289a, this.f25290b, this.f25295g, this.f25296h) && z10;
    }

    private boolean E(D1.V v10, Z1.D.b bVar) {
        if (C(bVar)) {
            return v10.r(v10.l(bVar.f19094a, this.f25289a).f2994c, this.f25290b).f3033o == v10.f(bVar.f19094a);
        }
        return false;
    }

    private static boolean H(D1.V.b bVar) {
        int iD = bVar.d();
        if (iD != 0 && ((iD != 1 || !bVar.r(0)) && bVar.s(bVar.p()))) {
            long j10 = 0;
            if (bVar.f(0L) == -1) {
                if (bVar.f2995d == 0) {
                    return true;
                }
                int i10 = iD - (bVar.r(iD + (-1)) ? 2 : 1);
                for (int i11 = 0; i11 <= i10; i11++) {
                    j10 += bVar.j(i11);
                }
                if (bVar.f2995d <= j10) {
                    return true;
                }
            }
        }
        return false;
    }

    private void J() {
        final AbstractC1937u.a aVarS = AbstractC1937u.s();
        for (C1850r0 c1850r0K = this.f25298j; c1850r0K != null; c1850r0K = c1850r0K.k()) {
            aVarS.a(c1850r0K.f25201h.f25218a);
        }
        C1850r0 c1850r0 = this.f25299k;
        final Z1.D.b bVar = c1850r0 == null ? null : c1850r0.f25201h.f25218a;
        this.f25292d.i(new Runnable() { // from class: androidx.media3.exoplayer.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f25285q.f25291c.Z(aVarS.k(), bVar);
            }
        });
    }

    private void L(List list) {
        for (int i10 = 0; i10 < this.f25306r.size(); i10++) {
            ((C1850r0) this.f25306r.get(i10)).x();
        }
        this.f25306r = list;
        this.f25302n = null;
        I();
    }

    private C1850r0 O(C1852s0 c1852s0) {
        for (int i10 = 0; i10 < this.f25306r.size(); i10++) {
            if (((C1850r0) this.f25306r.get(i10)).d(c1852s0)) {
                return (C1850r0) this.f25306r.remove(i10);
            }
        }
        return null;
    }

    private static Z1.D.b P(D1.V v10, Object obj, long j10, long j11, D1.V.d dVar, D1.V.b bVar) {
        v10.l(obj, bVar);
        v10.r(bVar.f2994c, dVar);
        for (int iF = v10.f(obj); H(bVar) && iF <= dVar.f3033o; iF++) {
            v10.k(iF, bVar, true);
            obj = AbstractC0879a.e(bVar.f2993b);
        }
        v10.l(obj, bVar);
        int iF2 = bVar.f(j10);
        return iF2 == -1 ? new Z1.D.b(obj, j11, bVar.e(j10)) : new Z1.D.b(obj, iF2, bVar.l(iF2), j11);
    }

    private long R(D1.V v10, Object obj) {
        int iF;
        int i10 = v10.l(obj, this.f25289a).f2994c;
        Object obj2 = this.f25304p;
        if (obj2 != null && (iF = v10.f(obj2)) != -1 && v10.j(iF, this.f25289a).f2994c == i10) {
            return this.f25305q;
        }
        for (C1850r0 c1850r0K = this.f25298j; c1850r0K != null; c1850r0K = c1850r0K.k()) {
            if (c1850r0K.f25195b.equals(obj)) {
                return c1850r0K.f25201h.f25218a.f19097d;
            }
        }
        for (C1850r0 c1850r0K2 = this.f25298j; c1850r0K2 != null; c1850r0K2 = c1850r0K2.k()) {
            int iF2 = v10.f(c1850r0K2.f25195b);
            if (iF2 != -1 && v10.j(iF2, this.f25289a).f2994c == i10) {
                return c1850r0K2.f25201h.f25218a.f19097d;
            }
        }
        long jS = S(obj);
        if (jS != -1) {
            return jS;
        }
        long j10 = this.f25294f;
        this.f25294f = 1 + j10;
        if (this.f25298j == null) {
            this.f25304p = obj;
            this.f25305q = j10;
        }
        return j10;
    }

    private long S(Object obj) {
        for (int i10 = 0; i10 < this.f25306r.size(); i10++) {
            C1850r0 c1850r0 = (C1850r0) this.f25306r.get(i10);
            if (c1850r0.f25195b.equals(obj)) {
                return c1850r0.f25201h.f25218a.f19097d;
            }
        }
        return -1L;
    }

    private int U(D1.V v10) {
        D1.V v11;
        C1850r0 c1850r0K = this.f25298j;
        if (c1850r0K == null) {
            return 0;
        }
        int iF = v10.f(c1850r0K.f25195b);
        while (true) {
            v11 = v10;
            iF = v11.h(iF, this.f25289a, this.f25290b, this.f25295g, this.f25296h);
            while (((C1850r0) AbstractC0879a.e(c1850r0K)).k() != null && !c1850r0K.f25201h.f25225h) {
                c1850r0K = c1850r0K.k();
            }
            C1850r0 c1850r0K2 = c1850r0K.k();
            if (iF == -1 || c1850r0K2 == null || v11.f(c1850r0K2.f25195b) != iF) {
                break;
            }
            c1850r0K = c1850r0K2;
            v10 = v11;
        }
        int iN = N(c1850r0K);
        c1850r0K.f25201h = z(v11, c1850r0K.f25201h);
        return iN;
    }

    static boolean e(long j10, long j11) {
        return j10 == -9223372036854775807L || j10 == j11;
    }

    private boolean f(C1852s0 c1852s0, C1852s0 c1852s1) {
        return c1852s0.f25219b == c1852s1.f25219b && c1852s0.f25218a.equals(c1852s1.f25218a);
    }

    private Pair i(D1.V v10, Object obj, long j10) {
        int i10 = v10.i(v10.l(obj, this.f25289a).f2994c, this.f25295g, this.f25296h);
        if (i10 != -1) {
            return v10.o(this.f25290b, this.f25289a, i10, -9223372036854775807L, j10);
        }
        return null;
    }

    private C1852s0 j(K0 k10) {
        return o(k10.f24412a, k10.f24413b, k10.f24414c, k10.f24430s);
    }

    private C1852s0 k(D1.V v10, C1850r0 c1850r0, long j10) {
        Object obj;
        long j11;
        C1852s0 c1852s0 = c1850r0.f25201h;
        int iH = v10.h(v10.f(c1852s0.f25218a.f19094a), this.f25289a, this.f25290b, this.f25295g, this.f25296h);
        if (iH == -1) {
            return null;
        }
        int i10 = v10.k(iH, this.f25289a, true).f2994c;
        Object objE = AbstractC0879a.e(this.f25289a.f2993b);
        long j12 = c1852s0.f25218a.f19097d;
        long j13 = 0;
        if (v10.r(i10, this.f25290b).f3032n == iH) {
            Pair pairO = v10.o(this.f25290b, this.f25289a, i10, -9223372036854775807L, Math.max(0L, j10));
            if (pairO == null) {
                return null;
            }
            Object obj2 = pairO.first;
            long jLongValue = ((Long) pairO.second).longValue();
            C1850r0 c1850r0K = c1850r0.k();
            if (c1850r0K == null || !c1850r0K.f25195b.equals(obj2)) {
                long jS = S(obj2);
                if (jS == -1) {
                    jS = this.f25294f;
                    this.f25294f = 1 + jS;
                }
                j12 = jS;
            } else {
                j12 = c1850r0K.f25201h.f25218a.f19097d;
            }
            obj = obj2;
            j11 = jLongValue;
            j13 = -9223372036854775807L;
        } else {
            obj = objE;
            j11 = 0;
        }
        Z1.D.b bVarP = P(v10, obj, j11, j12, this.f25290b, this.f25289a);
        if (j13 != -9223372036854775807L && c1852s0.f25220c != -9223372036854775807L) {
            boolean zA = A(c1852s0.f25218a.f19094a, v10);
            if (bVarP.b() && zA) {
                j13 = c1852s0.f25220c;
            } else if (zA) {
                j11 = c1852s0.f25220c;
            }
        }
        return o(v10, bVarP, j13, j11);
    }

    private C1852s0 l(D1.V v10, C1850r0 c1850r0, long j10) {
        C1852s0 c1852s0 = c1850r0.f25201h;
        long jM = (c1850r0.m() + c1852s0.f25222e) - j10;
        return c1852s0.f25225h ? k(v10, c1850r0, jM) : m(v10, c1850r0, jM);
    }

    private C1852s0 m(D1.V v10, C1850r0 c1850r0, long j10) {
        C1852s0 c1852s0 = c1850r0.f25201h;
        Z1.D.b bVar = c1852s0.f25218a;
        v10.l(bVar.f19094a, this.f25289a);
        boolean z10 = c1852s0.f25224g;
        if (!bVar.b()) {
            int i10 = bVar.f19098e;
            if (i10 != -1 && this.f25289a.r(i10)) {
                return k(v10, c1850r0, j10);
            }
            int iL = this.f25289a.l(bVar.f19098e);
            boolean z11 = this.f25289a.s(bVar.f19098e) && this.f25289a.i(bVar.f19098e, iL) == 3;
            if (iL == this.f25289a.b(bVar.f19098e) || z11) {
                return q(v10, bVar.f19094a, s(v10, bVar.f19094a, bVar.f19098e), c1852s0.f25222e, bVar.f19097d, false);
            }
            return p(v10, bVar.f19094a, bVar.f19098e, iL, c1852s0.f25222e, bVar.f19097d, z10);
        }
        int i11 = bVar.f19095b;
        int iB = this.f25289a.b(i11);
        if (iB == -1) {
            return null;
        }
        int iM = this.f25289a.m(i11, bVar.f19096c);
        if (iM < iB) {
            return p(v10, bVar.f19094a, i11, iM, c1852s0.f25220c, bVar.f19097d, z10);
        }
        long jLongValue = c1852s0.f25220c;
        if (jLongValue == -9223372036854775807L) {
            D1.V.d dVar = this.f25290b;
            D1.V.b bVar2 = this.f25289a;
            Pair pairO = v10.o(dVar, bVar2, bVar2.f2994c, -9223372036854775807L, Math.max(0L, j10));
            if (pairO == null) {
                return null;
            }
            jLongValue = ((Long) pairO.second).longValue();
        }
        return q(v10, bVar.f19094a, Math.max(s(v10, bVar.f19094a, bVar.f19095b), jLongValue), c1852s0.f25220c, bVar.f19097d, z10);
    }

    private C1852s0 o(D1.V v10, Z1.D.b bVar, long j10, long j11) {
        v10.l(bVar.f19094a, this.f25289a);
        return bVar.b() ? p(v10, bVar.f19094a, bVar.f19095b, bVar.f19096c, j10, bVar.f19097d, false) : q(v10, bVar.f19094a, j11, j10, bVar.f19097d, false);
    }

    private C1852s0 p(D1.V v10, Object obj, int i10, int i11, long j10, long j11, boolean z10) {
        Z1.D.b bVar = new Z1.D.b(obj, i10, i11, j11);
        long jC = v10.l(bVar.f19094a, this.f25289a).c(bVar.f19095b, bVar.f19096c);
        long jH = i11 == this.f25289a.l(i10) ? this.f25289a.h() : 0L;
        boolean zS = this.f25289a.s(bVar.f19095b);
        if (jC != -9223372036854775807L && jH >= jC) {
            jH = Math.max(0L, jC - 1);
        }
        return new C1852s0(bVar, jH, j10, -9223372036854775807L, jC, z10, zS, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    private C1852s0 q(D1.V v10, Object obj, long j10, long j11, long j12, boolean z10) {
        boolean z11;
        long j13;
        long jG;
        long j14;
        long jMax = j10;
        v10.l(obj, this.f25289a);
        int iE = this.f25289a.e(jMax);
        int i10 = 1;
        if (iE == -1) {
            if (this.f25289a.d() > 0) {
                D1.V.b bVar = this.f25289a;
                if (bVar.s(bVar.p())) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
        } else if (this.f25289a.s(iE)) {
            long jG2 = this.f25289a.g(iE);
            D1.V.b bVar2 = this.f25289a;
            if (jG2 == bVar2.f2995d && bVar2.q(iE)) {
                z11 = true;
                iE = -1;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        Z1.D.b bVar3 = new Z1.D.b(obj, j12, iE);
        boolean zC = C(bVar3);
        boolean zE = E(v10, bVar3);
        boolean zD = D(v10, bVar3, zC);
        boolean z12 = (iE == -1 || !this.f25289a.s(iE) || this.f25289a.r(iE)) ? false : true;
        boolean z13 = iE != -1 && this.f25289a.r(iE) && this.f25289a.s(iE);
        if (iE == -1 || z13) {
            if (z11) {
                jG = this.f25289a.f2995d;
            } else {
                j13 = -9223372036854775807L;
            }
            if (j13 != -9223372036854775807L || j13 == Long.MIN_VALUE) {
                j14 = this.f25289a.f2995d;
            } else {
                j14 = j13;
            }
            if (j14 != -9223372036854775807L && jMax >= j14) {
                if (!zD && z11) {
                    i10 = 0;
                }
                jMax = Math.max(0L, j14 - ((long) i10));
            }
            return new C1852s0(bVar3, jMax, j11, j13, j14, z10, z12, zC, zE, zD);
        }
        jG = this.f25289a.g(iE);
        j13 = jG;
        if (j13 != -9223372036854775807L) {
            j14 = this.f25289a.f2995d;
        } else {
            j14 = this.f25289a.f2995d;
        }
        if (j14 != -9223372036854775807L) {
            if (!zD) {
                i10 = 0;
            }
            jMax = Math.max(0L, j14 - ((long) i10));
        }
        return new C1852s0(bVar3, jMax, j11, j13, j14, z10, z12, zC, zE, zD);
    }

    private C1852s0 r(D1.V v10, Object obj, long j10, long j11) {
        Z1.D.b bVarP = P(v10, obj, j10, j11, this.f25290b, this.f25289a);
        return bVarP.b() ? p(v10, bVarP.f19094a, bVarP.f19095b, bVarP.f19096c, j10, bVarP.f19097d, false) : q(v10, bVarP.f19094a, j10, -9223372036854775807L, bVarP.f19097d, false);
    }

    private long s(D1.V v10, Object obj, int i10) {
        v10.l(obj, this.f25289a);
        long jG = this.f25289a.g(i10);
        return jG == Long.MIN_VALUE ? this.f25289a.f2995d : jG + this.f25289a.j(i10);
    }

    public void B(D1.V v10) {
        C1850r0 c1850r0;
        if (this.f25297i.f24364a == -9223372036854775807L || (c1850r0 = this.f25301m) == null) {
            M();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Pair pairI = i(v10, c1850r0.f25201h.f25218a.f19094a, 0L);
        if (pairI != null && !v10.r(v10.l(pairI.first, this.f25289a).f2994c, this.f25290b).g()) {
            long jS = S(pairI.first);
            if (jS == -1) {
                jS = this.f25294f;
                this.f25294f = 1 + jS;
            }
            C1852s0 c1852s0R = r(v10, pairI.first, ((Long) pairI.second).longValue(), jS);
            C1850r0 c1850r0O = O(c1852s0R);
            if (c1850r0O == null) {
                c1850r0O = this.f25293e.a(c1852s0R, (c1850r0.m() + c1850r0.f25201h.f25222e) - c1852s0R.f25219b);
            }
            arrayList.add(c1850r0O);
        }
        L(arrayList);
    }

    public boolean F(Z1.C c10) {
        C1850r0 c1850r0 = this.f25301m;
        return c1850r0 != null && c1850r0.f25194a == c10;
    }

    public boolean G(Z1.C c10) {
        C1850r0 c1850r0 = this.f25302n;
        return c1850r0 != null && c1850r0.f25194a == c10;
    }

    public void I() {
        C1850r0 c1850r0 = this.f25302n;
        if (c1850r0 == null || c1850r0.t()) {
            this.f25302n = null;
            for (int i10 = 0; i10 < this.f25306r.size(); i10++) {
                C1850r0 c1850r1 = (C1850r0) this.f25306r.get(i10);
                if (!c1850r1.t()) {
                    this.f25302n = c1850r1;
                    return;
                }
            }
        }
    }

    public void K(long j10) {
        C1850r0 c1850r0 = this.f25301m;
        if (c1850r0 != null) {
            c1850r0.w(j10);
        }
    }

    public void M() {
        if (this.f25306r.isEmpty()) {
            return;
        }
        L(new ArrayList());
    }

    public int N(C1850r0 c1850r0) {
        AbstractC0879a.i(c1850r0);
        int i10 = 0;
        if (c1850r0.equals(this.f25301m)) {
            return 0;
        }
        this.f25301m = c1850r0;
        while (c1850r0.k() != null) {
            c1850r0 = (C1850r0) AbstractC0879a.e(c1850r0.k());
            if (c1850r0 == this.f25299k) {
                C1850r0 c1850r1 = this.f25298j;
                this.f25299k = c1850r1;
                this.f25300l = c1850r1;
                i10 = 3;
            }
            if (c1850r0 == this.f25300l) {
                this.f25300l = this.f25299k;
                i10 |= 2;
            }
            c1850r0.x();
            this.f25303o--;
        }
        ((C1850r0) AbstractC0879a.e(this.f25301m)).A(null);
        J();
        return i10;
    }

    public Z1.D.b Q(D1.V v10, Object obj, long j10) {
        long jR = R(v10, obj);
        v10.l(obj, this.f25289a);
        v10.r(this.f25289a.f2994c, this.f25290b);
        boolean z10 = false;
        for (int iF = v10.f(obj); iF >= this.f25290b.f3032n; iF--) {
            v10.k(iF, this.f25289a, true);
            boolean z11 = this.f25289a.d() > 0;
            z10 |= z11;
            D1.V.b bVar = this.f25289a;
            if (bVar.f(bVar.f2995d) != -1) {
                obj = AbstractC0879a.e(this.f25289a.f2993b);
            }
            if (z10 && (!z11 || this.f25289a.f2995d != 0)) {
                break;
            }
        }
        return P(v10, obj, j10, jR, this.f25290b, this.f25289a);
    }

    public boolean T() {
        C1850r0 c1850r0 = this.f25301m;
        if (c1850r0 != null) {
            return !c1850r0.f25201h.f25227j && c1850r0.s() && this.f25301m.f25201h.f25222e != -9223372036854775807L && this.f25303o < 100;
        }
        return true;
    }

    public void V(D1.V v10, ExoPlayer.c cVar) {
        this.f25297i = cVar;
        B(v10);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    public int W(D1.V v10, long j10, long j11, long j12) {
        C1852s0 c1852s0Z;
        boolean z10;
        C1850r0 c1850r0K = this.f25298j;
        C1850r0 c1850r0 = null;
        while (c1850r0K != null) {
            C1852s0 c1852s0 = c1850r0K.f25201h;
            if (c1850r0 == null) {
                c1852s0Z = z(v10, c1852s0);
            } else {
                C1852s0 c1852s0L = l(v10, c1850r0, j10);
                if (c1852s0L == null || !f(c1852s0, c1852s0L)) {
                    return N(c1850r0);
                }
                c1852s0Z = c1852s0L;
            }
            c1850r0K.f25201h = c1852s0Z.a(c1852s0.f25220c);
            if (c1852s0.f25222e != c1852s0Z.f25222e) {
                c1850r0K.E();
                long j13 = c1852s0Z.f25222e;
                long jD = j13 == -9223372036854775807L ? Long.MAX_VALUE : c1850r0K.D(j13);
                boolean z11 = c1850r0K == this.f25299k && !c1850r0K.f25201h.f25224g && (j11 == Long.MIN_VALUE || j11 >= jD);
                boolean z12 = c1850r0K == this.f25300l && (j12 == Long.MIN_VALUE || j12 >= jD);
                int iN = N(c1850r0K);
                if (iN != 0) {
                    return iN;
                }
                long j14 = c1852s0.f25222e;
                if (j14 == -9223372036854775807L && c1852s0.f25221d == Long.MIN_VALUE) {
                    long j15 = c1852s0Z.f25221d;
                    if (j15 == -9223372036854775807L || j15 == Long.MIN_VALUE) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } else {
                    z10 = false;
                }
                int i10 = (!z11 || (j14 == -9223372036854775807L && !z10)) ? 0 : 1;
                return z12 ? i10 | 2 : i10;
            }
            c1850r0 = c1850r0K;
            c1850r0K = c1850r0K.k();
        }
        return 0;
    }

    public int X(D1.V v10, int i10) {
        this.f25295g = i10;
        return U(v10);
    }

    public int Y(D1.V v10, boolean z10) {
        this.f25296h = z10;
        return U(v10);
    }

    public C1850r0 b() {
        C1850r0 c1850r0 = this.f25298j;
        if (c1850r0 == null) {
            return null;
        }
        if (c1850r0 == this.f25299k) {
            this.f25299k = c1850r0.k();
        }
        C1850r0 c1850r1 = this.f25298j;
        if (c1850r1 == this.f25300l) {
            this.f25300l = c1850r1.k();
        }
        this.f25298j.x();
        int i10 = this.f25303o - 1;
        this.f25303o = i10;
        if (i10 == 0) {
            this.f25301m = null;
            C1850r0 c1850r2 = this.f25298j;
            this.f25304p = c1850r2.f25195b;
            this.f25305q = c1850r2.f25201h.f25218a.f19097d;
        }
        this.f25298j = this.f25298j.k();
        J();
        return this.f25298j;
    }

    public C1850r0 c() {
        this.f25300l = ((C1850r0) AbstractC0879a.i(this.f25300l)).k();
        J();
        return (C1850r0) AbstractC0879a.i(this.f25300l);
    }

    public C1850r0 d() {
        C1850r0 c1850r0 = this.f25300l;
        C1850r0 c1850r1 = this.f25299k;
        if (c1850r0 == c1850r1) {
            this.f25300l = ((C1850r0) AbstractC0879a.i(c1850r1)).k();
        }
        this.f25299k = ((C1850r0) AbstractC0879a.i(this.f25299k)).k();
        J();
        return (C1850r0) AbstractC0879a.i(this.f25299k);
    }

    public void g() {
        if (this.f25303o == 0) {
            return;
        }
        C1850r0 c1850r0K = (C1850r0) AbstractC0879a.i(this.f25298j);
        this.f25304p = c1850r0K.f25195b;
        this.f25305q = c1850r0K.f25201h.f25218a.f19097d;
        while (c1850r0K != null) {
            c1850r0K.x();
            c1850r0K = c1850r0K.k();
        }
        this.f25298j = null;
        this.f25301m = null;
        this.f25299k = null;
        this.f25300l = null;
        this.f25303o = 0;
        J();
    }

    public C1850r0 h(C1852s0 c1852s0) {
        C1850r0 c1850r0 = this.f25301m;
        long jM = c1850r0 == null ? 1000000000000L : (c1850r0.m() + this.f25301m.f25201h.f25222e) - c1852s0.f25219b;
        C1850r0 c1850r0O = O(c1852s0);
        if (c1850r0O == null) {
            c1850r0O = this.f25293e.a(c1852s0, jM);
        } else {
            c1850r0O.f25201h = c1852s0;
            c1850r0O.B(jM);
        }
        C1850r0 c1850r1 = this.f25301m;
        if (c1850r1 != null) {
            c1850r1.A(c1850r0O);
        } else {
            this.f25298j = c1850r0O;
            this.f25299k = c1850r0O;
            this.f25300l = c1850r0O;
        }
        this.f25304p = null;
        this.f25301m = c1850r0O;
        this.f25303o++;
        J();
        return c1850r0O;
    }

    public C1850r0 n() {
        return this.f25301m;
    }

    public C1852s0 t(long j10, K0 k10) {
        C1850r0 c1850r0 = this.f25301m;
        return c1850r0 == null ? j(k10) : l(k10.f24412a, c1850r0, j10);
    }

    public C1850r0 u() {
        return this.f25298j;
    }

    public C1850r0 v(Z1.C c10) {
        for (int i10 = 0; i10 < this.f25306r.size(); i10++) {
            C1850r0 c1850r0 = (C1850r0) this.f25306r.get(i10);
            if (c1850r0.f25194a == c10) {
                return c1850r0;
            }
        }
        return null;
    }

    public C1850r0 w() {
        return this.f25302n;
    }

    public C1850r0 x() {
        return this.f25300l;
    }

    public C1850r0 y() {
        return this.f25299k;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    public C1852s0 z(D1.V v10, C1852s0 c1852s0) {
        long jK;
        long j10;
        int i10;
        boolean zS;
        int i11;
        Z1.D.b bVar = c1852s0.f25218a;
        boolean zC = C(bVar);
        boolean zE = E(v10, bVar);
        boolean zD = D(v10, bVar, zC);
        v10.l(c1852s0.f25218a.f19094a, this.f25289a);
        long jG = (bVar.b() || (i11 = bVar.f19098e) == -1) ? -9223372036854775807L : this.f25289a.g(i11);
        if (!bVar.b()) {
            if (jG == -9223372036854775807L || jG == Long.MIN_VALUE) {
                jK = this.f25289a.k();
            } else {
                j10 = jG;
            }
            if (bVar.b()) {
                zS = this.f25289a.s(bVar.f19095b);
            } else {
                i10 = bVar.f19098e;
                if (i10 == -1 && this.f25289a.s(i10)) {
                    zS = true;
                } else {
                    zS = false;
                }
            }
            return new C1852s0(bVar, c1852s0.f25219b, c1852s0.f25220c, jG, j10, c1852s0.f25223f, zS, zC, zE, zD);
        }
        jK = this.f25289a.c(bVar.f19095b, bVar.f19096c);
        j10 = jK;
        if (bVar.b()) {
            zS = this.f25289a.s(bVar.f19095b);
        } else {
            i10 = bVar.f19098e;
            if (i10 == -1) {
                zS = false;
            } else {
                zS = false;
            }
        }
        return new C1852s0(bVar, c1852s0.f25219b, c1852s0.f25220c, jG, j10, c1852s0.f25223f, zS, zC, zE, zD);
    }
}
