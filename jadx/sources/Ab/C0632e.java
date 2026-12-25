package Ab;

import kotlin.jvm.functions.Function1;
import p251rb.InterfaceC2928b;
import p251rb.g0;

/* JADX INFO: renamed from: Ab.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C0632e implements Function1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g0 f620q;

    public C0632e(g0 g0Var) {
        this.f620q = g0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object c(Object obj) {
        return Boolean.valueOf(C0633f.l(this.f620q, (InterfaceC2928b) obj));
    }
}
