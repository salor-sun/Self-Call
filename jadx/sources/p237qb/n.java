package p237qb;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class n implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u f42248q;

    public n(u uVar) {
        this.f42248q = uVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return u.s(this.f42248q, (Pair) obj);
    }
}
