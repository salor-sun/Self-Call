package Ab;

import java.util.Map;
import p251rb.InterfaceC2928b;
import p251rb.g0;

/* JADX INFO: renamed from: Ab.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0633f extends U {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C0633f f621o = new C0633f();

    private C0633f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(g0 g0Var, InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        return U.f573a.j().containsKey(Jb.C.d(g0Var));
    }

    public final Qb.f j(g0 g0Var) {
        p026bb.n.g(g0Var, "functionDescriptor");
        Map mapJ = U.f573a.j();
        String strD = Jb.C.d(g0Var);
        if (strD == null) {
            return null;
        }
        return (Qb.f) mapJ.get(strD);
    }

    public final boolean k(g0 g0Var) {
        p026bb.n.g(g0Var, "functionDescriptor");
        return p209ob.i.h0(g0Var) && Yb.e.i(g0Var, false, new C0632e(g0Var), 1, null) != null;
    }

    public final boolean m(g0 g0Var) {
        p026bb.n.g(g0Var, "<this>");
        return p026bb.n.c(g0Var.getName().f(), "removeAt") && p026bb.n.c(Jb.C.d(g0Var), U.f573a.h().d());
    }
}
