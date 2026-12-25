package Db;

import Hb.InterfaceC0913a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class f implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g f3773q;

    public f(g gVar) {
        this.f3773q = gVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return g.b(this.f3773q, (InterfaceC0913a) obj);
    }
}
