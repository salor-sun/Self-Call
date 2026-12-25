package Wb;

import p126ic.AbstractC2530d0;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends g {
    public j(double d10) {
        super(Double.valueOf(d10));
    }

    @Override // Wb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 a(H h10) {
        p026bb.n.g(h10, "module");
        AbstractC2530d0 abstractC2530d0A = h10.p().A();
        p026bb.n.f(abstractC2530d0A, "getDoubleType(...)");
        return abstractC2530d0A;
    }

    @Override // Wb.g
    public String toString() {
        return ((Number) b()).doubleValue() + ".toDouble()";
    }
}
