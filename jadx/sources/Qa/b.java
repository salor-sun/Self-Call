package Qa;

import kotlin.jvm.functions.Function1;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements i.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function1 f13804q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final i.c f13805r;

    public b(i.c cVar, Function1 function1) {
        n.g(cVar, "baseKey");
        n.g(function1, "safeCast");
        this.f13804q = function1;
        this.f13805r = cVar instanceof b ? ((b) cVar).f13805r : cVar;
    }

    public final boolean a(i.c cVar) {
        n.g(cVar, "key");
        return cVar == this || this.f13805r == cVar;
    }

    public final i.b b(i.b bVar) {
        n.g(bVar, "element");
        return (i.b) this.f13804q.c(bVar);
    }
}
