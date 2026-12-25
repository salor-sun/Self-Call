package Eb;

import kotlin.jvm.functions.Function1;
import p251rb.g0;

/* JADX INFO: renamed from: Eb.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0791v implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g0 f4774q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C0795z f4775r;

    public C0791v(g0 g0Var, C0795z c0795z) {
        this.f4774q = g0Var;
        this.f4775r = c0795z;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return C0795z.g1(this.f4774q, this.f4775r, (Qb.f) obj);
    }
}
