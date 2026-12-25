package D1;

import android.os.Looper;
import android.view.Surface;
import java.util.List;

/* JADX INFO: renamed from: D1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0740w implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f3410a;

    /* JADX INFO: renamed from: D1.w$a */
    private static final class a implements N.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC0740w f3411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final N.d f3412b;

        public a(AbstractC0740w abstractC0740w, N.d dVar) {
            this.f3411a = abstractC0740w;
            this.f3412b = dVar;
        }

        @Override // D1.N.d
        public void D(int i10) {
            this.f3412b.D(i10);
        }

        @Override // D1.N.d
        public void E(boolean z10) {
            this.f3412b.f0(z10);
        }

        @Override // D1.N.d
        public void F(N.e eVar, N.e eVar2, int i10) {
            this.f3412b.F(eVar, eVar2, i10);
        }

        @Override // D1.N.d
        public void H(int i10) {
            this.f3412b.H(i10);
        }

        @Override // D1.N.d
        public void I(N.b bVar) {
            this.f3412b.I(bVar);
        }

        @Override // D1.N.d
        public void L(boolean z10) {
            this.f3412b.L(z10);
        }

        @Override // D1.N.d
        public void M(V v10, int i10) {
            this.f3412b.M(v10, i10);
        }

        @Override // D1.N.d
        public void O(int i10, boolean z10) {
            this.f3412b.O(i10, z10);
        }

        @Override // D1.N.d
        public void P(L l10) {
            this.f3412b.P(l10);
        }

        @Override // D1.N.d
        public void Q(long j10) {
            this.f3412b.Q(j10);
        }

        @Override // D1.N.d
        public void S() {
            this.f3412b.S();
        }

        @Override // D1.N.d
        public void V(A a10, int i10) {
            this.f3412b.V(a10, i10);
        }

        @Override // D1.N.d
        public void W(int i10, int i11) {
            this.f3412b.W(i10, i11);
        }

        @Override // D1.N.d
        public void X(C0720b c0720b) {
            this.f3412b.X(c0720b);
        }

        @Override // D1.N.d
        public void Y(G g10) {
            this.f3412b.Y(g10);
        }

        @Override // D1.N.d
        public void a0(C0733o c0733o) {
            this.f3412b.a0(c0733o);
        }

        @Override // D1.N.d
        public void b(i0 i0Var) {
            this.f3412b.b(i0Var);
        }

        @Override // D1.N.d
        public void b0(a0 a0Var) {
            this.f3412b.b0(a0Var);
        }

        @Override // D1.N.d
        public void c(int i10) {
            this.f3412b.c(i10);
        }

        @Override // D1.N.d
        public void c0(e0 e0Var) {
            this.f3412b.c0(e0Var);
        }

        @Override // D1.N.d
        public void d0(int i10) {
            this.f3412b.d0(i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f3411a.equals(aVar.f3411a)) {
                return this.f3412b.equals(aVar.f3412b);
            }
            return false;
        }

        @Override // D1.N.d
        public void f(boolean z10) {
            this.f3412b.f(z10);
        }

        @Override // D1.N.d
        public void f0(boolean z10) {
            this.f3412b.f0(z10);
        }

        @Override // D1.N.d
        public void g0(G g10) {
            this.f3412b.g0(g10);
        }

        public int hashCode() {
            return (this.f3411a.hashCode() * 31) + this.f3412b.hashCode();
        }

        @Override // D1.N.d
        public void k0(float f10) {
            this.f3412b.k0(f10);
        }

        @Override // D1.N.d
        public void m(F1.e eVar) {
            this.f3412b.m(eVar);
        }

        @Override // D1.N.d
        public void m0(L l10) {
            this.f3412b.m0(l10);
        }

        @Override // D1.N.d
        public void n(List list) {
            this.f3412b.n(list);
        }

        @Override // D1.N.d
        public void p(M m10) {
            this.f3412b.p(m10);
        }

        @Override // D1.N.d
        public void p0(N n10, N.c cVar) {
            this.f3412b.p0(this.f3411a, cVar);
        }

        @Override // D1.N.d
        public void q0(boolean z10, int i10) {
            this.f3412b.q0(z10, i10);
        }

        @Override // D1.N.d
        public void s0(long j10) {
            this.f3412b.s0(j10);
        }

        @Override // D1.N.d
        public void v0(long j10) {
            this.f3412b.v0(j10);
        }

        @Override // D1.N.d
        public void w(int i10) {
            this.f3412b.w(i10);
        }

        @Override // D1.N.d
        public void w0(boolean z10, int i10) {
            this.f3412b.w0(z10, i10);
        }

        @Override // D1.N.d
        public void x0(boolean z10) {
            this.f3412b.x0(z10);
        }

        @Override // D1.N.d
        public void z(H h10) {
            this.f3412b.z(h10);
        }
    }

    public AbstractC0740w(N n10) {
        this.f3410a = n10;
    }

    @Override // D1.N
    public void A(int i10) {
        this.f3410a.A(i10);
    }

    @Override // D1.N
    public boolean A0() {
        return this.f3410a.A0();
    }

    @Override // D1.N
    public void B(int i10, int i11, List list) {
        this.f3410a.B(i10, i11, list);
    }

    @Override // D1.N
    public boolean B0() {
        return this.f3410a.B0();
    }

    @Override // D1.N
    public void C(int i10) {
        this.f3410a.C(i10);
    }

    @Override // D1.N
    public long C0() {
        return this.f3410a.C0();
    }

    @Override // D1.N
    public void D(N.d dVar) {
        this.f3410a.D(new a(this, dVar));
    }

    @Override // D1.N
    public void D0(int i10) {
        this.f3410a.D0(i10);
    }

    @Override // D1.N
    public void E(int i10, int i11) {
        this.f3410a.E(i10, i11);
    }

    @Override // D1.N
    public void E0() {
        this.f3410a.E0();
    }

    @Override // D1.N
    public void F() {
        this.f3410a.F();
    }

    @Override // D1.N
    public void F0() {
        this.f3410a.F0();
    }

    @Override // D1.N
    public L G() {
        return this.f3410a.G();
    }

    @Override // D1.N
    public G G0() {
        return this.f3410a.G0();
    }

    @Override // D1.N
    public void H(boolean z10) {
        this.f3410a.H(z10);
    }

    @Override // D1.N
    public long H0() {
        return this.f3410a.H0();
    }

    @Override // D1.N
    public void I() {
        this.f3410a.I();
    }

    @Override // D1.N
    public long I0() {
        return this.f3410a.I0();
    }

    @Override // D1.N
    public void J(C0720b c0720b, boolean z10) {
        this.f3410a.J(c0720b, z10);
    }

    @Override // D1.N
    public void J0(A a10, long j10) {
        this.f3410a.J0(a10, j10);
    }

    @Override // D1.N
    public void K(int i10) {
        this.f3410a.K(i10);
    }

    @Override // D1.N
    public A K0() {
        return this.f3410a.K0();
    }

    @Override // D1.N
    public e0 L() {
        return this.f3410a.L();
    }

    @Override // D1.N
    public boolean L0() {
        return this.f3410a.L0();
    }

    @Override // D1.N
    public boolean M() {
        return this.f3410a.M();
    }

    @Override // D1.N
    public boolean M0(int i10) {
        return this.f3410a.M0(i10);
    }

    @Override // D1.N
    public F1.e N() {
        return this.f3410a.N();
    }

    @Override // D1.N
    public boolean N0() {
        return this.f3410a.N0();
    }

    @Override // D1.N
    public void O(N.d dVar) {
        this.f3410a.O(new a(this, dVar));
    }

    @Override // D1.N
    public Looper O0() {
        return this.f3410a.O0();
    }

    @Override // D1.N
    public int P() {
        return this.f3410a.P();
    }

    @Override // D1.N
    public boolean P0() {
        return this.f3410a.P0();
    }

    @Override // D1.N
    public void Q(boolean z10) {
        this.f3410a.Q(z10);
    }

    @Override // D1.N
    public boolean Q0() {
        return this.f3410a.Q0();
    }

    @Override // D1.N
    public int R() {
        return this.f3410a.R();
    }

    public N R0() {
        return this.f3410a;
    }

    @Override // D1.N
    public V S() {
        return this.f3410a.S();
    }

    @Override // D1.N
    public void T() {
        this.f3410a.T();
    }

    @Override // D1.N
    public a0 U() {
        return this.f3410a.U();
    }

    @Override // D1.N
    public void V() {
        this.f3410a.V();
    }

    @Override // D1.N
    public int W() {
        return this.f3410a.W();
    }

    @Override // D1.N
    public long X() {
        return this.f3410a.X();
    }

    @Override // D1.N
    public void Y(int i10, long j10) {
        this.f3410a.Y(i10, j10);
    }

    @Override // D1.N
    public N.b Z() {
        return this.f3410a.Z();
    }

    @Override // D1.N
    public boolean a0() {
        return this.f3410a.a0();
    }

    @Override // D1.N
    public void b0(boolean z10) {
        this.f3410a.b0(z10);
    }

    @Override // D1.N
    public int c() {
        return this.f3410a.c();
    }

    @Override // D1.N
    public long c0() {
        return this.f3410a.c0();
    }

    @Override // D1.N
    public boolean d() {
        return this.f3410a.d();
    }

    @Override // D1.N
    public long d0() {
        return this.f3410a.d0();
    }

    @Override // D1.N
    public M e() {
        return this.f3410a.e();
    }

    @Override // D1.N
    public int e0() {
        return this.f3410a.e0();
    }

    @Override // D1.N
    public void f(M m10) {
        this.f3410a.f(m10);
    }

    @Override // D1.N
    public i0 f0() {
        return this.f3410a.f0();
    }

    @Override // D1.N
    public void g() {
        this.f3410a.g();
    }

    @Override // D1.N
    public float g0() {
        return this.f3410a.g0();
    }

    @Override // D1.N
    public long getDuration() {
        return this.f3410a.getDuration();
    }

    @Override // D1.N
    public void h(float f10) {
        this.f3410a.h(f10);
    }

    @Override // D1.N
    public C0720b h0() {
        return this.f3410a.h0();
    }

    @Override // D1.N
    public void i() {
        this.f3410a.i();
    }

    @Override // D1.N
    public C0733o i0() {
        return this.f3410a.i0();
    }

    @Override // D1.N
    public void j(int i10) {
        this.f3410a.j(i10);
    }

    @Override // D1.N
    public void j0(int i10, int i11) {
        this.f3410a.j0(i10, i11);
    }

    @Override // D1.N
    public int k() {
        return this.f3410a.k();
    }

    @Override // D1.N
    public boolean k0() {
        return this.f3410a.k0();
    }

    @Override // D1.N
    public void l(long j10) {
        this.f3410a.l(j10);
    }

    @Override // D1.N
    public int l0() {
        return this.f3410a.l0();
    }

    @Override // D1.N
    public void m(float f10) {
        this.f3410a.m(f10);
    }

    @Override // D1.N
    public void m0(List list, int i10, long j10) {
        this.f3410a.m0(list, i10, j10);
    }

    @Override // D1.N
    public void n(Surface surface) {
        this.f3410a.n(surface);
    }

    @Override // D1.N
    public void n0(int i10) {
        this.f3410a.n0(i10);
    }

    @Override // D1.N
    public boolean o() {
        return this.f3410a.o();
    }

    @Override // D1.N
    public long o0() {
        return this.f3410a.o0();
    }

    @Override // D1.N
    public void p(G g10) {
        this.f3410a.p(g10);
    }

    @Override // D1.N
    public void pause() {
        this.f3410a.pause();
    }

    @Override // D1.N
    public long q() {
        return this.f3410a.q();
    }

    @Override // D1.N
    public long q0() {
        return this.f3410a.q0();
    }

    @Override // D1.N
    public void r(boolean z10, int i10) {
        this.f3410a.r(z10, i10);
    }

    @Override // D1.N
    public void r0(int i10, List list) {
        this.f3410a.r0(i10, list);
    }

    @Override // D1.N
    public void s() {
        this.f3410a.s();
    }

    @Override // D1.N
    public void s0(A a10, boolean z10) {
        this.f3410a.s0(a10, z10);
    }

    @Override // D1.N
    public void stop() {
        this.f3410a.stop();
    }

    @Override // D1.N
    public int t() {
        return this.f3410a.t();
    }

    @Override // D1.N
    public long t0() {
        return this.f3410a.t0();
    }

    @Override // D1.N
    public void u() {
        this.f3410a.u();
    }

    @Override // D1.N
    public G u0() {
        return this.f3410a.u0();
    }

    @Override // D1.N
    public void v() {
        this.f3410a.v();
    }

    @Override // D1.N
    public boolean v0() {
        return this.f3410a.v0();
    }

    @Override // D1.N
    public void w(List list, boolean z10) {
        this.f3410a.w(list, z10);
    }

    @Override // D1.N
    public int w0() {
        return this.f3410a.w0();
    }

    @Override // D1.N
    public void x(a0 a0Var) {
        this.f3410a.x(a0Var);
    }

    @Override // D1.N
    public void x0(int i10, int i11) {
        this.f3410a.x0(i10, i11);
    }

    @Override // D1.N
    public void y() {
        this.f3410a.y();
    }

    @Override // D1.N
    public void y0(int i10, int i11, int i12) {
        this.f3410a.y0(i10, i11, i12);
    }

    @Override // D1.N
    public void z(int i10, A a10) {
        this.f3410a.z(i10, a10);
    }

    @Override // D1.N
    public void z0(List list) {
        this.f3410a.z0(list);
    }
}
