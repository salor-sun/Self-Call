package p126ic;

import p026bb.n;
import p140jc.g;

/* JADX INFO: renamed from: ic.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2536g0 extends A implements K0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC2530d0 f37874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final S f37875s;

    public C2536g0(AbstractC2530d0 abstractC2530d0, S s10) {
        n.g(abstractC2530d0, "delegate");
        n.g(s10, "enhancement");
        this.f37874r = abstractC2530d0;
        this.f37875s = s10;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: b1 */
    public AbstractC2530d0 Y0(boolean z10) {
        M0 m0D = L0.d(M0().Y0(z10), m0().X0().Y0(z10));
        n.e(m0D, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC2530d0) m0D;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        M0 m0D = L0.d(M0().a1(r0Var), m0());
        n.e(m0D, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (AbstractC2530d0) m0D;
    }

    @Override // p126ic.A
    protected AbstractC2530d0 d1() {
        return this.f37874r;
    }

    @Override // p126ic.K0
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 M0() {
        return d1();
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C2536g0 e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        S sA = gVar.a(d1());
        n.e(sA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C2536g0((AbstractC2530d0) sA, gVar.a(m0()));
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public C2536g0 f1(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "delegate");
        return new C2536g0(abstractC2530d0, m0());
    }

    @Override // p126ic.K0
    public S m0() {
        return this.f37875s;
    }

    @Override // p126ic.AbstractC2530d0
    public String toString() {
        return "[@EnhancedForWarnings(" + m0() + ")] " + M0();
    }
}
