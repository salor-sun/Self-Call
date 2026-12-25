package p126ic;

import java.util.List;
import p026bb.n;
import p027bc.k;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A extends AbstractC2530d0 {
    @Override // p126ic.S
    public List S0() {
        return d1().S0();
    }

    @Override // p126ic.S
    public r0 T0() {
        return d1().T0();
    }

    @Override // p126ic.S
    public v0 U0() {
        return d1().U0();
    }

    @Override // p126ic.S
    public boolean V0() {
        return d1().V0();
    }

    protected abstract AbstractC2530d0 d1();

    @Override // p126ic.M0
    public AbstractC2530d0 e1(g gVar) {
        n.g(gVar, "kotlinTypeRefiner");
        S sA = gVar.a(d1());
        n.e(sA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return f1((AbstractC2530d0) sA);
    }

    public abstract A f1(AbstractC2530d0 abstractC2530d0);

    @Override // p126ic.S
    public k q() {
        return d1().q();
    }
}
