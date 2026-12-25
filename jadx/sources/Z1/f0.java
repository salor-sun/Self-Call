package Z1;

import G1.AbstractC0879a;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends D1.V {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f19350r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final D1.A f19351s = new D1.A.c().c("SinglePeriodTimeline").h(Uri.EMPTY).a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f19352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f19353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f19354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f19355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f19356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f19357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f19358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f19359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f19360m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f19361n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f19362o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final D1.A f19363p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final D1.A.g f19364q;

    public f0(long j10, boolean z10, boolean z11, boolean z12, Object obj, D1.A a10) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, a10);
    }

    @Override // D1.V
    public int f(Object obj) {
        return f19350r.equals(obj) ? 0 : -1;
    }

    @Override // D1.V
    public D1.V.b k(int i10, D1.V.b bVar, boolean z10) {
        AbstractC0879a.c(i10, 0, 1);
        return bVar.t(null, z10 ? f19350r : null, 0, this.f19355h, -this.f19357j);
    }

    @Override // D1.V
    public int m() {
        return 1;
    }

    @Override // D1.V
    public Object q(int i10) {
        AbstractC0879a.c(i10, 0, 1);
        return f19350r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
      0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // D1.V
    public D1.V.d s(int i10, D1.V.d dVar, long j10) {
        long j11;
        AbstractC0879a.c(i10, 0, 1);
        long j12 = this.f19358k;
        boolean z10 = this.f19360m;
        if (!z10 || this.f19361n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f19356i;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        return dVar.h(D1.V.d.f3009q, this.f19363p, this.f19362o, this.f19352e, this.f19353f, this.f19354g, this.f19359l, z10, this.f19364q, j11, this.f19356i, 0, 0, this.f19357j);
    }

    @Override // D1.V
    public int t() {
        return 1;
    }

    public f0(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, D1.A a10) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, a10, z12 ? a10.f2671d : null);
    }

    public f0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, D1.A a10, D1.A.g gVar) {
        this.f19352e = j10;
        this.f19353f = j11;
        this.f19354g = j12;
        this.f19355h = j13;
        this.f19356i = j14;
        this.f19357j = j15;
        this.f19358k = j16;
        this.f19359l = z10;
        this.f19360m = z11;
        this.f19361n = z12;
        this.f19362o = obj;
        this.f19363p = (D1.A) AbstractC0879a.e(a10);
        this.f19364q = gVar;
    }
}
