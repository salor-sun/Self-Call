package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.j;
import androidx.compose.ui.layout.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.AbstractC1627a0;
import p001a0.Z;
import p001a0.u0;
import p026bb.p;
import p170m0.r;
import p170m0.t;
import p198o0.AbstractC2691d0;
import p198o0.AbstractC2695f0;
import p198o0.AbstractC2703k;
import p198o0.D;
import p198o0.x0;
import p296v0.C;

/* JADX INFO: loaded from: classes.dex */
final class h extends androidx.compose.ui.e.c implements D, x0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private float f21897E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private float f21898F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f21899G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private float f21900H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private float f21901I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private float f21902J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private float f21903K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private float f21904L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private float f21905M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private float f21906N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private long f21907O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private p001a0.x0 f21908P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private boolean f21909Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private long f21910R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private long f21911S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private int f21912T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f21913U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private AbstractC1627a0 f21914V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private final boolean f21915W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private Function1 f21916X;

    static final class a extends p implements Function1 {
        a() {
            super(1);
        }

        public final void a(f fVar) {
            fVar.k(h.this.s());
            fVar.w(h.this.F());
            fVar.e(h.this.N1());
            fVar.E(h.this.C());
            fVar.f(h.this.A());
            fVar.t(h.this.U1());
            fVar.q(h.this.D());
            fVar.r(h.this.h());
            fVar.u(h.this.i());
            fVar.p(h.this.l());
            fVar.j0(h.this.h0());
            fVar.Z(h.this.V1());
            fVar.m(h.this.Q1());
            h.this.T1();
            fVar.x(null);
            fVar.j(h.this.O1());
            fVar.n(h.this.W1());
            fVar.R(h.this.S1());
            fVar.d(h.this.P1());
            fVar.c(h.this.R1());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((f) obj);
            return Ma.D.f10906a;
        }
    }

    static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m f21918r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ h f21919s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m mVar, h hVar) {
            super(1);
            this.f21918r = mVar;
            this.f21919s = hVar;
        }

        public final void a(m.a aVar) {
            m.a.Y(aVar, this.f21918r, 0, 0, 0.0f, this.f21919s.f21916X, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((m.a) obj);
            return Ma.D.f10906a;
        }
    }

    public /* synthetic */ h(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, p001a0.x0 x0Var, boolean z10, u0 u0Var, long j11, long j12, int i10, int i11, AbstractC1627a0 abstractC1627a0, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, x0Var, z10, u0Var, j11, j12, i10, i11, abstractC1627a0);
    }

    public final float A() {
        return this.f21901I;
    }

    public final float C() {
        return this.f21900H;
    }

    public final float D() {
        return this.f21903K;
    }

    public final void E(float f10) {
        this.f21900H = f10;
    }

    public final float F() {
        return this.f21898F;
    }

    public final float N1() {
        return this.f21899G;
    }

    public final long O1() {
        return this.f21910R;
    }

    public final int P1() {
        return this.f21913U;
    }

    public final boolean Q1() {
        return this.f21909Q;
    }

    public final void R(int i10) {
        this.f21912T = i10;
    }

    public final AbstractC1627a0 R1() {
        return this.f21914V;
    }

    public final int S1() {
        return this.f21912T;
    }

    public final u0 T1() {
        return null;
    }

    public final float U1() {
        return this.f21902J;
    }

    public final p001a0.x0 V1() {
        return this.f21908P;
    }

    public final long W1() {
        return this.f21911S;
    }

    public final void X1() {
        AbstractC2691d0 abstractC2691d0S2 = AbstractC2703k.i(this, AbstractC2695f0.a(2)).s2();
        if (abstractC2691d0S2 != null) {
            abstractC2691d0S2.h3(this.f21916X, true);
        }
    }

    public final void Z(p001a0.x0 x0Var) {
        this.f21908P = x0Var;
    }

    public final void c(AbstractC1627a0 abstractC1627a0) {
        this.f21914V = abstractC1627a0;
    }

    public final void d(int i10) {
        this.f21913U = i10;
    }

    @Override // p198o0.D
    public t d0(j jVar, r rVar, long j10) {
        m mVarU = rVar.U(j10);
        return j.k0(jVar, mVarU.C0(), mVarU.t0(), null, new b(mVarU, this), 4, null);
    }

    public final void e(float f10) {
        this.f21899G = f10;
    }

    public final void f(float f10) {
        this.f21901I = f10;
    }

    public final float h() {
        return this.f21904L;
    }

    public final long h0() {
        return this.f21907O;
    }

    public final float i() {
        return this.f21905M;
    }

    public final void j(long j10) {
        this.f21910R = j10;
    }

    public final void j0(long j10) {
        this.f21907O = j10;
    }

    public final void k(float f10) {
        this.f21897E = f10;
    }

    public final float l() {
        return this.f21906N;
    }

    public final void m(boolean z10) {
        this.f21909Q = z10;
    }

    public final void n(long j10) {
        this.f21911S = j10;
    }

    public final void p(float f10) {
        this.f21906N = f10;
    }

    public final void q(float f10) {
        this.f21903K = f10;
    }

    public final void r(float f10) {
        this.f21904L = f10;
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return false;
    }

    public final float s() {
        return this.f21897E;
    }

    public final void t(float f10) {
        this.f21902J = f10;
    }

    public String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.f21897E + ", scaleY=" + this.f21898F + ", alpha = " + this.f21899G + ", translationX=" + this.f21900H + ", translationY=" + this.f21901I + ", shadowElevation=" + this.f21902J + ", rotationX=" + this.f21903K + ", rotationY=" + this.f21904L + ", rotationZ=" + this.f21905M + ", cameraDistance=" + this.f21906N + ", transformOrigin=" + ((Object) i.g(this.f21907O)) + ", shape=" + this.f21908P + ", clip=" + this.f21909Q + ", renderEffect=" + ((Object) null) + ", ambientShadowColor=" + ((Object) Z.t(this.f21910R)) + ", spotShadowColor=" + ((Object) Z.t(this.f21911S)) + ", compositingStrategy=" + ((Object) d.g(this.f21912T)) + ", blendMode=" + ((Object) c.G(this.f21913U)) + ", colorFilter=" + this.f21914V + ')';
    }

    public final void u(float f10) {
        this.f21905M = f10;
    }

    public final void w(float f10) {
        this.f21898F = f10;
    }

    @Override // p198o0.x0
    public boolean z() {
        return this.f21915W;
    }

    private h(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, p001a0.x0 x0Var, boolean z10, u0 u0Var, long j11, long j12, int i10, int i11, AbstractC1627a0 abstractC1627a0) {
        this.f21897E = f10;
        this.f21898F = f11;
        this.f21899G = f12;
        this.f21900H = f13;
        this.f21901I = f14;
        this.f21902J = f15;
        this.f21903K = f16;
        this.f21904L = f17;
        this.f21905M = f18;
        this.f21906N = f19;
        this.f21907O = j10;
        this.f21908P = x0Var;
        this.f21909Q = z10;
        this.f21910R = j11;
        this.f21911S = j12;
        this.f21912T = i10;
        this.f21913U = i11;
        this.f21914V = abstractC1627a0;
        this.f21916X = new a();
    }

    @Override // p198o0.x0
    public void P(C c10) {
    }

    public final void x(u0 u0Var) {
    }
}
