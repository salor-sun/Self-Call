package p198o0;

import Z.e;
import java.util.Map;
import p026bb.n;
import p170m0.AbstractC2658a;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends AbstractC2684a {
    public Q(InterfaceC2686b interfaceC2686b) {
        super(interfaceC2686b, null);
    }

    @Override // p198o0.AbstractC2684a
    protected long d(AbstractC2691d0 abstractC2691d0, long j10) {
        T tM2 = abstractC2691d0.m2();
        n.d(tM2);
        long jT1 = tM2.t1();
        return e.q(e.e((((long) Float.floatToRawIntBits(K0.n.g(jT1))) << 32) | (((long) Float.floatToRawIntBits(K0.n.h(jT1))) & 4294967295L)), j10);
    }

    @Override // p198o0.AbstractC2684a
    protected Map e(AbstractC2691d0 abstractC2691d0) {
        T tM2 = abstractC2691d0.m2();
        n.d(tM2);
        return tM2.q1().y();
    }

    @Override // p198o0.AbstractC2684a
    protected int i(AbstractC2691d0 abstractC2691d0, AbstractC2658a abstractC2658a) {
        T tM2 = abstractC2691d0.m2();
        n.d(tM2);
        return tM2.L(abstractC2658a);
    }
}
