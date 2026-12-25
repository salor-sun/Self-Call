package p126ic;

import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p026bb.n;
import p140jc.i;

/* JADX INFO: renamed from: ic.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2538h0 {
    public static final C2523a a(S s10) {
        n.g(s10, "<this>");
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof C2523a) {
            return (C2523a) m0X0;
        }
        return null;
    }

    public static final AbstractC2530d0 b(S s10) {
        n.g(s10, "<this>");
        C2523a c2523aA = a(s10);
        if (c2523aA != null) {
            return c2523aA.g1();
        }
        return null;
    }

    public static final boolean c(S s10) {
        n.g(s10, "<this>");
        return s10.X0() instanceof C2561y;
    }

    private static final Q d(Q q10) {
        S s10;
        Collection collectionM = q10.m();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionM, 10));
        Iterator it = collectionM.iterator();
        boolean z10 = false;
        while (true) {
            s10 = null;
            if (!it.hasNext()) {
                break;
            }
            S sF = (S) it.next();
            if (J0.l(sF)) {
                sF = f(sF.X0(), false, 1, null);
                z10 = true;
            }
            arrayList.add(sF);
        }
        if (!z10) {
            return null;
        }
        S sI = q10.i();
        if (sI != null) {
            if (J0.l(sI)) {
                sI = f(sI.X0(), false, 1, null);
            }
            s10 = sI;
        }
        return new Q(arrayList).t(s10);
    }

    public static final M0 e(M0 m10, boolean z10) {
        n.g(m10, "<this>");
        C2561y c2561yC = C2561y.a.c(C2561y.f37942t, m10, z10, false, 4, null);
        if (c2561yC != null) {
            return c2561yC;
        }
        AbstractC2530d0 abstractC2530d0G = g(m10);
        return abstractC2530d0G != null ? abstractC2530d0G : m10.Y0(false);
    }

    public static /* synthetic */ M0 f(M0 m10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return e(m10, z10);
    }

    private static final AbstractC2530d0 g(S s10) {
        Q qD;
        v0 v0VarU0 = s10.U0();
        Q q10 = v0VarU0 instanceof Q ? (Q) v0VarU0 : null;
        if (q10 == null || (qD = d(q10)) == null) {
            return null;
        }
        return qD.g();
    }

    public static final AbstractC2530d0 h(AbstractC2530d0 abstractC2530d0, boolean z10) {
        n.g(abstractC2530d0, "<this>");
        C2561y c2561yC = C2561y.a.c(C2561y.f37942t, abstractC2530d0, z10, false, 4, null);
        if (c2561yC != null) {
            return c2561yC;
        }
        AbstractC2530d0 abstractC2530d0G = g(abstractC2530d0);
        return abstractC2530d0G == null ? abstractC2530d0.Y0(false) : abstractC2530d0G;
    }

    public static /* synthetic */ AbstractC2530d0 i(AbstractC2530d0 abstractC2530d0, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(abstractC2530d0, z10);
    }

    public static final AbstractC2530d0 j(AbstractC2530d0 abstractC2530d0, AbstractC2530d0 abstractC2530d1) {
        n.g(abstractC2530d0, "<this>");
        n.g(abstractC2530d1, "abbreviatedType");
        return W.a(abstractC2530d0) ? abstractC2530d0 : new C2523a(abstractC2530d0, abstractC2530d1);
    }

    public static final i k(i iVar) {
        n.g(iVar, "<this>");
        return new i(iVar.d1(), iVar.U0(), iVar.f1(), iVar.T0(), iVar.V0(), true);
    }
}
