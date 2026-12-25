package p126ic;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ic.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2549n implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2553p f37891q;

    public C2549n(AbstractC2553p abstractC2553p) {
        this.f37891q = abstractC2553p;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC2553p.H(this.f37891q, (S) obj);
    }
}
