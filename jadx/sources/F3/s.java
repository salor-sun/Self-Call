package F3;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f5360a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f5361b = new HashMap();

    s() {
    }

    private Map b(boolean z10) {
        return z10 ? this.f5361b : this.f5360a;
    }

    l a(D3.f fVar, boolean z10) {
        return (l) b(z10).get(fVar);
    }

    void c(D3.f fVar, l lVar) {
        b(lVar.p()).put(fVar, lVar);
    }

    void d(D3.f fVar, l lVar) {
        Map mapB = b(lVar.p());
        if (lVar.equals(mapB.get(fVar))) {
            mapB.remove(fVar);
        }
    }
}
