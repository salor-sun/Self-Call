package Hb;

import Na.AbstractC1199u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    private static final boolean a(r rVar) {
        Qb.c cVarF;
        B b10 = (B) AbstractC1199u.K0(rVar.k());
        x type = b10 != null ? b10.getType() : null;
        j jVar = type instanceof j ? (j) type : null;
        if (jVar == null) {
            return false;
        }
        i iVarD = jVar.d();
        return (iVarD instanceof g) && (cVarF = ((g) iVarD).f()) != null && p026bb.n.c(cVarF.a(), "java.lang.Object");
    }

    private static final boolean b(r rVar) {
        String strF = rVar.getName().f();
        int iHashCode = strF.hashCode();
        if (iHashCode != -1776922004) {
            if (iHashCode == -1295482945) {
                if (strF.equals("equals")) {
                    return a(rVar);
                }
                return false;
            }
            if (iHashCode != 147696667 || !strF.equals("hashCode")) {
                return false;
            }
        } else if (!strF.equals("toString")) {
            return false;
        }
        return rVar.k().isEmpty();
    }

    public static final boolean c(q qVar) {
        p026bb.n.g(qVar, "<this>");
        return qVar.S().N() && (qVar instanceof r) && b((r) qVar);
    }
}
