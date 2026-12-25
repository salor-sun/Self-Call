package p126ic;

import java.util.HashSet;
import p026bb.n;
import p182mc.i;
import p182mc.k;
import p182mc.p;
import p182mc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H {
    public static final i a(H0 h10, i iVar) {
        n.g(h10, "<this>");
        n.g(iVar, "inlineClassType");
        return b(h10, iVar, new HashSet());
    }

    private static final i b(H0 h10, i iVar, HashSet hashSet) {
        i iVarB;
        p pVarT = h10.t(iVar);
        if (!hashSet.add(pVarT)) {
            return null;
        }
        q qVarH0 = h10.h0(pVarT);
        if (qVarH0 != null) {
            i iVarJ = h10.j(qVarH0);
            i iVarB2 = b(h10, iVarJ, hashSet);
            if (iVarB2 == null) {
                return null;
            }
            boolean z10 = h10.b0(h10.t(iVarJ)) || ((iVarJ instanceof k) && h10.k((k) iVarJ));
            if ((iVarB2 instanceof k) && h10.k((k) iVarB2) && h10.U(iVar) && z10) {
                return h10.K0(iVarJ);
            }
            return (h10.U(iVarB2) || !h10.E0(iVar)) ? iVarB2 : h10.K0(iVarB2);
        }
        if (h10.b0(pVarT)) {
            i iVarS = h10.s(iVar);
            if (iVarS == null || (iVarB = b(h10, iVarS, hashSet)) == null) {
                return null;
            }
            if (!h10.U(iVar)) {
                return iVarB;
            }
            if (!h10.U(iVarB) && (!(iVarB instanceof k) || !h10.k((k) iVarB))) {
                return h10.K0(iVarB);
            }
        }
        return iVar;
    }
}
