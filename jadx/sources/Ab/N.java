package Ab;

import Na.AbstractC1199u;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class N {
    public static final List a(Qb.f fVar) {
        p026bb.n.g(fVar, "name");
        String strF = fVar.f();
        p026bb.n.f(strF, "asString(...)");
        if (H.c(strF)) {
            return AbstractC1199u.p(b(fVar));
        }
        return H.d(strF) ? f(fVar) : C0637j.f625a.b(fVar);
    }

    public static final Qb.f b(Qb.f fVar) {
        p026bb.n.g(fVar, "methodName");
        Qb.f fVarE = e(fVar, "get", false, null, 12, null);
        return fVarE == null ? e(fVar, "is", false, null, 8, null) : fVarE;
    }

    public static final Qb.f c(Qb.f fVar, boolean z10) {
        p026bb.n.g(fVar, "methodName");
        return e(fVar, "set", false, z10 ? "is" : null, 4, null);
    }

    private static final Qb.f d(Qb.f fVar, String str, boolean z10, String str2) {
        if (fVar.m()) {
            return null;
        }
        String strH = fVar.h();
        p026bb.n.f(strH, "getIdentifier(...)");
        if (!p308vc.q.N(strH, str, false, 2, null) || strH.length() == str.length()) {
            return null;
        }
        char cCharAt = strH.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return Qb.f.l(str2 + p308vc.q.z0(strH, str));
        }
        if (!z10) {
            return fVar;
        }
        String strC = p238qc.a.c(p308vc.q.z0(strH, str), true);
        if (Qb.f.n(strC)) {
            return Qb.f.l(strC);
        }
        return null;
    }

    static /* synthetic */ Qb.f e(Qb.f fVar, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return d(fVar, str, z10, str2);
    }

    public static final List f(Qb.f fVar) {
        p026bb.n.g(fVar, "methodName");
        return AbstractC1199u.q(c(fVar, false), c(fVar, true));
    }
}
