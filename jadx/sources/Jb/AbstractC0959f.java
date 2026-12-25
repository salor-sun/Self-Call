package Jb;

/* JADX INFO: renamed from: Jb.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0959f {
    public static final A a(Lb.o oVar, Nb.d dVar, Nb.h hVar, boolean z10, boolean z11, boolean z12) {
        p026bb.n.g(oVar, "proto");
        p026bb.n.g(dVar, "nameResolver");
        p026bb.n.g(hVar, "typeTable");
        Sb.i.f fVar = Ob.a.f12406d;
        p026bb.n.f(fVar, "propertySignature");
        Ob.a.d dVar2 = (Ob.a.d) Nb.f.a(oVar, fVar);
        if (dVar2 == null) {
            return null;
        }
        if (z10) {
            Pb.d.a aVarC = Pb.h.f12919a.c(oVar, dVar, hVar, z12);
            if (aVarC == null) {
                return null;
            }
            return A.f7914b.b(aVarC);
        }
        if (!z11 || !dVar2.I()) {
            return null;
        }
        A.a aVar = A.f7914b;
        Ob.a.c cVarD = dVar2.D();
        p026bb.n.f(cVarD, "getSyntheticMethod(...)");
        return aVar.c(dVar, cVarD);
    }

    public static /* synthetic */ A b(Lb.o oVar, Nb.d dVar, Nb.h hVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        if ((i10 & 32) != 0) {
            z12 = true;
        }
        return a(oVar, dVar, hVar, z10, z11, z12);
    }
}
