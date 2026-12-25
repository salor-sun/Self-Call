package p251rb;

import Qb.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class Q implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f42509q;

    public Q(c cVar) {
        this.f42509q = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Boolean.valueOf(S.g(this.f42509q, (c) obj));
    }
}
