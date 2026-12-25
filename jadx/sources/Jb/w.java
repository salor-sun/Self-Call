package Jb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w {
    public static final x a(v vVar, Hb.g gVar, Nb.c cVar) {
        p026bb.n.g(vVar, "<this>");
        p026bb.n.g(gVar, "javaClass");
        p026bb.n.g(cVar, "metadataVersion");
        v.a aVarA = vVar.a(gVar, cVar);
        if (aVarA != null) {
            return aVarA.a();
        }
        return null;
    }

    public static final x b(v vVar, Qb.b bVar, Nb.c cVar) {
        p026bb.n.g(vVar, "<this>");
        p026bb.n.g(bVar, "classId");
        p026bb.n.g(cVar, "metadataVersion");
        v.a aVarB = vVar.b(bVar, cVar);
        if (aVarB != null) {
            return aVarB.a();
        }
        return null;
    }
}
