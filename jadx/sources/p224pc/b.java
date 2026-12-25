package p224pc;

import java.util.List;
import p026bb.n;
import p251rb.InterfaceC2951z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public final g a(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "functionDescriptor");
        for (h hVar : b()) {
            if (hVar.b(interfaceC2951z)) {
                return hVar.a(interfaceC2951z);
            }
        }
        return g.a.f41536b;
    }

    public abstract List b();
}
