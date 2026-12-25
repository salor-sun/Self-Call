package p126ic;

import p026bb.n;
import p182mc.g;
import p182mc.i;
import p182mc.j;
import p182mc.m;
import p182mc.r;

/* JADX INFO: renamed from: ic.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2529d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2529d f37855a = new C2529d();

    private C2529d() {
    }

    private final boolean a(r rVar, j jVar, j jVar2) {
        if (rVar.G(jVar) != rVar.G(jVar2) || rVar.E0(jVar) != rVar.E0(jVar2) || rVar.F(jVar) != rVar.F(jVar2) || !rVar.p0(rVar.a(jVar), rVar.a(jVar2))) {
            return false;
        }
        if (rVar.Z(jVar, jVar2)) {
            return true;
        }
        int iG = rVar.G(jVar);
        for (int i10 = 0; i10 < iG; i10++) {
            m mVarA0 = rVar.A0(jVar, i10);
            m mVarA1 = rVar.A0(jVar2, i10);
            if (rVar.b(mVarA0) != rVar.b(mVarA1)) {
                return false;
            }
            if (!rVar.b(mVarA0)) {
                if (rVar.w(mVarA0) != rVar.w(mVarA1)) {
                    return false;
                }
                i iVarM0 = rVar.m0(mVarA0);
                n.d(iVarM0);
                i iVarM1 = rVar.m0(mVarA1);
                n.d(iVarM1);
                if (!c(rVar, iVarM0, iVarM1)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean c(r rVar, i iVar, i iVar2) {
        if (iVar == iVar2) {
            return true;
        }
        j jVarE = rVar.e(iVar);
        j jVarE2 = rVar.e(iVar2);
        if (jVarE != null && jVarE2 != null) {
            return a(rVar, jVarE, jVarE2);
        }
        g gVarG0 = rVar.g0(iVar);
        g gVarG1 = rVar.g0(iVar2);
        return gVarG0 != null && gVarG1 != null && a(rVar, rVar.h(gVarG0), rVar.h(gVarG1)) && a(rVar, rVar.g(gVarG0), rVar.g(gVarG1));
    }

    public final boolean b(r rVar, i iVar, i iVar2) {
        n.g(rVar, "context");
        n.g(iVar, "a");
        n.g(iVar2, "b");
        return c(rVar, iVar, iVar2);
    }
}
