package p293ub;

import kotlin.jvm.functions.Function1;
import p126ic.M0;

/* JADX INFO: renamed from: ub.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C3014e implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC3016g f43953q;

    public C3014e(AbstractC3016g abstractC3016g) {
        this.f43953q = abstractC3016g;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC3016g.a1(this.f43953q, (M0) obj);
    }
}
