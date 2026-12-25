package androidx.compose.ui.graphics;

import K0.t;
import Z.k;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p001a0.AbstractC1627a0;
import p001a0.Z;
import p001a0.g0;
import p001a0.k0;
import p001a0.t0;
import p001a0.u0;
import p001a0.x0;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class g implements f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private float f21874A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private float f21875B;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f21879F;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private AbstractC1627a0 f21884K;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private k0 f21886M;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f21887q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f21891u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f21892v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f21893w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f21896z;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f21888r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f21889s = 1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f21890t = 1.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f21894x = g0.a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f21895y = g0.a();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private float f21876C = 8.0f;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f21877D = i.f21920a.a();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private x0 f21878E = t0.a();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f21880G = d.f21870a.a();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private long f21881H = k.f19070b.a();

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private K0.d f21882I = K0.f.b(1.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private t f21883J = t.Ltr;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f21885L = c.f21844a.B();

    @Override // androidx.compose.ui.graphics.f
    public float A() {
        return this.f21892v;
    }

    public long B() {
        return this.f21881H;
    }

    @Override // androidx.compose.ui.graphics.f
    public float C() {
        return this.f21891u;
    }

    @Override // androidx.compose.ui.graphics.f
    public float D() {
        return this.f21896z;
    }

    @Override // androidx.compose.ui.graphics.f
    public void E(float f10) {
        if (this.f21891u == f10) {
            return;
        }
        this.f21887q |= 8;
        this.f21891u = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public float F() {
        return this.f21889s;
    }

    public int H() {
        return this.f21880G;
    }

    public final K0.d I() {
        return this.f21882I;
    }

    public final t K() {
        return this.f21883J;
    }

    public final int L() {
        return this.f21887q;
    }

    public final k0 N() {
        return this.f21886M;
    }

    public u0 P() {
        return null;
    }

    @Override // K0.l
    public float P0() {
        return this.f21882I.P0();
    }

    public float Q() {
        return this.f21893w;
    }

    @Override // androidx.compose.ui.graphics.f
    public void R(int i10) {
        if (d.e(this.f21880G, i10)) {
            return;
        }
        this.f21887q |= 32768;
        this.f21880G = i10;
    }

    public x0 S() {
        return this.f21878E;
    }

    public long U() {
        return this.f21895y;
    }

    public final void V() {
        k(1.0f);
        w(1.0f);
        e(1.0f);
        E(0.0f);
        f(0.0f);
        t(0.0f);
        j(g0.a());
        n(g0.a());
        q(0.0f);
        r(0.0f);
        u(0.0f);
        p(8.0f);
        j0(i.f21920a.a());
        Z(t0.a());
        m(false);
        x(null);
        c(null);
        d(c.f21844a.B());
        R(d.f21870a.a());
        a0(k.f19070b.a());
        this.f21886M = null;
        this.f21887q = 0;
    }

    public final void X(K0.d dVar) {
        this.f21882I = dVar;
    }

    public final void Y(t tVar) {
        this.f21883J = tVar;
    }

    @Override // androidx.compose.ui.graphics.f
    public void Z(x0 x0Var) {
        if (n.c(this.f21878E, x0Var)) {
            return;
        }
        this.f21887q |= 8192;
        this.f21878E = x0Var;
    }

    public float a() {
        return this.f21890t;
    }

    public void a0(long j10) {
        this.f21881H = j10;
    }

    public long b() {
        return this.f21894x;
    }

    public final void b0() {
        this.f21886M = S().a(B(), this.f21883J, this.f21882I);
    }

    @Override // androidx.compose.ui.graphics.f
    public void c(AbstractC1627a0 abstractC1627a0) {
        if (n.c(this.f21884K, abstractC1627a0)) {
            return;
        }
        this.f21887q |= 262144;
        this.f21884K = abstractC1627a0;
    }

    @Override // androidx.compose.ui.graphics.f
    public void d(int i10) {
        if (c.E(this.f21885L, i10)) {
            return;
        }
        this.f21887q |= 524288;
        this.f21885L = i10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void e(float f10) {
        if (this.f21890t == f10) {
            return;
        }
        this.f21887q |= 4;
        this.f21890t = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void f(float f10) {
        if (this.f21892v == f10) {
            return;
        }
        this.f21887q |= 16;
        this.f21892v = f10;
    }

    @Override // K0.d
    public float getDensity() {
        return this.f21882I.getDensity();
    }

    @Override // androidx.compose.ui.graphics.f
    public float h() {
        return this.f21874A;
    }

    @Override // androidx.compose.ui.graphics.f
    public long h0() {
        return this.f21877D;
    }

    @Override // androidx.compose.ui.graphics.f
    public float i() {
        return this.f21875B;
    }

    @Override // androidx.compose.ui.graphics.f
    public void j(long j10) {
        if (Z.m(this.f21894x, j10)) {
            return;
        }
        this.f21887q |= 64;
        this.f21894x = j10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void j0(long j10) {
        if (i.c(this.f21877D, j10)) {
            return;
        }
        this.f21887q |= 4096;
        this.f21877D = j10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void k(float f10) {
        if (this.f21888r == f10) {
            return;
        }
        this.f21887q |= 1;
        this.f21888r = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public float l() {
        return this.f21876C;
    }

    @Override // androidx.compose.ui.graphics.f
    public void m(boolean z10) {
        if (this.f21879F != z10) {
            this.f21887q |= 16384;
            this.f21879F = z10;
        }
    }

    @Override // androidx.compose.ui.graphics.f
    public void n(long j10) {
        if (Z.m(this.f21895y, j10)) {
            return;
        }
        this.f21887q |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        this.f21895y = j10;
    }

    public int o() {
        return this.f21885L;
    }

    @Override // androidx.compose.ui.graphics.f
    public void p(float f10) {
        if (this.f21876C == f10) {
            return;
        }
        this.f21887q |= 2048;
        this.f21876C = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void q(float f10) {
        if (this.f21896z == f10) {
            return;
        }
        this.f21887q |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER;
        this.f21896z = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void r(float f10) {
        if (this.f21874A == f10) {
            return;
        }
        this.f21887q |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING;
        this.f21874A = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public float s() {
        return this.f21888r;
    }

    @Override // androidx.compose.ui.graphics.f
    public void t(float f10) {
        if (this.f21893w == f10) {
            return;
        }
        this.f21887q |= 32;
        this.f21893w = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void u(float f10) {
        if (this.f21875B == f10) {
            return;
        }
        this.f21887q |= IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET;
        this.f21875B = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void w(float f10) {
        if (this.f21889s == f10) {
            return;
        }
        this.f21887q |= 2;
        this.f21889s = f10;
    }

    @Override // androidx.compose.ui.graphics.f
    public void x(u0 u0Var) {
        if (n.c(null, u0Var)) {
            return;
        }
        this.f21887q |= 131072;
    }

    public boolean y() {
        return this.f21879F;
    }

    public AbstractC1627a0 z() {
        return this.f21884K;
    }
}
