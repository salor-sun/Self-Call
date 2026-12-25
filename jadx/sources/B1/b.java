package B1;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {
    /* JADX WARN: Multi-variable type inference failed */
    public b() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // B1.a
    public Object a(a.c cVar) {
        n.g(cVar, "key");
        return b().get(cVar);
    }

    public final void c(a.c cVar, Object obj) {
        n.g(cVar, "key");
        b().put(cVar, obj);
    }

    public b(Map map) {
        n.g(map, "initialExtras");
        b().putAll(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(a aVar) {
        this(aVar.b());
        n.g(aVar, "initialExtras");
    }

    public /* synthetic */ b(a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? a.b.f1020c : aVar);
    }
}
