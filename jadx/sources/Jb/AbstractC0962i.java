package Jb;

import p251rb.M;

/* JADX INFO: renamed from: Jb.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0962i {
    public static final C0961h a(p251rb.H h10, M m10, p112hc.n nVar, v vVar, Nb.c cVar) {
        p026bb.n.g(h10, "module");
        p026bb.n.g(m10, "notFoundClasses");
        p026bb.n.g(nVar, "storageManager");
        p026bb.n.g(vVar, "kotlinClassFinder");
        p026bb.n.g(cVar, "metadataVersion");
        C0961h c0961h = new C0961h(h10, m10, nVar, vVar);
        c0961h.S(cVar);
        return c0961h;
    }
}
