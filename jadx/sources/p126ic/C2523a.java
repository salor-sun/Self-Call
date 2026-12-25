package p126ic;

import p026bb.n;
import p140jc.g;

/* JADX INFO: renamed from: ic.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2523a extends A {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC2530d0 f37852r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC2530d0 f37853s;

    public C2523a(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        n.g(abstractC2530d0, "delegate");
        n.g(abstractC2530d1, "abbreviation");
        this.f37852r = abstractC2530d0;
        this.f37853s = abstractC2530d1;
    }

    public final AbstractC2530d0 M() {
        return d1();
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return new C2523a(d1().a1(r0Var), this.f37853s);
    }

    @Override // p126ic.A
    protected AbstractC2530d0 d1() {
        return this.f37852r;
    }

    public final AbstractC2530d0 g1() {
        return this.f37853s;
    }

    @Override // p126ic.AbstractC2530d0
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public C2523a Y0(boolean z10) {
        return new C2523a(d1().Y0(z10), this.f37853s.Y0(z10));
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C2523a e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        S sA = gVar.a(d1());
        n.e(sA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        S sA2 = gVar.a(this.f37853s);
        n.e(sA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new C2523a((AbstractC2530d0) sA, (AbstractC2530d0) sA2);
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public C2523a f1(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "delegate");
        return new C2523a(abstractC2530d0, this.f37853s);
    }
}
