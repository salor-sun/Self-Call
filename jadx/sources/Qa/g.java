package Qa;

import Ma.D;
import Ma.q;
import kotlin.jvm.functions.Function2;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static final e a(Function2 function2, Object obj, e eVar) {
        n.g(function2, "<this>");
        n.g(eVar, "completion");
        return new k(Ra.b.c(Ra.b.a(function2, obj, eVar)), Ra.b.e());
    }

    public static final void b(Function2 function2, Object obj, e eVar) {
        n.g(function2, "<this>");
        n.g(eVar, "completion");
        Ra.b.c(Ra.b.a(function2, obj, eVar)).H(q.b(D.f10906a));
    }
}
