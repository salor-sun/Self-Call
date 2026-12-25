package p126ic;

import java.util.List;
import p026bb.n;
import p154kc.i;
import p265sb.h;
import p265sb.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F0 {
    public static final AbstractC2530d0 a(S s10) {
        n.g(s10, "<this>");
        M0 m0X0 = s10.X0();
        AbstractC2530d0 abstractC2530d0 = m0X0 instanceof AbstractC2530d0 ? (AbstractC2530d0) m0X0 : null;
        if (abstractC2530d0 != null) {
            return abstractC2530d0;
        }
        throw new IllegalStateException(("This is should be simple type: " + s10).toString());
    }

    public static final S b(S s10, List list, h hVar) {
        n.g(s10, "<this>");
        n.g(list, "newArguments");
        n.g(hVar, "newAnnotations");
        return e(s10, list, hVar, null, 4, null);
    }

    public static final S c(S s10, List list, h hVar, List list2) {
        n.g(s10, "<this>");
        n.g(list, "newArguments");
        n.g(hVar, "newAnnotations");
        n.g(list2, "newArgumentsForUpperBound");
        if ((list.isEmpty() || list == s10.S0()) && hVar == s10.getAnnotations()) {
            return s10;
        }
        r0 r0VarT0 = s10.T0();
        if ((hVar instanceof p) && ((p) hVar).isEmpty()) {
            hVar = h.f43060m.b();
        }
        r0 r0VarA = s0.a(r0VarT0, hVar);
        M0 m0X0 = s10.X0();
        if (m0X0 instanceof I) {
            I i10 = (I) m0X0;
            return V.e(d(i10.c1(), list, r0VarA), d(i10.d1(), list2, r0VarA));
        }
        if (m0X0 instanceof AbstractC2530d0) {
            return d((AbstractC2530d0) m0X0, list, r0VarA);
        }
        throw new Ma.n();
    }

    public static final AbstractC2530d0 d(AbstractC2530d0 abstractC2530d0, List list, r0 r0Var) {
        n.g(abstractC2530d0, "<this>");
        n.g(list, "newArguments");
        n.g(r0Var, "newAttributes");
        if (list.isEmpty() && r0Var == abstractC2530d0.T0()) {
            return abstractC2530d0;
        }
        if (list.isEmpty()) {
            return abstractC2530d0.a1(r0Var);
        }
        return abstractC2530d0 instanceof i ? ((i) abstractC2530d0).g1(list) : V.k(r0Var, abstractC2530d0.U0(), list, abstractC2530d0.V0(), null, 16, null);
    }

    public static /* synthetic */ S e(S s10, List list, h hVar, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = s10.S0();
        }
        if ((i10 & 2) != 0) {
            hVar = s10.getAnnotations();
        }
        if ((i10 & 4) != 0) {
            list2 = list;
        }
        return c(s10, list, hVar, list2);
    }

    public static /* synthetic */ AbstractC2530d0 f(AbstractC2530d0 abstractC2530d0, List list, r0 r0Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = abstractC2530d0.S0();
        }
        if ((i10 & 2) != 0) {
            r0Var = abstractC2530d0.T0();
        }
        return d(abstractC2530d0, list, r0Var);
    }
}
