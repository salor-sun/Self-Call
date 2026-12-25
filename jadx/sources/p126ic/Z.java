package p126ic;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
final class Z extends B {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(AbstractC2530d0 abstractC2530d0) {
        super(abstractC2530d0);
        n.g(abstractC2530d0, "delegate");
    }

    @Override // p126ic.A, p126ic.S
    public boolean V0() {
        return false;
    }

    @Override // p126ic.A
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public Z f1(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "delegate");
        return new Z(abstractC2530d0);
    }
}
