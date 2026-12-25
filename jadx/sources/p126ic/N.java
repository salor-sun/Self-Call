package p126ic;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class N implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Function1 f37816q;

    public N(Function1 function1) {
        this.f37816q = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Q.n(this.f37816q, (S) obj);
    }
}
