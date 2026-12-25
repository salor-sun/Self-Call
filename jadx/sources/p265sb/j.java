package p265sb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final h a(h hVar, h hVar2) {
        n.g(hVar, "first");
        n.g(hVar2, "second");
        if (hVar.isEmpty()) {
            return hVar2;
        }
        return hVar2.isEmpty() ? hVar : new o(hVar, hVar2);
    }
}
