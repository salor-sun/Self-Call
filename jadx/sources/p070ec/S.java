package p070ec;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class S implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final X f34697q;

    public S(X x10) {
        this.f34697q = x10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return X.f(this.f34697q, ((Number) obj).intValue());
    }
}
