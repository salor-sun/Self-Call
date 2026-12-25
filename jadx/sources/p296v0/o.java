package p296v0;

import p225q.L;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final l a(n nVar) {
        l lVarD = nVar.d();
        if (lVarD != null && lVarD.B() && !lVarD.z()) {
            lVarD = lVarD.p();
            L l10 = new L(nVar.m().size());
            l10.l(nVar.m());
            while (l10.g()) {
                n nVar2 = (n) l10.r(l10.f41686b - 1);
                l lVarD2 = nVar2.d();
                if (lVarD2 != null && !lVarD2.B()) {
                    lVarD.C(lVarD2);
                    if (!lVarD2.z()) {
                        l10.l(nVar2.m());
                    }
                }
            }
        }
        return lVarD;
    }
}
