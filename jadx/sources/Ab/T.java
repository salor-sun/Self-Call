package Ab;

import p126ic.AbstractC2530d0;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2939m;
import p251rb.Y;
import p251rb.Z;
import p251rb.g0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class T {
    public static final boolean d(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "<this>");
        return g(interfaceC2928b) != null;
    }

    public static final String e(InterfaceC2928b interfaceC2928b) {
        InterfaceC2928b interfaceC2928bW;
        Qb.f fVarJ;
        p026bb.n.g(interfaceC2928b, "callableMemberDescriptor");
        InterfaceC2928b interfaceC2928bF = f(interfaceC2928b);
        if (interfaceC2928bF != null && (interfaceC2928bW = Yb.e.w(interfaceC2928bF)) != null) {
            if (interfaceC2928bW instanceof Z) {
                return C0640m.f632a.b(interfaceC2928bW);
            }
            if ((interfaceC2928bW instanceof g0) && (fVarJ = C0633f.f621o.j((g0) interfaceC2928bW)) != null) {
                return fVarJ.f();
            }
        }
        return null;
    }

    private static final InterfaceC2928b f(InterfaceC2928b interfaceC2928b) {
        if (p209ob.i.h0(interfaceC2928b)) {
            return g(interfaceC2928b);
        }
        return null;
    }

    public static final InterfaceC2928b g(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "<this>");
        if (!U.f573a.g().contains(interfaceC2928b.getName()) && !C0637j.f625a.d().contains(Yb.e.w(interfaceC2928b).getName())) {
            return null;
        }
        if ((interfaceC2928b instanceof Z) || (interfaceC2928b instanceof Y)) {
            return Yb.e.i(interfaceC2928b, false, P.f570q, 1, null);
        }
        if (interfaceC2928b instanceof g0) {
            return Yb.e.i(interfaceC2928b, false, Q.f571q, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        return C0640m.f632a.d(Yb.e.w(interfaceC2928b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        return C0633f.f621o.k((g0) interfaceC2928b);
    }

    public static final InterfaceC2928b j(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "<this>");
        InterfaceC2928b interfaceC2928bG = g(interfaceC2928b);
        if (interfaceC2928bG != null) {
            return interfaceC2928bG;
        }
        C0636i c0636i = C0636i.f624o;
        Qb.f name = interfaceC2928b.getName();
        p026bb.n.f(name, "getName(...)");
        if (c0636i.n(name)) {
            return Yb.e.i(interfaceC2928b, false, S.f572q, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        return p209ob.i.h0(interfaceC2928b) && C0636i.o(interfaceC2928b) != null;
    }

    public static final boolean l(InterfaceC2931e interfaceC2931e, InterfaceC2927a interfaceC2927a) {
        p026bb.n.g(interfaceC2931e, "<this>");
        p026bb.n.g(interfaceC2927a, "specialCallableDescriptor");
        InterfaceC2939m interfaceC2939mB = interfaceC2927a.b();
        p026bb.n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        AbstractC2530d0 abstractC2530d0R = ((InterfaceC2931e) interfaceC2939mB).r();
        p026bb.n.f(abstractC2530d0R, "getDefaultType(...)");
        for (InterfaceC2931e interfaceC2931eS = Ub.i.s(interfaceC2931e); interfaceC2931eS != null; interfaceC2931eS = Ub.i.s(interfaceC2931eS)) {
            if (!(interfaceC2931eS instanceof Cb.c) && p140jc.w.b(interfaceC2931eS.r(), abstractC2530d0R) != null) {
                return !p209ob.i.h0(interfaceC2931eS);
            }
        }
        return false;
    }

    public static final boolean m(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "<this>");
        return Yb.e.w(interfaceC2928b).b() instanceof Cb.c;
    }

    public static final boolean n(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "<this>");
        return m(interfaceC2928b) || p209ob.i.h0(interfaceC2928b);
    }
}
