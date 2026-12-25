package K2;

import E2.j;
import G1.Y;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class h implements j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c f8223q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long[] f8224r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Map f8225s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Map f8226t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Map f8227u;

    public h(c cVar, Map map, Map map2, Map map3) {
        this.f8223q = cVar;
        this.f8226t = map2;
        this.f8227u = map3;
        this.f8225s = map != null ? Collections.unmodifiableMap(map) : Collections.EMPTY_MAP;
        this.f8224r = cVar.j();
    }

    @Override // E2.j
    public int a(long j10) {
        int iG = Y.g(this.f8224r, j10, false, false);
        if (iG < this.f8224r.length) {
            return iG;
        }
        return -1;
    }

    @Override // E2.j
    public List f(long j10) {
        return this.f8223q.h(j10, this.f8225s, this.f8226t, this.f8227u);
    }

    @Override // E2.j
    public long g(int i10) {
        return this.f8224r[i10];
    }

    @Override // E2.j
    public int h() {
        return this.f8224r.length;
    }
}
