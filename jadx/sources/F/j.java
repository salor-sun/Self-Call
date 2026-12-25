package F;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4910a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4911b = new LinkedHashMap();

    public final a a(k kVar) {
        p026bb.n.g(kVar, "rippleHostView");
        return (a) this.f4911b.get(kVar);
    }

    public final k b(a aVar) {
        p026bb.n.g(aVar, "indicationInstance");
        return (k) this.f4910a.get(aVar);
    }

    public final void c(a aVar) {
        p026bb.n.g(aVar, "indicationInstance");
        k kVar = (k) this.f4910a.get(aVar);
        if (kVar != null) {
        }
        this.f4910a.remove(aVar);
    }

    public final void d(a aVar, k kVar) {
        p026bb.n.g(aVar, "indicationInstance");
        p026bb.n.g(kVar, "rippleHostView");
        this.f4910a.put(aVar, kVar);
        this.f4911b.put(kVar, aVar);
    }
}
