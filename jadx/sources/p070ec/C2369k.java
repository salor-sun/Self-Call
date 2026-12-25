package p070ec;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ec.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2369k implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2370l f34733q;

    public C2369k(C2370l c2370l) {
        this.f34733q = c2370l;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return C2370l.c(this.f34733q, (C2370l.a) obj);
    }
}
