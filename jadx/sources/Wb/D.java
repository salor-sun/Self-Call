package Wb;

import p126ic.AbstractC2530d0;
import p126ic.S;
import p251rb.AbstractC2950y;
import p251rb.H;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class D extends E {
    public D(short s10) {
        super(Short.valueOf(s10));
    }

    @Override // Wb.g
    public S a(H h10) {
        AbstractC2530d0 abstractC2530d0R;
        p026bb.n.g(h10, "module");
        InterfaceC2931e interfaceC2931eB = AbstractC2950y.b(h10, ob.o.a.f40884E0);
        return (interfaceC2931eB == null || (abstractC2530d0R = interfaceC2931eB.r()) == null) ? p154kc.l.d(p154kc.k.f38642M0, "UShort") : abstractC2530d0R;
    }

    @Override // Wb.g
    public String toString() {
        return ((Number) b()).intValue() + ".toUShort()";
    }
}
