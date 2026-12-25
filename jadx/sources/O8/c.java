package O8;

import Na.AbstractC1199u;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f12278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f12279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f12280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f12281d;

    public c(d dVar, n nVar, a aVar, b bVar, List list) {
        p026bb.n.g(dVar, "loadings");
        p026bb.n.g(list, "operationHistory");
        this.f12278a = dVar;
        this.f12279b = nVar;
        this.f12280c = aVar;
        this.f12281d = list;
    }

    public static /* synthetic */ c b(c cVar, d dVar, n nVar, a aVar, b bVar, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = cVar.f12278a;
        }
        if ((i10 & 2) != 0) {
            nVar = cVar.f12279b;
        }
        if ((i10 & 4) != 0) {
            aVar = cVar.f12280c;
        }
        if ((i10 & 8) != 0) {
            cVar.getClass();
            bVar = null;
        }
        if ((i10 & 16) != 0) {
            list = cVar.f12281d;
        }
        List list2 = list;
        a aVar2 = aVar;
        return cVar.a(dVar, nVar, aVar2, bVar, list2);
    }

    public final c a(d dVar, n nVar, a aVar, b bVar, List list) {
        p026bb.n.g(dVar, "loadings");
        p026bb.n.g(list, "operationHistory");
        return new c(dVar, nVar, aVar, bVar, list);
    }

    public final d c() {
        return this.f12278a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return p026bb.n.c(this.f12278a, cVar.f12278a) && p026bb.n.c(this.f12279b, cVar.f12279b) && p026bb.n.c(this.f12280c, cVar.f12280c) && p026bb.n.c(null, null) && p026bb.n.c(this.f12281d, cVar.f12281d);
    }

    public int hashCode() {
        int iHashCode = this.f12278a.hashCode() * 31;
        n nVar = this.f12279b;
        int iHashCode2 = (iHashCode + (nVar == null ? 0 : nVar.hashCode())) * 31;
        a aVar = this.f12280c;
        return ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 961) + this.f12281d.hashCode();
    }

    public String toString() {
        return "IapStatus(loadings=" + this.f12278a + ", lastPurchaseResult=" + this.f12279b + ", lastError=" + this.f12280c + ", currentOperation=" + ((Object) null) + ", operationHistory=" + this.f12281d + ")";
    }

    public /* synthetic */ c(d dVar, n nVar, a aVar, b bVar, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new d(false, false, false, null, 15, null) : dVar, (i10 & 2) != 0 ? null : nVar, (i10 & 4) != 0 ? null : aVar, (i10 & 8) != 0 ? null : bVar, (i10 & 16) != 0 ? AbstractC1199u.l() : list);
    }
}
