package Ab;

import Eb.AbstractC0774d;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.Z;

/* JADX INFO: renamed from: Ab.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0645s implements Ub.j {
    @Override // Ub.j
    public Ub.j.b a(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2927a, "superDescriptor");
        p026bb.n.g(interfaceC2927a2, "subDescriptor");
        if (!(interfaceC2927a2 instanceof Z) || !(interfaceC2927a instanceof Z)) {
            return Ub.j.b.UNKNOWN;
        }
        Z z10 = (Z) interfaceC2927a2;
        Z z11 = (Z) interfaceC2927a;
        if (!p026bb.n.c(z10.getName(), z11.getName())) {
            return Ub.j.b.UNKNOWN;
        }
        if (AbstractC0774d.a(z10) && AbstractC0774d.a(z11)) {
            return Ub.j.b.OVERRIDABLE;
        }
        return (AbstractC0774d.a(z10) || AbstractC0774d.a(z11)) ? Ub.j.b.INCOMPATIBLE : Ub.j.b.UNKNOWN;
    }

    @Override // Ub.j
    public Ub.j.a b() {
        return Ub.j.a.BOTH;
    }
}
