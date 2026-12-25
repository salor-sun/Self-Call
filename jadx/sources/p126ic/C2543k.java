package p126ic;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ic.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2543k implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2553p f37881q;

    public C2543k(AbstractC2553p abstractC2553p) {
        this.f37881q = abstractC2553p;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC2553p.E(this.f37881q, (v0) obj);
    }
}
