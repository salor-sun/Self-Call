package p126ic;

import p026bb.n;
import p140jc.g;
import p209ob.i;

/* JADX INFO: renamed from: ic.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2540i0 extends C0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final S f37878a;

    public C2540i0(i iVar) {
        n.g(iVar, "kotlinBuiltIns");
        AbstractC2530d0 abstractC2530d0J = iVar.J();
        n.f(abstractC2530d0J, "getNullableAnyType(...)");
        this.f37878a = abstractC2530d0J;
    }

    @Override // p126ic.B0
    public boolean a() {
        return true;
    }

    @Override // p126ic.B0
    public N0 b() {
        return N0.OUT_VARIANCE;
    }

    @Override // p126ic.B0
    public S getType() {
        return this.f37878a;
    }

    @Override // p126ic.B0
    public B0 q(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        return this;
    }
}
