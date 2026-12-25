package p251rb;

import Qb.c;
import Ub.k;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p196nc.d;
import p224pc.t;
import p363zb.b;

/* JADX INFO: renamed from: rb.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2944s {
    public static final InterfaceC2934h a(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        InterfaceC2939m interfaceC2939mB = interfaceC2939m.b();
        if (interfaceC2939mB != null && !(interfaceC2939m instanceof N)) {
            if (!b(interfaceC2939mB)) {
                return a(interfaceC2939mB);
            }
            if (interfaceC2939mB instanceof InterfaceC2934h) {
                return (InterfaceC2934h) interfaceC2939mB;
            }
        }
        return null;
    }

    public static final boolean b(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        return interfaceC2939m.b() instanceof N;
    }

    public static final boolean c(InterfaceC2951z interfaceC2951z) {
        AbstractC2530d0 abstractC2530d0R;
        S sD;
        S sE;
        n.g(interfaceC2951z, "<this>");
        InterfaceC2939m interfaceC2939mB = interfaceC2951z.b();
        InterfaceC2931e interfaceC2931e = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
        if (interfaceC2931e != null) {
            InterfaceC2931e interfaceC2931e2 = k.g(interfaceC2931e) ? interfaceC2931e : null;
            if (interfaceC2931e2 != null && (abstractC2530d0R = interfaceC2931e2.r()) != null && (sD = d.D(abstractC2530d0R)) != null && (sE = interfaceC2951z.e()) != null && n.c(interfaceC2951z.getName(), t.f41599e) && ((d.s(sE) || d.t(sE)) && interfaceC2951z.k().size() == 1)) {
                S type = ((t0) interfaceC2951z.k().get(0)).getType();
                n.f(type, "getType(...)");
                if (n.c(d.D(type), sD) && interfaceC2951z.B0().isEmpty() && interfaceC2951z.T() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final InterfaceC2931e d(H h10, c cVar, b bVar) {
        p027bc.k kVarY;
        n.g(h10, "<this>");
        n.g(cVar, "fqName");
        n.g(bVar, "lookupLocation");
        if (cVar.c()) {
            return null;
        }
        InterfaceC2934h interfaceC2934hF = h10.G(cVar.d()).q().f(cVar.f(), bVar);
        InterfaceC2931e interfaceC2931e = interfaceC2934hF instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hF : null;
        if (interfaceC2931e != null) {
            return interfaceC2931e;
        }
        InterfaceC2931e interfaceC2931eD = d(h10, cVar.d(), bVar);
        InterfaceC2934h interfaceC2934hF2 = (interfaceC2931eD == null || (kVarY = interfaceC2931eD.Y()) == null) ? null : kVarY.f(cVar.f(), bVar);
        if (interfaceC2934hF2 instanceof InterfaceC2931e) {
            return (InterfaceC2931e) interfaceC2934hF2;
        }
        return null;
    }
}
