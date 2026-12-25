package androidx.compose.foundation;

import K0.t;
import Ma.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.P;
import p001a0.Z;
import p001a0.k0;
import p001a0.l0;
import p001a0.t0;
import p198o0.AbstractC2701i0;
import p198o0.AbstractC2712u;
import p198o0.InterfaceC2699h0;
import p198o0.InterfaceC2711t;
import p198o0.x0;
import p296v0.C;

/* JADX INFO: loaded from: classes.dex */
final class d extends androidx.compose.ui.e.c implements InterfaceC2711t, InterfaceC2699h0, x0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f21468E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private P f21469F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private float f21470G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private p001a0.x0 f21471H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final boolean f21472I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final boolean f21473J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f21474K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private t f21475L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private k0 f21476M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private p001a0.x0 f21477N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private k0 f21478O;

    public /* synthetic */ d(long j10, P p10, float f10, p001a0.x0 x0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, p10, f10, x0Var);
    }

    private final void N1(p029c0.c cVar) {
        p029c0.c cVar2;
        k0 k0VarP1 = P1(cVar);
        if (Z.m(this.f21468E, Z.f19739b.e())) {
            cVar2 = cVar;
        } else {
            cVar2 = cVar;
            l0.d(cVar2, k0VarP1, this.f21468E, 0.0f, null, null, 0, 60, null);
        }
        P p10 = this.f21469F;
        if (p10 != null) {
            l0.b(cVar2, k0VarP1, p10, this.f21470G, null, null, 0, 56, null);
        }
    }

    private final void O1(p029c0.c cVar) {
        if (!Z.m(this.f21468E, Z.f19739b.e())) {
            p029c0.f.h1(cVar, this.f21468E, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        P p10 = this.f21469F;
        if (p10 != null) {
            p029c0.f.G0(cVar, p10, 0L, 0L, this.f21470G, null, null, 0, 118, null);
        }
    }

    private final k0 P1(final p029c0.c cVar) {
        k0 k0Var;
        if (Z.k.f(cVar.B(), this.f21474K) && cVar.getLayoutDirection() == this.f21475L && p026bb.n.c(this.f21477N, this.f21471H)) {
            k0Var = this.f21476M;
            p026bb.n.d(k0Var);
        } else {
            AbstractC2701i0.a(this, new p012ab.a() { // from class: androidx.compose.foundation.c
                @Override // p012ab.a
                public final Object invoke() {
                    return d.Q1(this.f21466q, cVar);
                }
            });
            k0Var = this.f21478O;
            this.f21478O = null;
        }
        this.f21476M = k0Var;
        this.f21474K = cVar.B();
        this.f21475L = cVar.getLayoutDirection();
        this.f21477N = this.f21471H;
        p026bb.n.d(k0Var);
        return k0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D Q1(d dVar, p029c0.c cVar) {
        dVar.f21478O = dVar.f21471H.a(cVar.B(), cVar.getLayoutDirection(), cVar);
        return D.f10906a;
    }

    public final void R1(P p10) {
        this.f21469F = p10;
    }

    public final void S1(long j10) {
        this.f21468E = j10;
    }

    public final void Z(p001a0.x0 x0Var) {
        this.f21471H = x0Var;
    }

    public final void e(float f10) {
        this.f21470G = f10;
    }

    @Override // p198o0.InterfaceC2699h0
    public void g0() {
        this.f21474K = Z.k.f19070b.a();
        this.f21475L = null;
        this.f21476M = null;
        this.f21477N = null;
        AbstractC2712u.a(this);
    }

    @Override // p198o0.InterfaceC2711t
    public void o(p029c0.c cVar) {
        if (this.f21471H == t0.a()) {
            O1(cVar);
        } else {
            N1(cVar);
        }
        cVar.g1();
    }

    @Override // androidx.compose.ui.e.c
    public boolean r1() {
        return this.f21472I;
    }

    @Override // p198o0.x0
    public boolean z() {
        return this.f21473J;
    }

    private d(long j10, P p10, float f10, p001a0.x0 x0Var) {
        this.f21468E = j10;
        this.f21469F = p10;
        this.f21470G = f10;
        this.f21471H = x0Var;
        this.f21474K = Z.k.f19070b.a();
    }

    @Override // p198o0.x0
    public void P(C c10) {
    }
}
