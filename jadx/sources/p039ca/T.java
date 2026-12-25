package p039ca;

import T9.t;
import expo.modules.kotlin.types.b;
import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class T implements a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f27858a;

    public T(List list) {
        n.g(list, "providers");
        this.f27858a = list;
    }

    @Override // p039ca.a0
    public b a(p125ib.n nVar) throws t {
        n.g(nVar, "type");
        Iterator it = this.f27858a.iterator();
        while (it.hasNext()) {
            try {
                return ((a0) it.next()).a(nVar);
            } catch (t unused) {
            }
        }
        throw new t(nVar);
    }
}
