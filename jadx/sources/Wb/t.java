package Wb;

import p126ic.AbstractC2530d0;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends r {
    public t(long j10) {
        super(Long.valueOf(j10));
    }

    @Override // Wb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC2530d0 a(H h10) {
        p026bb.n.g(h10, "module");
        AbstractC2530d0 abstractC2530d0G = h10.p().G();
        p026bb.n.f(abstractC2530d0G, "getLongType(...)");
        return abstractC2530d0G;
    }

    @Override // Wb.g
    public String toString() {
        return ((Number) b()).longValue() + ".toLong()";
    }
}
