package p126ic;

import p026bb.n;

/* JADX INFO: renamed from: ic.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2534f0 extends B {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final r0 f37869s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2534f0(AbstractC2530d0 abstractC2530d0, r0 r0Var) {
        super(abstractC2530d0);
        n.g(abstractC2530d0, "delegate");
        n.g(r0Var, "attributes");
        this.f37869s = r0Var;
    }

    @Override // p126ic.A, p126ic.S
    public r0 T0() {
        return this.f37869s;
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public C2534f0 f1(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "delegate");
        return new C2534f0(abstractC2530d0, T0());
    }
}
