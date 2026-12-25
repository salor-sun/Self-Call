package p251rb;

import p026bb.n;
import p041cc.g;

/* JADX INFO: renamed from: rb.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2946u {
    protected AbstractC2946u() {
    }

    public final Integer a(AbstractC2946u abstractC2946u) {
        n.g(abstractC2946u, "visibility");
        return b().a(abstractC2946u.b());
    }

    public abstract x0 b();

    public abstract String c();

    public final boolean d() {
        return b().c();
    }

    public abstract boolean e(g gVar, InterfaceC2943q interfaceC2943q, InterfaceC2939m interfaceC2939m, boolean z10);

    public abstract AbstractC2946u f();

    public final String toString() {
        return b().toString();
    }
}
