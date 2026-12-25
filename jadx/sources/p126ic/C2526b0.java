package p126ic;

import p026bb.n;

/* JADX INFO: renamed from: ic.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2526b0 extends B {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2526b0(AbstractC2530d0 abstractC2530d0) {
        super(abstractC2530d0);
        n.g(abstractC2530d0, "delegate");
    }

    @Override // p126ic.A, p126ic.S
    public boolean V0() {
        return true;
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public C2526b0 f1(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "delegate");
        return new C2526b0(abstractC2530d0);
    }
}
