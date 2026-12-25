package p070ec;

import Lb.r;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
class V implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final X f34701q;

    public V(X x10) {
        this.f34701q = x10;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return X.z(this.f34701q, (r) obj);
    }
}
