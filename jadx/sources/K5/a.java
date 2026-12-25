package K5;

import Hc.InterfaceC0921e;
import Hc.p;
import Hc.z;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8267a = new a();

    private a() {
    }

    public static final void a(z zVar, Object obj) {
        n.g(zVar, "client");
        n.g(obj, "tag");
        p pVarF = zVar.f();
        for (InterfaceC0921e interfaceC0921e : pVarF.j()) {
            if (n.c(obj, interfaceC0921e.b().l())) {
                interfaceC0921e.cancel();
                return;
            }
        }
        for (InterfaceC0921e interfaceC0921e2 : pVarF.k()) {
            if (n.c(obj, interfaceC0921e2.b().l())) {
                interfaceC0921e2.cancel();
                return;
            }
        }
    }
}
