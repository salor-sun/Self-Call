package p126ic;

import Tb.w;
import p026bb.n;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
public final class K extends I implements K0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final I f37811t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final S f37812u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(I i10, S s10) {
        super(i10.c1(), i10.d1());
        n.g(i10, "origin");
        n.g(s10, "enhancement");
        this.f37811t = i10;
        this.f37812u = s10;
    }

    @Override // p126ic.M0
    public M0 Y0(boolean z10) {
        return L0.d(M0().Y0(z10), m0().X0().Y0(z10));
    }

    @Override // p126ic.M0
    public M0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return L0.d(M0().a1(r0Var), m0());
    }

    @Override // p126ic.I
    public AbstractC2530d0 b1() {
        return M0().b1();
    }

    @Override // p126ic.I
    public String e1(Tb.n nVar, w wVar) {
        n.g(nVar, "renderer");
        n.g(wVar, "options");
        return wVar.c() ? nVar.S(m0()) : M0().e1(nVar, wVar);
    }

    @Override // p126ic.K0
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public I M0() {
        return this.f37811t;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public K e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        S sA = gVar.a(M0());
        n.e(sA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new K((I) sA, gVar.a(m0()));
    }

    @Override // p126ic.K0
    public S m0() {
        return this.f37812u;
    }

    @Override // p126ic.I
    public String toString() {
        return "[@EnhancedForWarnings(" + m0() + ")] " + M0();
    }
}
