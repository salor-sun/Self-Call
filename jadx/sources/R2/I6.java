package R2;

import D1.AbstractC0740w;
import D1.C0720b;
import D1.C0733o;
import G1.AbstractC0879a;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class I6 extends AbstractC0740w {

    private static final class a extends D1.V {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final Object f14418k = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final D1.A f14419e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean f14420f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f14421g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f14422h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final D1.A.g f14423i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f14424j;

        public a(I6 i10) {
            this.f14419e = i10.K0();
            this.f14420f = i10.P0();
            this.f14421g = i10.N0();
            this.f14422h = !i10.S().u() && i10.S().r(i10.w0(), new D1.V.d()).f3029k;
            this.f14423i = i10.Q0() ? D1.A.g.f2746f : null;
            this.f14424j = G1.Y.U0(i10.d0());
        }

        @Override // D1.V
        public int f(Object obj) {
            return f14418k.equals(obj) ? 0 : -1;
        }

        @Override // D1.V
        public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
            Object obj = f14418k;
            bVar.t(obj, obj, 0, this.f14424j, 0L);
            bVar.f2997f = this.f14422h;
            return bVar;
        }

        @Override // D1.V
        public int m() {
            return 1;
        }

        @Override // D1.V
        public Object q(int i10) {
            return f14418k;
        }

        @Override // D1.V
        public D1.V.d s(int i10, D1.V.d dVar, long j10) {
            dVar.h(f14418k, this.f14419e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f14420f, this.f14421g, this.f14423i, 0L, this.f14424j, 0, 0, 0L);
            dVar.f3029k = this.f14422h;
            return dVar;
        }

        @Override // D1.V
        public int t() {
            return 1;
        }
    }

    public I6(D1.N n10) {
        super(n10);
    }

    private void k1() {
        AbstractC0879a.g(Looper.myLooper() == O0());
    }

    @Override // D1.AbstractC0740w, D1.N
    public void A(int i10) {
        k1();
        super.A(i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean A0() {
        k1();
        return super.A0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void B(int i10, int i11, List list) {
        k1();
        super.B(i10, i11, list);
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean B0() {
        k1();
        return super.B0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void C(int i10) {
        k1();
        super.C(i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public long C0() {
        k1();
        return super.C0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void D(D1.N.d dVar) {
        k1();
        super.D(dVar);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void D0(int i10) {
        k1();
        super.D0(i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void E(int i10, int i11) {
        k1();
        super.E(i10, i11);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void E0() {
        k1();
        super.E0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void F() {
        k1();
        super.F();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void F0() {
        k1();
        super.F0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.L G() {
        k1();
        return super.G();
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.G G0() {
        k1();
        return super.G0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void H(boolean z10) {
        k1();
        super.H(z10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public long H0() {
        k1();
        return super.H0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void I() {
        k1();
        super.I();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long I0() {
        k1();
        return super.I0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void J0(D1.A a10, long j10) {
        k1();
        super.J0(a10, j10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void K(int i10) {
        k1();
        super.K(i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.A K0() {
        k1();
        return super.K0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.e0 L() {
        k1();
        return super.L();
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean M() {
        k1();
        return super.M();
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean M0(int i10) {
        k1();
        return super.M0(i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public F1.e N() {
        k1();
        return super.N();
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean N0() {
        k1();
        return super.N0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void O(D1.N.d dVar) {
        k1();
        super.O(dVar);
    }

    @Override // D1.AbstractC0740w, D1.N
    public int P() {
        k1();
        return super.P();
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean P0() {
        k1();
        return super.P0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void Q(boolean z10) {
        k1();
        super.Q(z10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean Q0() {
        k1();
        return super.Q0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public int R() {
        k1();
        return super.R();
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.V S() {
        k1();
        return super.S();
    }

    public H6 S0() {
        return new H6(G(), 0, U0(), T0(), T0(), 0, e(), k(), B0(), f0(), Y0(), 0, d1(), e1(), V0(), W0(), i0(), a1(), g1(), a0(), 1, R(), c(), v0(), d(), c1(), I0(), o0(), c0(), Z0(), U());
    }

    @Override // D1.AbstractC0740w, D1.N
    public void T() {
        k1();
        super.T();
    }

    public D1.N.e T0() {
        boolean zM0 = M0(16);
        boolean zM1 = M0(17);
        return new D1.N.e(null, zM1 ? w0() : 0, zM0 ? K0() : null, null, zM1 ? e0() : 0, zM0 ? H0() : 0L, zM0 ? q0() : 0L, zM0 ? P() : -1, zM0 ? l0() : -1);
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.a0 U() {
        k1();
        return super.U();
    }

    public R6 U0() {
        boolean zM0 = M0(16);
        return new R6(T0(), zM0 && o(), SystemClock.elapsedRealtime(), zM0 ? getDuration() : -9223372036854775807L, zM0 ? t0() : 0L, zM0 ? t() : 0, zM0 ? q() : 0L, zM0 ? X() : -9223372036854775807L, zM0 ? d0() : -9223372036854775807L, zM0 ? C0() : 0L);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void V() {
        k1();
        super.V();
    }

    public C0720b V0() {
        return M0(21) ? h0() : C0720b.f3188h;
    }

    @Override // D1.AbstractC0740w, D1.N
    public int W() {
        k1();
        return super.W();
    }

    public F1.e W0() {
        return M0(28) ? N() : F1.e.f5048d;
    }

    @Override // D1.AbstractC0740w, D1.N
    public long X() {
        k1();
        return super.X();
    }

    public D1.A X0() {
        if (M0(16)) {
            return K0();
        }
        return null;
    }

    @Override // D1.AbstractC0740w, D1.N
    public void Y(int i10, long j10) {
        k1();
        super.Y(i10, j10);
    }

    public D1.V Y0() {
        if (M0(17)) {
            return S();
        }
        if (M0(16)) {
            return S().u() ? D1.V.f2983a : new a(this);
        }
        return D1.V.f2983a;
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.N.b Z() {
        k1();
        return super.Z();
    }

    public D1.e0 Z0() {
        return M0(30) ? L() : D1.e0.f3209b;
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean a0() {
        k1();
        return super.a0();
    }

    public int a1() {
        if (M0(23)) {
            return W();
        }
        return 0;
    }

    @Override // D1.AbstractC0740w, D1.N
    public void b0(boolean z10) {
        k1();
        super.b0(z10);
    }

    public long b1() {
        if (M0(16)) {
            return getDuration();
        }
        return -9223372036854775807L;
    }

    @Override // D1.AbstractC0740w, D1.N
    public int c() {
        k1();
        return super.c();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long c0() {
        k1();
        return super.c0();
    }

    public D1.G c1() {
        return M0(18) ? G0() : D1.G.f2813K;
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean d() {
        k1();
        return super.d();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long d0() {
        k1();
        return super.d0();
    }

    public D1.G d1() {
        return M0(18) ? u0() : D1.G.f2813K;
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.M e() {
        k1();
        return super.e();
    }

    @Override // D1.AbstractC0740w, D1.N
    public int e0() {
        k1();
        return super.e0();
    }

    public float e1() {
        if (M0(22)) {
            return g0();
        }
        return 1.0f;
    }

    @Override // D1.AbstractC0740w, D1.N
    public void f(D1.M m10) {
        k1();
        super.f(m10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.i0 f0() {
        k1();
        return super.f0();
    }

    public boolean f1() {
        return M0(16) && Q0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void g() {
        k1();
        super.g();
    }

    @Override // D1.AbstractC0740w, D1.N
    public float g0() {
        k1();
        return super.g0();
    }

    public boolean g1() {
        return M0(23) && A0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long getDuration() {
        k1();
        return super.getDuration();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void h(float f10) {
        k1();
        super.h(f10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public C0720b h0() {
        k1();
        return super.h0();
    }

    public void h1() {
        if (M0(1)) {
            i();
        }
    }

    @Override // D1.AbstractC0740w, D1.N
    public void i() {
        k1();
        super.i();
    }

    @Override // D1.AbstractC0740w, D1.N
    public C0733o i0() {
        k1();
        return super.i0();
    }

    public void i1() {
        if (M0(2)) {
            g();
        }
    }

    @Override // D1.AbstractC0740w, D1.N
    public void j(int i10) {
        k1();
        super.j(i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void j0(int i10, int i11) {
        k1();
        super.j0(i10, i11);
    }

    public void j1() {
        if (M0(4)) {
            v();
        }
    }

    @Override // D1.AbstractC0740w, D1.N
    public int k() {
        k1();
        return super.k();
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean k0() {
        k1();
        return super.k0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void l(long j10) {
        k1();
        super.l(j10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public int l0() {
        k1();
        return super.l0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void m(float f10) {
        k1();
        super.m(f10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void m0(List list, int i10, long j10) {
        k1();
        super.m0(list, i10, j10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void n(Surface surface) {
        k1();
        super.n(surface);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void n0(int i10) {
        k1();
        super.n0(i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean o() {
        k1();
        return super.o();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long o0() {
        k1();
        return super.o0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void p(D1.G g10) {
        k1();
        super.p(g10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void pause() {
        k1();
        super.pause();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long q() {
        k1();
        return super.q();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long q0() {
        k1();
        return super.q0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void r(boolean z10, int i10) {
        k1();
        super.r(z10, i10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void r0(int i10, List list) {
        k1();
        super.r0(i10, list);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void s() {
        k1();
        super.s();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void s0(D1.A a10, boolean z10) {
        k1();
        super.s0(a10, z10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void stop() {
        k1();
        super.stop();
    }

    @Override // D1.AbstractC0740w, D1.N
    public int t() {
        k1();
        return super.t();
    }

    @Override // D1.AbstractC0740w, D1.N
    public long t0() {
        k1();
        return super.t0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void u() {
        k1();
        super.u();
    }

    @Override // D1.AbstractC0740w, D1.N
    public D1.G u0() {
        k1();
        return super.u0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void v() {
        k1();
        super.v();
    }

    @Override // D1.AbstractC0740w, D1.N
    public boolean v0() {
        k1();
        return super.v0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void w(List list, boolean z10) {
        k1();
        super.w(list, z10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public int w0() {
        k1();
        return super.w0();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void x(D1.a0 a0Var) {
        k1();
        super.x(a0Var);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void x0(int i10, int i11) {
        k1();
        super.x0(i10, i11);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void y() {
        k1();
        super.y();
    }

    @Override // D1.AbstractC0740w, D1.N
    public void y0(int i10, int i11, int i12) {
        k1();
        super.y0(i10, i11, i12);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void z(int i10, D1.A a10) {
        k1();
        super.z(i10, a10);
    }

    @Override // D1.AbstractC0740w, D1.N
    public void z0(List list) {
        k1();
        super.z0(list);
    }
}
