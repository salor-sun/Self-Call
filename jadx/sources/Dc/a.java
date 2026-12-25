package Dc;

import Cc.AbstractC0711i;
import Ma.D;
import Ma.q;
import Ma.r;
import Qa.e;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    private static final void a(e eVar, Throwable th) throws Throwable {
        q.a aVar = q.f10928r;
        eVar.H(q.b(r.a(th)));
        throw th;
    }

    public static final void b(e eVar, e eVar2) throws Throwable {
        try {
            e eVarC = Ra.b.c(eVar);
            q.a aVar = q.f10928r;
            AbstractC0711i.b(eVarC, q.b(D.f10906a));
        } catch (Throwable th) {
            a(eVar2, th);
        }
    }

    public static final void c(Function2 function2, Object obj, e eVar) {
        try {
            e eVarC = Ra.b.c(Ra.b.a(function2, obj, eVar));
            q.a aVar = q.f10928r;
            AbstractC0711i.b(eVarC, q.b(D.f10906a));
        } catch (Throwable th) {
            a(eVar, th);
        }
    }
}
