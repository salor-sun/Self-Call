package p294uc;

import Ma.D;
import Qa.e;
import Ra.b;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public abstract Object d(Object obj, e eVar);

    public abstract Object i(Iterator it, e eVar);

    public final Object m(i iVar, e eVar) {
        Object objI = i(iVar.iterator(), eVar);
        return objI == b.e() ? objI : D.f10906a;
    }
}
