package Nb;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    public static final boolean a(a aVar) {
        n.g(aVar, "version");
        return (aVar.a() == 1 && aVar.b() >= 4) || aVar.a() > 1;
    }

    public static final boolean b(a aVar) {
        n.g(aVar, "version");
        return a(aVar);
    }
}
