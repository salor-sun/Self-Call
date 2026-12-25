package p126ic;

import kotlin.jvm.functions.Function1;
import p140jc.g;

/* JADX INFO: loaded from: classes2.dex */
class P implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Q f37827q;

    public P(Q q10) {
        this.f37827q = q10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Q.h(this.f37827q, (g) obj);
    }
}
