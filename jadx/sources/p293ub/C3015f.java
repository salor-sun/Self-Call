package p293ub;

import kotlin.jvm.functions.Function1;
import p140jc.g;

/* JADX INFO: renamed from: ub.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C3015f implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC3016g f43954q;

    public C3015f(AbstractC3016g abstractC3016g) {
        this.f43954q = abstractC3016g;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return AbstractC3016g.U0(this.f43954q, (g) obj);
    }
}
