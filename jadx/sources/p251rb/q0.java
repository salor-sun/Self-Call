package p251rb;

import Na.AbstractC1199u;
import Ub.i;
import Yb.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p126ic.S;
import p126ic.v0;
import p154kc.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q0 {
    public static final X d(S s10) {
        n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        return e(s10, interfaceC2934hR instanceof InterfaceC2935i ? (InterfaceC2935i) interfaceC2934hR : null, 0);
    }

    private static final X e(S s10, InterfaceC2935i interfaceC2935i, int i10) {
        if (interfaceC2935i == null || l.m(interfaceC2935i)) {
            return null;
        }
        int size = interfaceC2935i.u().size() + i10;
        if (interfaceC2935i.F()) {
            List listSubList = s10.S0().subList(i10, size);
            InterfaceC2939m interfaceC2939mB = interfaceC2935i.b();
            return new X(interfaceC2935i, listSubList, e(s10, interfaceC2939mB instanceof InterfaceC2935i ? (InterfaceC2935i) interfaceC2939mB : null, size));
        }
        if (size != s10.S0().size()) {
            i.E(interfaceC2935i);
        }
        return new X(interfaceC2935i, s10.S0().subList(i10, s10.S0().size()), null);
    }

    private static final C2929c f(m0 m0Var, InterfaceC2939m interfaceC2939m, int i10) {
        return new C2929c(m0Var, interfaceC2939m, i10);
    }

    public static final List g(InterfaceC2935i interfaceC2935i) {
        List listL;
        Object next;
        v0 v0VarN;
        n.g(interfaceC2935i, "<this>");
        List listU = interfaceC2935i.u();
        n.f(listU, "getDeclaredTypeParameters(...)");
        if (!interfaceC2935i.F() && !(interfaceC2935i.b() instanceof InterfaceC2927a)) {
            return listU;
        }
        List listR = p294uc.l.R(p294uc.l.D(p294uc.l.y(p294uc.l.P(e.u(interfaceC2935i), n0.f42544q), o0.f42545q), p0.f42546q));
        Iterator it = e.u(interfaceC2935i).iterator();
        do {
            listL = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof InterfaceC2931e));
        InterfaceC2931e interfaceC2931e = (InterfaceC2931e) next;
        if (interfaceC2931e != null && (v0VarN = interfaceC2931e.n()) != null) {
            listL = v0VarN.b();
        }
        if (listL == null) {
            listL = AbstractC1199u.l();
        }
        if (listR.isEmpty() && listL.isEmpty()) {
            List listU2 = interfaceC2935i.u();
            n.f(listU2, "getDeclaredTypeParameters(...)");
            return listU2;
        }
        List<m0> listF0 = AbstractC1199u.F0(listR, listL);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listF0, 10));
        for (m0 m0Var : listF0) {
            n.d(m0Var);
            arrayList.add(f(m0Var, interfaceC2935i, listU.size()));
        }
        return AbstractC1199u.F0(listU, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "it");
        return interfaceC2939m instanceof InterfaceC2927a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "it");
        return !(interfaceC2939m instanceof InterfaceC2938l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p294uc.i j(InterfaceC2939m interfaceC2939m) {
        n.g(interfaceC2939m, "it");
        List typeParameters = ((InterfaceC2927a) interfaceC2939m).getTypeParameters();
        n.f(typeParameters, "getTypeParameters(...)");
        return AbstractC1199u.Z(typeParameters);
    }
}
