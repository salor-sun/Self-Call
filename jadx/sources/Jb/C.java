package Jb;

import Ab.C0636i;
import Ab.T;
import Na.AbstractC1199u;
import java.util.Iterator;
import java.util.List;
import p126ic.S;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2938l;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.g0;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C {
    private static final void a(StringBuilder sb2, S s10) {
        sb2.append(g(s10));
    }

    public static final String b(InterfaceC2951z interfaceC2951z, boolean z10, boolean z11) {
        String strF;
        p026bb.n.g(interfaceC2951z, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (interfaceC2951z instanceof InterfaceC2938l) {
                strF = "<init>";
            } else {
                strF = interfaceC2951z.getName().f();
                p026bb.n.f(strF, "asString(...)");
            }
            sb2.append(strF);
        }
        sb2.append("(");
        c0 c0VarT = interfaceC2951z.T();
        if (c0VarT != null) {
            S type = c0VarT.getType();
            p026bb.n.f(type, "getType(...)");
            a(sb2, type);
        }
        Iterator it = interfaceC2951z.k().iterator();
        while (it.hasNext()) {
            S type2 = ((t0) it.next()).getType();
            p026bb.n.f(type2, "getType(...)");
            a(sb2, type2);
        }
        sb2.append(")");
        if (z10) {
            if (AbstractC0963j.c(interfaceC2951z)) {
                sb2.append("V");
            } else {
                S sE = interfaceC2951z.e();
                p026bb.n.d(sE);
                a(sb2, sE);
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String c(InterfaceC2951z interfaceC2951z, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return b(interfaceC2951z, z10, z11);
    }

    public static final String d(InterfaceC2927a interfaceC2927a) {
        p026bb.n.g(interfaceC2927a, "<this>");
        F f10 = F.f7918a;
        if (Ub.i.E(interfaceC2927a)) {
            return null;
        }
        InterfaceC2939m interfaceC2939mB = interfaceC2927a.b();
        InterfaceC2931e interfaceC2931e = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
        if (interfaceC2931e == null || interfaceC2931e.getName().m()) {
            return null;
        }
        InterfaceC2927a interfaceC2927aA = interfaceC2927a.a();
        g0 g0Var = interfaceC2927aA instanceof g0 ? (g0) interfaceC2927aA : null;
        if (g0Var == null) {
            return null;
        }
        return B.a(f10, interfaceC2931e, c(g0Var, false, false, 3, null));
    }

    public static final boolean e(InterfaceC2927a interfaceC2927a) {
        InterfaceC2951z interfaceC2951zL;
        p026bb.n.g(interfaceC2927a, "f");
        if (!(interfaceC2927a instanceof InterfaceC2951z)) {
            return false;
        }
        InterfaceC2951z interfaceC2951z = (InterfaceC2951z) interfaceC2927a;
        if (p026bb.n.c(interfaceC2951z.getName().f(), "remove") && interfaceC2951z.k().size() == 1 && !T.n((InterfaceC2928b) interfaceC2927a)) {
            List listK = interfaceC2951z.a().k();
            p026bb.n.f(listK, "getValueParameters(...)");
            S type = ((t0) AbstractC1199u.I0(listK)).getType();
            p026bb.n.f(type, "getType(...)");
            s sVarG = g(type);
            s.d dVar = sVarG instanceof s.d ? (s.d) sVarG : null;
            if ((dVar != null ? dVar.i() : null) != Zb.e.INT || (interfaceC2951zL = C0636i.l(interfaceC2951z)) == null) {
                return false;
            }
            List listK2 = interfaceC2951zL.a().k();
            p026bb.n.f(listK2, "getValueParameters(...)");
            S type2 = ((t0) AbstractC1199u.I0(listK2)).getType();
            p026bb.n.f(type2, "getType(...)");
            s sVarG2 = g(type2);
            InterfaceC2939m interfaceC2939mB = interfaceC2951zL.b();
            p026bb.n.f(interfaceC2939mB, "getContainingDeclaration(...)");
            if (p026bb.n.c(Yb.e.p(interfaceC2939mB), ob.o.a.f40934f0.i()) && (sVarG2 instanceof s.c) && p026bb.n.c(((s.c) sVarG2).i(), "java/lang/Object")) {
                return true;
            }
        }
        return false;
    }

    public static final String f(InterfaceC2931e interfaceC2931e) {
        p026bb.n.g(interfaceC2931e, "<this>");
        Qb.b bVarN = p237qb.c.f42196a.n(Yb.e.o(interfaceC2931e).i());
        if (bVarN == null) {
            return AbstractC0963j.b(interfaceC2931e, null, 2, null);
        }
        String strH = Zb.d.h(bVarN);
        p026bb.n.f(strH, "internalNameByClassId(...)");
        return strH;
    }

    public static final s g(S s10) {
        p026bb.n.g(s10, "<this>");
        return (s) AbstractC0963j.e(s10, u.f8025a, I.f7924o, H.f7919a, null, null, 32, null);
    }
}
