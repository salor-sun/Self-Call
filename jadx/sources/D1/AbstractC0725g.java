package D1;

import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: renamed from: D1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0725g implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final V.d f3224a = new V.d();

    protected AbstractC0725g() {
    }

    private int T0() {
        int iK = k();
        if (iK == 1) {
            return 0;
        }
        return iK;
    }

    private void U0(int i10) {
        W0(-1, -9223372036854775807L, i10, false);
    }

    private void V0(int i10) {
        W0(w0(), -9223372036854775807L, i10, true);
    }

    private void X0(long j10, int i10) {
        W0(w0(), j10, i10, false);
    }

    private void Y0(int i10, int i11) {
        W0(i10, -9223372036854775807L, i11, false);
    }

    private void Z0(int i10) {
        int iR0 = R0();
        if (iR0 == -1) {
            U0(i10);
        } else if (iR0 == w0()) {
            V0(i10);
        } else {
            Y0(iR0, i10);
        }
    }

    private void a1(long j10, int i10) {
        long jH0 = H0() + j10;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            jH0 = Math.min(jH0, duration);
        }
        X0(Math.max(jH0, 0L), i10);
    }

    private void b1(int i10) {
        int iS0 = S0();
        if (iS0 == -1) {
            U0(i10);
        } else if (iS0 == w0()) {
            V0(i10);
        } else {
            Y0(iS0, i10);
        }
    }

    @Override // D1.N
    public final void C(int i10) {
        E(i10, i10 + 1);
    }

    @Override // D1.N
    public final void E0() {
        a1(o0(), 12);
    }

    @Override // D1.N
    public final void F() {
        if (S().u() || o()) {
            U0(7);
            return;
        }
        boolean zK0 = k0();
        if (Q0() && !P0()) {
            if (zK0) {
                b1(7);
                return;
            } else {
                U0(7);
                return;
            }
        }
        if (!zK0 || H0() > c0()) {
            X0(0L, 7);
        } else {
            b1(7);
        }
    }

    @Override // D1.N
    public final void F0() {
        a1(-I0(), 11);
    }

    @Override // D1.N
    public final void I() {
        Z0(8);
    }

    @Override // D1.N
    public final void J0(A a10, long j10) {
        m0(AbstractC1937u.G(a10), 0, j10);
    }

    @Override // D1.N
    public final A K0() {
        V vS = S();
        if (vS.u()) {
            return null;
        }
        return vS.r(w0(), this.f3224a).f3021c;
    }

    @Override // D1.N
    public final boolean L0() {
        return true;
    }

    @Override // D1.N
    public final boolean M() {
        return R0() != -1;
    }

    @Override // D1.N
    public final boolean M0(int i10) {
        return Z().c(i10);
    }

    @Override // D1.N
    public final boolean N0() {
        V vS = S();
        return !vS.u() && vS.r(w0(), this.f3224a).f3027i;
    }

    @Override // D1.N
    public final boolean P0() {
        V vS = S();
        return !vS.u() && vS.r(w0(), this.f3224a).f3026h;
    }

    @Override // D1.N
    public final boolean Q0() {
        V vS = S();
        return !vS.u() && vS.r(w0(), this.f3224a).g();
    }

    public final int R0() {
        V vS = S();
        if (vS.u()) {
            return -1;
        }
        return vS.i(w0(), T0(), B0());
    }

    public final int S0() {
        V vS = S();
        if (vS.u()) {
            return -1;
        }
        return vS.p(w0(), T0(), B0());
    }

    @Override // D1.N
    public final void V() {
        if (S().u() || o()) {
            U0(9);
            return;
        }
        if (M()) {
            Z0(9);
        } else if (Q0() && N0()) {
            Y0(w0(), 9);
        } else {
            U0(9);
        }
    }

    protected abstract void W0(int i10, long j10, int i11, boolean z10);

    @Override // D1.N
    public final long X() {
        V vS = S();
        if (vS.u() || vS.r(w0(), this.f3224a).f3024f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (this.f3224a.b() - this.f3224a.f3024f) - q0();
    }

    @Override // D1.N
    public final void Y(int i10, long j10) {
        W0(i10, j10, 10, false);
    }

    @Override // D1.N
    public final long d0() {
        V vS = S();
        if (vS.u()) {
            return -9223372036854775807L;
        }
        return vS.r(w0(), this.f3224a).e();
    }

    @Override // D1.N
    public final void h(float f10) {
        f(e().d(f10));
    }

    @Override // D1.N
    public final void i() {
        H(true);
    }

    @Override // D1.N
    public final boolean k0() {
        return S0() != -1;
    }

    @Override // D1.N
    public final void l(long j10) {
        X0(j10, 5);
    }

    @Override // D1.N
    public final void n0(int i10) {
        Y0(i10, 10);
    }

    @Override // D1.N
    public final void pause() {
        H(false);
    }

    @Override // D1.N
    public final void s() {
        E(0, Integer.MAX_VALUE);
    }

    @Override // D1.N
    public final void s0(A a10, boolean z10) {
        w(AbstractC1937u.G(a10), z10);
    }

    @Override // D1.N
    public final int t() {
        long jT0 = t0();
        long duration = getDuration();
        if (jT0 == -9223372036854775807L || duration == -9223372036854775807L) {
            return 0;
        }
        if (duration == 0) {
            return 100;
        }
        return G1.Y.r(G1.Y.e1(jT0, duration), 0, 100);
    }

    @Override // D1.N
    public final void u() {
        b1(6);
    }

    @Override // D1.N
    public final void v() {
        Y0(w0(), 4);
    }

    @Override // D1.N
    public final boolean v0() {
        return c() == 3 && a0() && R() == 0;
    }

    @Override // D1.N
    public final void x0(int i10, int i11) {
        if (i10 != i11) {
            y0(i10, i10 + 1, i11);
        }
    }

    @Override // D1.N
    public final void z(int i10, A a10) {
        B(i10, i10 + 1, AbstractC1937u.G(a10));
    }

    @Override // D1.N
    public final void z0(List list) {
        r0(Integer.MAX_VALUE, list);
    }
}
