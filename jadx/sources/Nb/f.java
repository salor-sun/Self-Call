package Nb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final Object a(Sb.i.d dVar, Sb.i.f fVar) {
        n.g(dVar, "<this>");
        n.g(fVar, "extension");
        if (dVar.x(fVar)) {
            return dVar.u(fVar);
        }
        return null;
    }

    public static final Object b(Sb.i.d dVar, Sb.i.f fVar, int i10) {
        n.g(dVar, "<this>");
        n.g(fVar, "extension");
        if (i10 < dVar.w(fVar)) {
            return dVar.v(fVar, i10);
        }
        return null;
    }
}
