package p126ic;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ic.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2545l implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2553p f37884q;

    public C2545l(AbstractC2553p abstractC2553p) {
        this.f37884q = abstractC2553p;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC2553p.F(this.f37884q, (S) obj);
    }
}
