package androidx.media3.exoplayer;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.InterfaceC0887i;
import M1.K1;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.exoplayer.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1830h implements N0, O0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f24773A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f24774B;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f24776D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f24777E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Z1.D.b f24779G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private O0.a f24780H;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f24782r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private L1.J f24784t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f24785u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private K1 f24786v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private InterfaceC0887i f24787w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f24788x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Z1.c0 f24789y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C0739v[] f24790z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f24781q = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final L1.F f24783s = new L1.F();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f24775C = Long.MIN_VALUE;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private D1.V f24778F = D1.V.f2983a;

    public AbstractC1830h(int i10) {
        this.f24782r = i10;
    }

    private void q0(long j10, boolean z10) {
        this.f24776D = false;
        this.f24774B = j10;
        this.f24775C = j10;
        h0(j10, z10);
    }

    @Override // androidx.media3.exoplayer.N0
    public final void D(int i10, K1 k10, InterfaceC0887i interfaceC0887i) {
        this.f24785u = i10;
        this.f24786v = k10;
        this.f24787w = interfaceC0887i;
        g0();
    }

    @Override // androidx.media3.exoplayer.N0
    public final void F(C0739v[] c0739vArr, Z1.c0 c0Var, long j10, long j11, Z1.D.b bVar) {
        AbstractC0879a.g(!this.f24776D);
        this.f24789y = c0Var;
        this.f24779G = bVar;
        if (this.f24775C == Long.MIN_VALUE) {
            this.f24775C = j10;
        }
        this.f24790z = c0739vArr;
        this.f24773A = j11;
        n0(c0739vArr, j10, j11, bVar);
    }

    @Override // androidx.media3.exoplayer.N0
    public final O0 G() {
        return this;
    }

    @Override // androidx.media3.exoplayer.O0
    public final void H(O0.a aVar) {
        synchronized (this.f24781q) {
            this.f24780H = aVar;
        }
    }

    public int L() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.N0
    public final Z1.c0 M() {
        return this.f24789y;
    }

    @Override // androidx.media3.exoplayer.N0
    public final long N() {
        return this.f24775C;
    }

    @Override // androidx.media3.exoplayer.N0
    public final void O(long j10) {
        q0(j10, false);
    }

    @Override // androidx.media3.exoplayer.N0
    public L1.H P() {
        return null;
    }

    @Override // androidx.media3.exoplayer.N0
    public final void Q(D1.V v10) {
        if (Objects.equals(this.f24778F, v10)) {
            return;
        }
        this.f24778F = v10;
        o0(v10);
    }

    protected final C1851s S(Throwable th, C0739v c0739v, int i10) {
        return T(th, c0739v, false, i10);
    }

    protected final C1851s T(Throwable th, C0739v c0739v, boolean z10, int i10) {
        int iR;
        if (c0739v == null || this.f24777E) {
            iR = 4;
        } else {
            this.f24777E = true;
            try {
                iR = O0.R(b(c0739v));
                this.f24777E = false;
            } catch (C1851s unused) {
                this.f24777E = false;
                iR = 4;
            } catch (Throwable th2) {
                this.f24777E = false;
                throw th2;
            }
        }
        return C1851s.i(th, getName(), X(), c0739v, iR, this.f24779G, z10, i10);
    }

    protected final InterfaceC0887i U() {
        return (InterfaceC0887i) AbstractC0879a.e(this.f24787w);
    }

    protected final L1.J V() {
        return (L1.J) AbstractC0879a.e(this.f24784t);
    }

    protected final L1.F W() {
        this.f24783s.a();
        return this.f24783s;
    }

    protected final int X() {
        return this.f24785u;
    }

    protected final long Y() {
        return this.f24774B;
    }

    protected final K1 Z() {
        return (K1) AbstractC0879a.e(this.f24786v);
    }

    @Override // androidx.media3.exoplayer.N0
    public final void a() {
        AbstractC0879a.g(this.f24788x == 0);
        i0();
    }

    protected final C0739v[] a0() {
        return (C0739v[]) AbstractC0879a.e(this.f24790z);
    }

    protected final long b0() {
        return this.f24773A;
    }

    protected final D1.V c0() {
        return this.f24778F;
    }

    @Override // androidx.media3.exoplayer.N0, androidx.media3.exoplayer.O0
    public final int d() {
        return this.f24782r;
    }

    protected final boolean d0() {
        return j() ? this.f24776D : ((Z1.c0) AbstractC0879a.e(this.f24789y)).g();
    }

    @Override // androidx.media3.exoplayer.N0
    public final void disable() {
        AbstractC0879a.g(this.f24788x == 1);
        this.f24783s.a();
        this.f24788x = 0;
        this.f24789y = null;
        this.f24790z = null;
        this.f24776D = false;
        e0();
        this.f24779G = null;
    }

    protected abstract void e0();

    protected void f0(boolean z10, boolean z11) {
    }

    protected void g0() {
    }

    @Override // androidx.media3.exoplayer.N0
    public final int getState() {
        return this.f24788x;
    }

    @Override // androidx.media3.exoplayer.O0
    public final void h() {
        synchronized (this.f24781q) {
            this.f24780H = null;
        }
    }

    protected abstract void h0(long j10, boolean z10);

    protected void i0() {
    }

    @Override // androidx.media3.exoplayer.N0
    public final boolean j() {
        return this.f24775C == Long.MIN_VALUE;
    }

    protected final void j0() {
        O0.a aVar;
        synchronized (this.f24781q) {
            aVar = this.f24780H;
        }
        if (aVar != null) {
            aVar.a(this);
        }
    }

    protected void k0() {
    }

    protected void l0() {
    }

    protected void m0() {
    }

    @Override // androidx.media3.exoplayer.N0
    public final void n() {
        this.f24776D = true;
    }

    protected final int p0(L1.F f10, K1.f fVar, int i10) {
        int iS = ((Z1.c0) AbstractC0879a.e(this.f24789y)).s(f10, fVar, i10);
        if (iS != -4) {
            if (iS == -5) {
                C0739v c0739v = (C0739v) AbstractC0879a.e(f10.f8466b);
                if (c0739v.f3362t != Long.MAX_VALUE) {
                    f10.f8466b = c0739v.b().C0(c0739v.f3362t + this.f24773A).P();
                }
            }
            return iS;
        }
        if (fVar.o()) {
            this.f24775C = Long.MIN_VALUE;
            return this.f24776D ? -4 : -3;
        }
        long j10 = fVar.f8133v + this.f24773A;
        fVar.f8133v = j10;
        this.f24775C = Math.max(this.f24775C, j10);
        return iS;
    }

    @Override // androidx.media3.exoplayer.N0
    public final void r(L1.J j10, C0739v[] c0739vArr, Z1.c0 c0Var, long j11, boolean z10, boolean z11, long j12, long j13, Z1.D.b bVar) {
        AbstractC0879a.g(this.f24788x == 0);
        this.f24784t = j10;
        this.f24779G = bVar;
        this.f24788x = 1;
        f0(z10, z11);
        F(c0739vArr, c0Var, j12, j13, bVar);
        q0(j12, z10);
    }

    protected int r0(long j10) {
        return ((Z1.c0) AbstractC0879a.e(this.f24789y)).r(j10 - this.f24773A);
    }

    @Override // androidx.media3.exoplayer.N0
    public final void reset() {
        AbstractC0879a.g(this.f24788x == 0);
        this.f24783s.a();
        k0();
    }

    @Override // androidx.media3.exoplayer.N0
    public final void start() {
        AbstractC0879a.g(this.f24788x == 1);
        this.f24788x = 2;
        l0();
    }

    @Override // androidx.media3.exoplayer.N0
    public final void stop() {
        AbstractC0879a.g(this.f24788x == 2);
        this.f24788x = 1;
        m0();
    }

    @Override // androidx.media3.exoplayer.L0.b
    public void v(int i10, Object obj) {
    }

    @Override // androidx.media3.exoplayer.N0
    public final void w() {
        ((Z1.c0) AbstractC0879a.e(this.f24789y)).b();
    }

    @Override // androidx.media3.exoplayer.N0
    public final boolean z() {
        return this.f24776D;
    }

    protected void o0(D1.V v10) {
    }

    protected void n0(C0739v[] c0739vArr, long j10, long j11, Z1.D.b bVar) {
    }
}
