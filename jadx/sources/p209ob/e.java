package p209ob;

import Na.AbstractC1199u;
import Qb.b;
import Ub.i;
import java.util.Set;
import p026bb.n;
import p251rb.InterfaceC2931e;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final boolean a(d dVar, InterfaceC2931e interfaceC2931e) {
        n.g(dVar, "<this>");
        n.g(interfaceC2931e, "classDescriptor");
        if (!i.x(interfaceC2931e)) {
            return false;
        }
        Set setB = dVar.b();
        b bVarN = Yb.e.n(interfaceC2931e);
        return AbstractC1199u.b0(setB, bVarN != null ? bVarN.e() : null);
    }
}
