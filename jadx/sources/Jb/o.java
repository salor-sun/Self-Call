package Jb;

import p070ec.C2367i;
import p070ec.InterfaceC2368j;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements InterfaceC2368j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f8003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f8004b;

    public o(v vVar, n nVar) {
        p026bb.n.g(vVar, "kotlinClassFinder");
        p026bb.n.g(nVar, "deserializedDescriptorResolver");
        this.f8003a = vVar;
        this.f8004b = nVar;
    }

    @Override // p070ec.InterfaceC2368j
    public C2367i a(Qb.b bVar) {
        p026bb.n.g(bVar, "classId");
        x xVarB = w.b(this.f8003a, bVar, this.f8004b.f().g().d());
        if (xVarB == null) {
            return null;
        }
        p026bb.n.c(xVarB.o(), bVar);
        return this.f8004b.l(xVarB);
    }
}
