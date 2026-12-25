package p126ic;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B extends A {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC2530d0 f37778r;

    public B(AbstractC2530d0 abstractC2530d0) {
        n.g(abstractC2530d0, "delegate");
        this.f37778r = abstractC2530d0;
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: b1 */
    public AbstractC2530d0 Y0(boolean z10) {
        return z10 == V0() ? this : d1().Y0(z10).a1(T0());
    }

    @Override // p126ic.M0
    /* JADX INFO: renamed from: c1 */
    public AbstractC2530d0 a1(r0 r0Var) {
        n.g(r0Var, "newAttributes");
        return r0Var != T0() ? new C2534f0(this, r0Var) : this;
    }

    @Override // p126ic.A
    protected AbstractC2530d0 d1() {
        return this.f37778r;
    }
}
