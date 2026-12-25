package p070ec;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class T implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final X f34698q;

    public T(X x10) {
        this.f34698q = x10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return X.v(this.f34698q, ((Number) obj).intValue());
    }
}
