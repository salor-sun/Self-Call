package Ub;

import p251rb.InterfaceC2928b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends n {
    @Override // Ub.n
    public void b(InterfaceC2928b interfaceC2928b, InterfaceC2928b interfaceC2928b2) {
        p026bb.n.g(interfaceC2928b, "first");
        p026bb.n.g(interfaceC2928b2, "second");
        e(interfaceC2928b, interfaceC2928b2);
    }

    @Override // Ub.n
    public void c(InterfaceC2928b interfaceC2928b, InterfaceC2928b interfaceC2928b2) {
        p026bb.n.g(interfaceC2928b, "fromSuper");
        p026bb.n.g(interfaceC2928b2, "fromCurrent");
        e(interfaceC2928b, interfaceC2928b2);
    }

    protected abstract void e(InterfaceC2928b interfaceC2928b, InterfaceC2928b interfaceC2928b2);
}
