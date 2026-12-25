package L9;

import Na.AbstractC1199u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l {
    public static final boolean a(p125ib.d dVar, Class cls) {
        p026bb.n.g(dVar, "<this>");
        p026bb.n.g(cls, "jClass");
        return Za.a.c(dVar).isAssignableFrom(cls) || Za.a.b(dVar).isAssignableFrom(cls);
    }

    public static final p125ib.g b(p125ib.d dVar) {
        p026bb.n.g(dVar, "<this>");
        p125ib.g gVar = (p125ib.g) AbstractC1199u.J0(dVar.i());
        return gVar == null ? p139jb.c.d(dVar) : gVar;
    }
}
