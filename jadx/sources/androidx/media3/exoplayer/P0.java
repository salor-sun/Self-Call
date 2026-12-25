package androidx.media3.exoplayer;

import D1.C0739v;
import G1.AbstractC0879a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N0 f24460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N0 f24462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24463d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f24464e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24465f = false;

    public P0(N0 n10, N0 n11, int i10) {
        this.f24460a = n10;
        this.f24461b = i10;
        this.f24462c = n11;
    }

    private boolean A() {
        return this.f24463d == 3;
    }

    private void C(N0 n10, Z1.c0 c0Var, C1836k c1836k, long j10, boolean z10) {
        if (z(n10)) {
            if (c0Var != n10.M()) {
                d(n10, c1836k);
            } else if (z10) {
                n10.O(j10);
            }
        }
    }

    private void E(boolean z10) {
        if (z10) {
            if (this.f24464e) {
                this.f24460a.reset();
                this.f24464e = false;
                return;
            }
            return;
        }
        if (this.f24465f) {
            ((N0) AbstractC0879a.e(this.f24462c)).reset();
            this.f24465f = false;
        }
    }

    private int K(N0 n10, C1850r0 c1850r0, p031c2.H h10, C1836k c1836k) {
        if (n10 == null || !z(n10) || ((n10 == this.f24460a && w()) || (n10 == this.f24462c && A()))) {
            return 1;
        }
        Z1.c0 c0VarM = n10.M();
        Z1.c0[] c0VarArr = c1850r0.f25196c;
        int i10 = this.f24461b;
        boolean z10 = c0VarM != c0VarArr[i10];
        boolean zC = h10.c(i10);
        if (zC && !z10) {
            return 1;
        }
        if (!n10.z()) {
            n10.F(i(h10.f27638c[this.f24461b]), (Z1.c0) AbstractC0879a.e(c1850r0.f25196c[this.f24461b]), c1850r0.n(), c1850r0.m(), c1850r0.f25201h.f25218a);
            return 3;
        }
        if (!n10.c()) {
            return 0;
        }
        d(n10, c1836k);
        if (!zC || u()) {
            E(n10 == this.f24460a);
        }
        return 1;
    }

    private void P(N0 n10, long j10) {
        n10.n();
        if (n10 instanceof p017b2.i) {
            ((p017b2.i) n10).I0(j10);
        }
    }

    private void Z(boolean z10) {
        if (z10) {
            ((N0) AbstractC0879a.e(this.f24462c)).v(17, this.f24460a);
        } else {
            this.f24460a.v(17, AbstractC0879a.e(this.f24462c));
        }
    }

    private void d(N0 n10, C1836k c1836k) {
        AbstractC0879a.g(this.f24460a == n10 || this.f24462c == n10);
        if (z(n10)) {
            c1836k.a(n10);
            g(n10);
            n10.disable();
        }
    }

    private void g(N0 n10) {
        if (n10.getState() == 2) {
            n10.stop();
        }
    }

    private static C0739v[] i(p031c2.A a10) {
        int length = a10 != null ? a10.length() : 0;
        C0739v[] c0739vArr = new C0739v[length];
        for (int i10 = 0; i10 < length; i10++) {
            c0739vArr[i10] = ((p031c2.A) AbstractC0879a.e(a10)).e(i10);
        }
        return c0739vArr;
    }

    private N0 l(C1850r0 c1850r0) {
        if (c1850r0 != null && c1850r0.f25196c[this.f24461b] != null) {
            if (this.f24460a.M() == c1850r0.f25196c[this.f24461b]) {
                return this.f24460a;
            }
            N0 n10 = this.f24462c;
            if (n10 != null && n10.M() == c1850r0.f25196c[this.f24461b]) {
                return this.f24462c;
            }
        }
        return null;
    }

    private boolean p(C1850r0 c1850r0, N0 n10) {
        if (n10 == null) {
            return true;
        }
        Z1.c0 c0Var = c1850r0.f25196c[this.f24461b];
        if (n10.M() == null || (n10.M() == c0Var && (c0Var == null || n10.j() || q(n10, c1850r0)))) {
            return true;
        }
        C1850r0 c1850r0K = c1850r0.k();
        return c1850r0K != null && c1850r0K.f25196c[this.f24461b] == n10.M();
    }

    private boolean q(N0 n10, C1850r0 c1850r0) {
        C1850r0 c1850r0K = c1850r0.k();
        if (c1850r0.f25201h.f25224g && c1850r0K != null && c1850r0K.f25199f) {
            return (n10 instanceof p017b2.i) || (n10 instanceof V1.c) || n10.N() >= c1850r0K.n();
        }
        return false;
    }

    private boolean w() {
        int i10 = this.f24463d;
        return i10 == 2 || i10 == 4;
    }

    private static boolean z(N0 n10) {
        return n10.getState() != 0;
    }

    public void B(Z1.c0 c0Var, C1836k c1836k, long j10, boolean z10) {
        C(this.f24460a, c0Var, c1836k, j10, z10);
        N0 n10 = this.f24462c;
        if (n10 != null) {
            C(n10, c0Var, c1836k, j10, z10);
        }
    }

    public void D() {
        int i10 = this.f24463d;
        if (i10 == 3 || i10 == 4) {
            Z(i10 == 4);
            this.f24463d = this.f24463d != 4 ? 1 : 0;
        } else if (i10 == 2) {
            this.f24463d = 0;
        }
    }

    public void F(p031c2.H h10, p031c2.H h11, long j10) {
        int i10;
        boolean zC = h10.c(this.f24461b);
        boolean zC2 = h11.c(this.f24461b);
        N0 n10 = (this.f24462c == null || (i10 = this.f24463d) == 3 || (i10 == 0 && z(this.f24460a))) ? this.f24460a : (N0) AbstractC0879a.e(this.f24462c);
        if (!zC || n10.z()) {
            return;
        }
        boolean z10 = m() == -2;
        L1.J[] jArr = h10.f27637b;
        int i11 = this.f24461b;
        L1.J j11 = jArr[i11];
        L1.J j12 = h11.f27637b[i11];
        if (!zC2 || !Objects.equals(j12, j11) || z10 || u()) {
            P(n10, j10);
        }
    }

    public void G(C1850r0 c1850r0) {
        ((N0) AbstractC0879a.e(l(c1850r0))).w();
    }

    public void H() {
        this.f24460a.a();
        this.f24464e = false;
        N0 n10 = this.f24462c;
        if (n10 != null) {
            n10.a();
            this.f24465f = false;
        }
    }

    public void I(long j10, long j11) {
        if (z(this.f24460a)) {
            this.f24460a.i(j10, j11);
        }
        N0 n10 = this.f24462c;
        if (n10 == null || !z(n10)) {
            return;
        }
        this.f24462c.i(j10, j11);
    }

    public int J(C1850r0 c1850r0, p031c2.H h10, C1836k c1836k) {
        int iK = K(this.f24460a, c1850r0, h10, c1836k);
        return iK == 1 ? K(this.f24462c, c1850r0, h10, c1836k) : iK;
    }

    public void L() {
        if (!z(this.f24460a)) {
            E(true);
        }
        N0 n10 = this.f24462c;
        if (n10 == null || z(n10)) {
            return;
        }
        E(false);
    }

    public void M(C1850r0 c1850r0, long j10) {
        N0 n0L = l(c1850r0);
        if (n0L != null) {
            n0L.O(j10);
        }
    }

    public void N(long j10) {
        int i10;
        if (z(this.f24460a) && (i10 = this.f24463d) != 4 && i10 != 2) {
            P(this.f24460a, j10);
        }
        N0 n10 = this.f24462c;
        if (n10 == null || !z(n10) || this.f24463d == 3) {
            return;
        }
        P(this.f24462c, j10);
    }

    public void O(C1850r0 c1850r0, long j10) {
        P((N0) AbstractC0879a.e(l(c1850r0)), j10);
    }

    public void Q(float f10, float f11) {
        this.f24460a.J(f10, f11);
        N0 n10 = this.f24462c;
        if (n10 != null) {
            n10.J(f10, f11);
        }
    }

    public void R(L1.L l10) {
        this.f24460a.v(18, l10);
        N0 n10 = this.f24462c;
        if (n10 != null) {
            n10.v(18, l10);
        }
    }

    public void S(D1.V v10) {
        this.f24460a.Q(v10);
        N0 n10 = this.f24462c;
        if (n10 != null) {
            n10.Q(v10);
        }
    }

    public void T(p074f2.s sVar) {
        if (m() != 2) {
            return;
        }
        this.f24460a.v(7, sVar);
        N0 n10 = this.f24462c;
        if (n10 != null) {
            n10.v(7, sVar);
        }
    }

    public void U(Object obj) {
        if (m() != 2) {
            return;
        }
        int i10 = this.f24463d;
        if (i10 == 4 || i10 == 1) {
            ((N0) AbstractC0879a.e(this.f24462c)).v(1, obj);
        } else {
            this.f24460a.v(1, obj);
        }
    }

    public void V(float f10) {
        if (m() != 1) {
            return;
        }
        this.f24460a.v(2, Float.valueOf(f10));
        N0 n10 = this.f24462c;
        if (n10 != null) {
            n10.v(2, Float.valueOf(f10));
        }
    }

    public void W() {
        if (this.f24460a.getState() == 1 && this.f24463d != 4) {
            this.f24460a.start();
            return;
        }
        N0 n10 = this.f24462c;
        if (n10 == null || n10.getState() != 1 || this.f24463d == 3) {
            return;
        }
        this.f24462c.start();
    }

    public void X() {
        int i10;
        AbstractC0879a.g(!u());
        if (z(this.f24460a)) {
            i10 = 3;
        } else {
            N0 n10 = this.f24462c;
            i10 = (n10 == null || !z(n10)) ? 2 : 4;
        }
        this.f24463d = i10;
    }

    public void Y() {
        if (z(this.f24460a)) {
            g(this.f24460a);
        }
        N0 n10 = this.f24462c;
        if (n10 == null || !z(n10)) {
            return;
        }
        g(this.f24462c);
    }

    public boolean a(C1850r0 c1850r0) {
        N0 n0L = l(c1850r0);
        return n0L == null || n0L.j() || n0L.g() || n0L.c();
    }

    public void b(C1836k c1836k) {
        d(this.f24460a, c1836k);
        N0 n10 = this.f24462c;
        if (n10 != null) {
            boolean z10 = z(n10) && this.f24463d != 3;
            d(this.f24462c, c1836k);
            E(false);
            if (z10) {
                Z(true);
            }
        }
        this.f24463d = 0;
    }

    public void c(C1836k c1836k) {
        if (u()) {
            int i10 = this.f24463d;
            boolean z10 = i10 == 4 || i10 == 2;
            int i11 = i10 != 4 ? 0 : 1;
            d(z10 ? this.f24460a : (N0) AbstractC0879a.e(this.f24462c), c1836k);
            E(z10);
            this.f24463d = i11;
        }
    }

    public void e(L1.J j10, p031c2.A a10, Z1.c0 c0Var, long j11, boolean z10, boolean z11, long j12, long j13, Z1.D.b bVar, C1836k c1836k) throws C1851s {
        C0739v[] c0739vArrI = i(a10);
        int i10 = this.f24463d;
        if (i10 == 0 || i10 == 2 || i10 == 4) {
            this.f24464e = true;
            this.f24460a.r(j10, c0739vArrI, c0Var, j11, z10, z11, j12, j13, bVar);
            c1836k.b(this.f24460a);
        } else {
            this.f24465f = true;
            ((N0) AbstractC0879a.e(this.f24462c)).r(j10, c0739vArrI, c0Var, j11, z10, z11, j12, j13, bVar);
            c1836k.b(this.f24462c);
        }
    }

    public void f() {
        if (z(this.f24460a)) {
            this.f24460a.m();
            return;
        }
        N0 n10 = this.f24462c;
        if (n10 == null || !z(n10)) {
            return;
        }
        this.f24462c.m();
    }

    public int h() {
        boolean z10 = z(this.f24460a);
        N0 n10 = this.f24462c;
        return (z10 ? 1 : 0) + ((n10 == null || !z(n10)) ? 0 : 1);
    }

    public long j(long j10, long j11) {
        long jC = z(this.f24460a) ? this.f24460a.C(j10, j11) : Long.MAX_VALUE;
        N0 n10 = this.f24462c;
        return (n10 == null || !z(n10)) ? jC : Math.min(jC, this.f24462c.C(j10, j11));
    }

    public long k(C1850r0 c1850r0) {
        N0 n0L = l(c1850r0);
        Objects.requireNonNull(n0L);
        return n0L.N();
    }

    public int m() {
        return this.f24460a.d();
    }

    public void n(int i10, Object obj, C1850r0 c1850r0) {
        ((N0) AbstractC0879a.e(l(c1850r0))).v(i10, obj);
    }

    public boolean o(C1850r0 c1850r0) {
        return p(c1850r0, this.f24460a) && p(c1850r0, this.f24462c);
    }

    public boolean r(C1850r0 c1850r0) {
        return ((N0) AbstractC0879a.e(l(c1850r0))).j();
    }

    public boolean s() {
        return this.f24462c != null;
    }

    public boolean t() {
        boolean zC = z(this.f24460a) ? this.f24460a.c() : true;
        N0 n10 = this.f24462c;
        return (n10 == null || !z(n10)) ? zC : zC & this.f24462c.c();
    }

    public boolean u() {
        return w() || A();
    }

    public boolean v(C1850r0 c1850r0) {
        return (w() && l(c1850r0) == this.f24460a) || (A() && l(c1850r0) == this.f24462c);
    }

    public boolean x(C1850r0 c1850r0) {
        return l(c1850r0) != null;
    }

    public boolean y() {
        int i10 = this.f24463d;
        return (i10 == 0 || i10 == 2 || i10 == 4) ? z(this.f24460a) : z((N0) AbstractC0879a.e(this.f24462c));
    }
}
