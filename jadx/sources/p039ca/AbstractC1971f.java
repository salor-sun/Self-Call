package p039ca;

import p125ib.n;

/* JADX INFO: renamed from: ca.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1971f {
    public static final boolean a(n nVar, Class cls) {
        p026bb.n.g(nVar, "type");
        p026bb.n.g(cls, "clazz");
        if (p026bb.n.c(cls, boolean[].class) || p026bb.n.c(cls, byte[].class) || p026bb.n.c(cls, char[].class) || p026bb.n.c(cls, short[].class) || p026bb.n.c(cls, int[].class) || p026bb.n.c(cls, long[].class) || p026bb.n.c(cls, float[].class) || p026bb.n.c(cls, double[].class)) {
            return nVar.n().isEmpty();
        }
        return false;
    }
}
