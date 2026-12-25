package p336xc;

import Na.AbstractC1199u;
import Qa.e;
import java.util.Collection;

/* JADX INFO: renamed from: xc.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3139f {
    public static final Object a(Collection collection, e eVar) {
        return collection.isEmpty() ? AbstractC1199u.l() : new C3137e((V[]) collection.toArray(new V[0])).c(eVar);
    }

    public static final Object b(V[] vArr, e eVar) {
        return vArr.length == 0 ? AbstractC1199u.l() : new C3137e(vArr).c(eVar);
    }
}
