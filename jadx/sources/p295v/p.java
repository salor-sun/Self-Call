package p295v;

import Qa.e;
import kotlin.jvm.functions.Function2;
import p281u.q;

/* JADX INFO: loaded from: classes.dex */
public interface p {

    public static final class a {
    }

    static /* synthetic */ Object a(p pVar, q qVar, Function2 function2, e eVar, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drag");
        }
        if ((i10 & 1) != 0) {
            qVar = q.Default;
        }
        return pVar.b(qVar, function2, eVar);
    }

    Object b(q qVar, Function2 function2, e eVar);
}
