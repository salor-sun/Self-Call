package p126ic;

import Tb.w;
import java.util.List;
import p026bb.n;
import p027bc.k;
import p182mc.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class I extends M0 implements g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AbstractC2530d0 f37797r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC2530d0 f37798s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        super(null);
        n.g(abstractC2530d0, "lowerBound");
        n.g(abstractC2530d1, "upperBound");
        this.f37797r = abstractC2530d0;
        this.f37798s = abstractC2530d1;
    }

    @Override // p126ic.S
    public List S0() {
        return b1().S0();
    }

    @Override // p126ic.S
    public r0 T0() {
        return b1().T0();
    }

    @Override // p126ic.S
    public v0 U0() {
        return b1().U0();
    }

    @Override // p126ic.S
    public boolean V0() {
        return b1().V0();
    }

    public abstract AbstractC2530d0 b1();

    public final AbstractC2530d0 c1() {
        return this.f37797r;
    }

    public final AbstractC2530d0 d1() {
        return this.f37798s;
    }

    public abstract String e1(Tb.n nVar, w wVar);

    @Override // p126ic.S
    public k q() {
        return b1().q();
    }

    public String toString() {
        return Tb.n.f16889k.S(this);
    }
}
