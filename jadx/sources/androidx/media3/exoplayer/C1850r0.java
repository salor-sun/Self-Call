package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import Z1.C1595e;
import Z1.C1608s;
import java.io.IOException;

/* JADX INFO: renamed from: androidx.media3.exoplayer.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1850r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z1.C f25194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f25195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z1.c0[] f25196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f25197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f25200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C1852s0 f25201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25202i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean[] f25203j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final O0[] f25204k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p031c2.G f25205l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final J0 f25206m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C1850r0 f25207n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Z1.n0 f25208o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p031c2.H f25209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25210q;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.r0$a */
    interface a {
        C1850r0 a(C1852s0 c1852s0, long j10);
    }

    public C1850r0(O0[] o0Arr, long j10, p031c2.G g10, p046d2.b bVar, J0 j11, C1852s0 c1852s0, p031c2.H h10, long j12) {
        this.f25204k = o0Arr;
        this.f25210q = j10;
        this.f25205l = g10;
        this.f25206m = j11;
        Z1.D.b bVar2 = c1852s0.f25218a;
        this.f25195b = bVar2.f19094a;
        this.f25201h = c1852s0;
        this.f25197d = j12;
        this.f25208o = Z1.n0.f19433d;
        this.f25209p = h10;
        this.f25196c = new Z1.c0[o0Arr.length];
        this.f25203j = new boolean[o0Arr.length];
        this.f25194a = f(bVar2, j11, bVar, c1852s0.f25219b, c1852s0.f25221d, c1852s0.f25223f);
    }

    private void c(Z1.c0[] c0VarArr) {
        int i10 = 0;
        while (true) {
            O0[] o0Arr = this.f25204k;
            if (i10 >= o0Arr.length) {
                return;
            }
            if (o0Arr[i10].d() == -2 && this.f25209p.c(i10)) {
                c0VarArr[i10] = new C1608s();
            }
            i10++;
        }
    }

    private static Z1.C f(Z1.D.b bVar, J0 j10, p046d2.b bVar2, long j11, long j12, boolean z10) {
        Z1.C cH = j10.h(bVar, bVar2, j11);
        return j12 != -9223372036854775807L ? new C1595e(cH, !z10, 0L, j12) : cH;
    }

    private void g() {
        if (!u()) {
            return;
        }
        int i10 = 0;
        while (true) {
            p031c2.H h10 = this.f25209p;
            if (i10 >= h10.f27636a) {
                return;
            }
            boolean zC = h10.c(i10);
            p031c2.A a10 = this.f25209p.f27638c[i10];
            if (zC && a10 != null) {
                a10.disable();
            }
            i10++;
        }
    }

    private void h(Z1.c0[] c0VarArr) {
        int i10 = 0;
        while (true) {
            O0[] o0Arr = this.f25204k;
            if (i10 >= o0Arr.length) {
                return;
            }
            if (o0Arr[i10].d() == -2) {
                c0VarArr[i10] = null;
            }
            i10++;
        }
    }

    private void i() {
        if (!u()) {
            return;
        }
        int i10 = 0;
        while (true) {
            p031c2.H h10 = this.f25209p;
            if (i10 >= h10.f27636a) {
                return;
            }
            boolean zC = h10.c(i10);
            p031c2.A a10 = this.f25209p.f27638c[i10];
            if (zC && a10 != null) {
                a10.enable();
            }
            i10++;
        }
    }

    private boolean u() {
        return this.f25207n == null;
    }

    private static void y(J0 j10, Z1.C c10) {
        try {
            if (c10 instanceof C1595e) {
                j10.z(((C1595e) c10).f19312q);
            } else {
                j10.z(c10);
            }
        } catch (RuntimeException e10) {
            AbstractC0899v.e("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public void A(C1850r0 c1850r0) {
        if (c1850r0 == this.f25207n) {
            return;
        }
        g();
        this.f25207n = c1850r0;
        i();
    }

    public void B(long j10) {
        this.f25210q = j10;
    }

    public long C(long j10) {
        return j10 - m();
    }

    public long D(long j10) {
        return j10 + m();
    }

    public void E() {
        Z1.C c10 = this.f25194a;
        if (c10 instanceof C1595e) {
            long j10 = this.f25201h.f25221d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            ((C1595e) c10).x(0L, j10);
        }
    }

    public long a(p031c2.H h10, long j10, boolean z10) {
        return b(h10, j10, z10, new boolean[this.f25204k.length]);
    }

    public long b(p031c2.H h10, long j10, boolean z10, boolean[] zArr) {
        int i10 = 0;
        while (true) {
            boolean z11 = true;
            if (i10 >= h10.f27636a) {
                break;
            }
            boolean[] zArr2 = this.f25203j;
            if (z10 || !h10.b(this.f25209p, i10)) {
                z11 = false;
            }
            zArr2[i10] = z11;
            i10++;
        }
        h(this.f25196c);
        g();
        this.f25209p = h10;
        i();
        long j11 = this.f25194a.j(h10.f27638c, this.f25203j, this.f25196c, zArr, j10);
        c(this.f25196c);
        this.f25200g = false;
        int i11 = 0;
        while (true) {
            Z1.c0[] c0VarArr = this.f25196c;
            if (i11 >= c0VarArr.length) {
                return j11;
            }
            if (c0VarArr[i11] != null) {
                AbstractC0879a.g(h10.c(i11));
                if (this.f25204k[i11].d() != -2) {
                    this.f25200g = true;
                }
            } else {
                AbstractC0879a.g(h10.f27638c[i11] == null);
            }
            i11++;
        }
    }

    public boolean d(C1852s0 c1852s0) {
        if (!C1856u0.e(this.f25201h.f25222e, c1852s0.f25222e)) {
            return false;
        }
        C1852s0 c1852s1 = this.f25201h;
        return c1852s1.f25219b == c1852s0.f25219b && c1852s1.f25218a.equals(c1852s0.f25218a);
    }

    public void e(C1849q0 c1849q0) {
        AbstractC0879a.g(u());
        this.f25194a.a(c1849q0);
    }

    public long j() {
        if (!this.f25199f) {
            return this.f25201h.f25219b;
        }
        long jH = this.f25200g ? this.f25194a.h() : Long.MIN_VALUE;
        return jH == Long.MIN_VALUE ? this.f25201h.f25222e : jH;
    }

    public C1850r0 k() {
        return this.f25207n;
    }

    public long l() {
        if (this.f25199f) {
            return this.f25194a.c();
        }
        return 0L;
    }

    public long m() {
        return this.f25210q;
    }

    public long n() {
        return this.f25201h.f25219b + this.f25210q;
    }

    public Z1.n0 o() {
        return this.f25208o;
    }

    public p031c2.H p() {
        return this.f25209p;
    }

    public void q(float f10, D1.V v10, boolean z10) {
        this.f25199f = true;
        this.f25208o = this.f25194a.u();
        p031c2.H hZ = z(f10, v10, z10);
        C1852s0 c1852s0 = this.f25201h;
        long jMax = c1852s0.f25219b;
        long j10 = c1852s0.f25222e;
        if (j10 != -9223372036854775807L && jMax >= j10) {
            jMax = Math.max(0L, j10 - 1);
        }
        long jA = a(hZ, jMax, false);
        long j11 = this.f25210q;
        C1852s0 c1852s1 = this.f25201h;
        this.f25210q = j11 + (c1852s1.f25219b - jA);
        this.f25201h = c1852s1.b(jA);
    }

    public boolean r() {
        try {
            if (this.f25199f) {
                for (Z1.c0 c0Var : this.f25196c) {
                    if (c0Var != null) {
                        c0Var.b();
                    }
                }
            } else {
                this.f25194a.q();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean s() {
        if (this.f25199f) {
            return !this.f25200g || this.f25194a.h() == Long.MIN_VALUE;
        }
        return false;
    }

    public boolean t() {
        if (this.f25199f) {
            return s() || j() - this.f25201h.f25219b >= this.f25197d;
        }
        return false;
    }

    public void v(Z1.C.a aVar, long j10) {
        this.f25198e = true;
        this.f25194a.m(aVar, j10);
    }

    public void w(long j10) {
        AbstractC0879a.g(u());
        if (this.f25199f) {
            this.f25194a.i(C(j10));
        }
    }

    public void x() {
        g();
        y(this.f25206m, this.f25194a);
    }

    public p031c2.H z(float f10, D1.V v10, boolean z10) {
        p031c2.H hK = this.f25205l.k(this.f25204k, o(), this.f25201h.f25218a, v10);
        for (int i10 = 0; i10 < hK.f27636a; i10++) {
            boolean z11 = true;
            if (hK.c(i10)) {
                if (hK.f27638c[i10] == null && this.f25204k[i10].d() != -2) {
                    z11 = false;
                }
                AbstractC0879a.g(z11);
            } else {
                AbstractC0879a.g(hK.f27638c[i10] == null);
            }
        }
        for (p031c2.A a10 : hK.f27638c) {
            if (a10 != null) {
                a10.h(f10);
                a10.m(z10);
            }
        }
        return hK;
    }
}
