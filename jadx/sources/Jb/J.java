package Jb;

import Ib.t0;
import java.util.Iterator;
import java.util.List;
import p126ic.H0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J {
    public static final Object a(t tVar, Object obj, boolean z10) {
        p026bb.n.g(tVar, "<this>");
        p026bb.n.g(obj, "possiblyPrimitiveType");
        return z10 ? tVar.c(obj) : obj;
    }

    public static final Object b(H0 h10, p182mc.i iVar, t tVar, I i10) {
        List listI;
        p026bb.n.g(h10, "<this>");
        p026bb.n.g(iVar, "type");
        p026bb.n.g(tVar, "typeFactory");
        p026bb.n.g(i10, "mode");
        p182mc.p pVarT = h10.t(iVar);
        if (!h10.R(pVarT)) {
            return null;
        }
        p209ob.l lVarD0 = h10.D0(pVarT);
        if (lVarD0 != null) {
            return a(tVar, tVar.b(lVarD0), h10.U(iVar) || t0.c(h10, iVar));
        }
        p209ob.l lVarO0 = h10.o0(pVarT);
        if (lVarO0 != null) {
            return tVar.a('[' + Zb.e.g(lVarO0).h());
        }
        if (h10.z(pVarT)) {
            Qb.d dVarS0 = h10.s0(pVarT);
            Qb.b bVarN = dVarS0 != null ? p237qb.c.f42196a.n(dVarS0) : null;
            if (bVarN != null) {
                if (!i10.a() && ((listI = p237qb.c.f42196a.i()) == null || !listI.isEmpty())) {
                    Iterator it = listI.iterator();
                    while (it.hasNext()) {
                        if (p026bb.n.c(((qb.c.a) it.next()).d(), bVarN)) {
                            return null;
                        }
                    }
                }
                String strH = Zb.d.h(bVarN);
                p026bb.n.f(strH, "internalNameByClassId(...)");
                return tVar.e(strH);
            }
        }
        return null;
    }
}
