package Ab;

import Na.AbstractC1199u;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2951z;

/* JADX INFO: renamed from: Ab.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0636i extends U {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0636i f624o = new C0636i();

    private C0636i() {
    }

    private final boolean k(InterfaceC2928b interfaceC2928b) {
        return AbstractC1199u.b0(U.f573a.e(), Jb.C.d(interfaceC2928b));
    }

    public static final InterfaceC2951z l(InterfaceC2951z interfaceC2951z) {
        p026bb.n.g(interfaceC2951z, "functionDescriptor");
        C0636i c0636i = f624o;
        Qb.f name = interfaceC2951z.getName();
        p026bb.n.f(name, "getName(...)");
        if (c0636i.n(name)) {
            return (InterfaceC2951z) Yb.e.i(interfaceC2951z, false, C0634g.f622q, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        return f624o.k(interfaceC2928b);
    }

    public static final U.b o(InterfaceC2928b interfaceC2928b) {
        InterfaceC2928b interfaceC2928bI;
        String strD;
        p026bb.n.g(interfaceC2928b, "<this>");
        U.a aVar = U.f573a;
        if (!aVar.d().contains(interfaceC2928b.getName()) || (interfaceC2928bI = Yb.e.i(interfaceC2928b, false, C0635h.f623q, 1, null)) == null || (strD = Jb.C.d(interfaceC2928bI)) == null) {
            return null;
        }
        return aVar.l(strD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        return (interfaceC2928b instanceof InterfaceC2951z) && f624o.k(interfaceC2928b);
    }

    public final boolean n(Qb.f fVar) {
        p026bb.n.g(fVar, "<this>");
        return U.f573a.d().contains(fVar);
    }
}
