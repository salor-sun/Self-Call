package p131j3;

import Wc.Q;
import p061e3.C;
import p061e3.D;
import p229q3.g;
import p229q3.o;
import p313w3.E;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {
    @Override // p131j3.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String a(C c10, o oVar) {
        String strD;
        if (!E.l(c10) || !g.a(oVar) || (strD = D.d(c10)) == null) {
            return null;
        }
        Long lC = oVar.g().l(Q.a.e(Q.f18287r, strD, false, 1, null)).c();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c10);
        sb2.append('-');
        sb2.append(lC);
        return sb2.toString();
    }
}
