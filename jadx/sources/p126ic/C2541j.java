package p126ic;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ic.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2541j implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC2553p f37879q;

    public C2541j(AbstractC2553p abstractC2553p) {
        this.f37879q = abstractC2553p;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC2553p.D(this.f37879q, (AbstractC2553p.b) obj);
    }
}
