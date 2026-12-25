package p140jc;

import Tb.n;
import Vb.e;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import p126ic.B0;
import p126ic.J0;
import p126ic.N0;
import p126ic.S;
import p126ic.v0;
import p126ic.w0;
import p210oc.c;
import p251rb.InterfaceC2939m;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A {
    private static final S a(S s10) {
        return (S) c.b(s10).d();
    }

    private static final String b(v0 v0Var) {
        StringBuilder sb2 = new StringBuilder();
        c("type: " + v0Var, sb2);
        c("hashCode: " + v0Var.hashCode(), sb2);
        c("javaClass: " + v0Var.getClass().getCanonicalName(), sb2);
        for (InterfaceC2939m interfaceC2939mR = v0Var.r(); interfaceC2939mR != null; interfaceC2939mR = interfaceC2939mR.b()) {
            c("fqName: " + n.f16886h.M(interfaceC2939mR), sb2);
            c("javaClass: " + interfaceC2939mR.getClass().getCanonicalName(), sb2);
        }
        return sb2.toString();
    }

    private static final StringBuilder c(String str, StringBuilder sb2) {
        p026bb.n.g(str, "<this>");
        sb2.append(str);
        sb2.append('\n');
        return sb2;
    }

    public static final S d(S s10, S s11, x xVar) {
        p026bb.n.g(s10, "subtype");
        p026bb.n.g(s11, "supertype");
        p026bb.n.g(xVar, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new u(s10, null));
        v0 v0VarU0 = s11.U0();
        while (!arrayDeque.isEmpty()) {
            u uVar = (u) arrayDeque.poll();
            S sB = uVar.b();
            v0 v0VarU1 = sB.U0();
            if (xVar.a(v0VarU1, v0VarU0)) {
                boolean zV0 = sB.V0();
                for (u uVarA = uVar.a(); uVarA != null; uVarA = uVarA.a()) {
                    S sB2 = uVarA.b();
                    List listS0 = sB2.S0();
                    if (listS0 != null && listS0.isEmpty()) {
                        sB = w0.f37936c.a(sB2).c().n(sB, N0.INVARIANT);
                        p026bb.n.d(sB);
                        break;
                    }
                    Iterator it = listS0.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            sB = w0.f37936c.a(sB2).c().n(sB, N0.INVARIANT);
                            p026bb.n.d(sB);
                            break;
                        }
                        N0 n0B = ((B0) it.next()).b();
                        N0 n10 = N0.INVARIANT;
                        if (n0B != n10) {
                            S sN = e.h(w0.f37936c.a(sB2), false, 1, null).c().n(sB, n10);
                            p026bb.n.f(sN, "safeSubstitute(...)");
                            sB = a(sN);
                            break;
                        }
                    }
                    zV0 = zV0 || sB2.V0();
                }
                v0 v0VarU2 = sB.U0();
                if (xVar.a(v0VarU2, v0VarU0)) {
                    return J0.p(sB, zV0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + b(v0VarU2) + ", \n\nsupertype: " + b(v0VarU0) + " \n" + xVar.a(v0VarU2, v0VarU0));
            }
            for (S s12 : v0VarU1.m()) {
                p026bb.n.d(s12);
                arrayDeque.add(new u(s12, uVar));
            }
        }
        return null;
    }
}
