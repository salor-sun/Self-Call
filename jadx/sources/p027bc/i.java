package p027bc;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p012ab.a;
import p026bb.n;
import p112hc.f;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p112hc.i f27402b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(a aVar) {
        this(null, aVar, 1, 0 == true ? 1 : 0);
        n.g(aVar, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k k(a aVar) {
        k kVar = (k) aVar.invoke();
        return kVar instanceof a ? ((a) kVar).h() : kVar;
    }

    @Override // p027bc.a
    protected k i() {
        return (k) this.f27402b.invoke();
    }

    public /* synthetic */ i(p112hc.n nVar, a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? f.f37333e : nVar, aVar);
    }

    public i(p112hc.n nVar, a aVar) {
        n.g(nVar, "storageManager");
        n.g(aVar, "getScope");
        this.f27402b = nVar.c(new h(aVar));
    }
}
