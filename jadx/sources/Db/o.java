package Db;

import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Zb.c f3792a;

    @Override // Db.n
    public InterfaceC2931e a(Hb.g gVar) {
        p026bb.n.g(gVar, "javaClass");
        return b().b(gVar);
    }

    public final Zb.c b() {
        Zb.c cVar = this.f3792a;
        if (cVar != null) {
            return cVar;
        }
        p026bb.n.t("resolver");
        return null;
    }

    public final void c(Zb.c cVar) {
        p026bb.n.g(cVar, "<set-?>");
        this.f3792a = cVar;
    }
}
