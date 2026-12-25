package Zb;

import Ub.i;
import Ub.k;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p126ic.S;
import p209ob.o;
import p251rb.AbstractC2945t;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.m0;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    private static final boolean a(InterfaceC2931e interfaceC2931e) {
        return n.c(Yb.e.o(interfaceC2931e), o.f40871w);
    }

    private static final boolean b(S s10, boolean z10) {
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        m0 m0Var = interfaceC2934hR instanceof m0 ? (m0) interfaceC2934hR : null;
        if (m0Var == null) {
            return false;
        }
        return (z10 || !k.d(m0Var)) && e(p196nc.d.o(m0Var));
    }

    public static final boolean c(S s10) {
        n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        return interfaceC2934hR != null && ((k.b(interfaceC2934hR) && d(interfaceC2934hR)) || k.i(s10));
    }

    public static final boolean d(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "<this>");
        return k.g(interfaceC2939m) && !a((InterfaceC2931e) interfaceC2939m);
    }

    private static final boolean e(S s10) {
        return c(s10) || b(s10, true);
    }

    public static final boolean f(InterfaceC2928b interfaceC2928b) {
        n.g(interfaceC2928b, "descriptor");
        InterfaceC2930d interfaceC2930d = interfaceC2928b instanceof InterfaceC2930d ? (InterfaceC2930d) interfaceC2928b : null;
        if (interfaceC2930d == null || AbstractC2945t.g(interfaceC2930d.g())) {
            return false;
        }
        InterfaceC2931e interfaceC2931eI0 = interfaceC2930d.i0();
        n.f(interfaceC2931eI0, "getConstructedClass(...)");
        if (k.g(interfaceC2931eI0) || i.G(interfaceC2930d.i0())) {
            return false;
        }
        List listK = interfaceC2930d.k();
        n.f(listK, "getValueParameters(...)");
        if (listK != null && listK.isEmpty()) {
            return false;
        }
        Iterator it = listK.iterator();
        while (it.hasNext()) {
            S type = ((t0) it.next()).getType();
            n.f(type, "getType(...)");
            if (e(type)) {
                return true;
            }
        }
        return false;
    }
}
