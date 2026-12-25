package androidx.media3.exoplayer;

import android.os.SystemClock;
import java.util.List;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
final class K0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Z1.D.b f24411u = new Z1.D.b(new Object());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1.V f24412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z1.D.b f24413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1851s f24417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f24418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Z1.n0 f24419h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p031c2.H f24420i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f24421j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Z1.D.b f24422k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f24423l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f24424m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f24425n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final D1.M f24426o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f24427p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile long f24428q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile long f24429r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile long f24430s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public volatile long f24431t;

    public K0(D1.V v10, Z1.D.b bVar, long j10, long j11, int i10, C1851s c1851s, boolean z10, Z1.n0 n0Var, p031c2.H h10, List list, Z1.D.b bVar2, boolean z11, int i11, int i12, D1.M m10, long j12, long j13, long j14, long j15, boolean z12) {
        this.f24412a = v10;
        this.f24413b = bVar;
        this.f24414c = j10;
        this.f24415d = j11;
        this.f24416e = i10;
        this.f24417f = c1851s;
        this.f24418g = z10;
        this.f24419h = n0Var;
        this.f24420i = h10;
        this.f24421j = list;
        this.f24422k = bVar2;
        this.f24423l = z11;
        this.f24424m = i11;
        this.f24425n = i12;
        this.f24426o = m10;
        this.f24428q = j12;
        this.f24429r = j13;
        this.f24430s = j14;
        this.f24431t = j15;
        this.f24427p = z12;
    }

    public static K0 k(p031c2.H h10) {
        D1.V v10 = D1.V.f2983a;
        Z1.D.b bVar = f24411u;
        return new K0(v10, bVar, -9223372036854775807L, 0L, 1, null, false, Z1.n0.f19433d, h10, AbstractC1937u.F(), bVar, false, 1, 0, D1.M.f2939d, 0L, 0L, 0L, 0L, false);
    }

    public static Z1.D.b l() {
        return f24411u;
    }

    public K0 a() {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, this.f24416e, this.f24417f, this.f24418g, this.f24419h, this.f24420i, this.f24421j, this.f24422k, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, this.f24429r, m(), SystemClock.elapsedRealtime(), this.f24427p);
    }

    public K0 b(boolean z10) {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, this.f24416e, this.f24417f, z10, this.f24419h, this.f24420i, this.f24421j, this.f24422k, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, this.f24429r, this.f24430s, this.f24431t, this.f24427p);
    }

    public K0 c(Z1.D.b bVar) {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, this.f24416e, this.f24417f, this.f24418g, this.f24419h, this.f24420i, this.f24421j, bVar, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, this.f24429r, this.f24430s, this.f24431t, this.f24427p);
    }

    public K0 d(Z1.D.b bVar, long j10, long j11, long j12, long j13, Z1.n0 n0Var, p031c2.H h10, List list) {
        return new K0(this.f24412a, bVar, j11, j12, this.f24416e, this.f24417f, this.f24418g, n0Var, h10, list, this.f24422k, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, j13, j10, SystemClock.elapsedRealtime(), this.f24427p);
    }

    public K0 e(boolean z10, int i10, int i11) {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, this.f24416e, this.f24417f, this.f24418g, this.f24419h, this.f24420i, this.f24421j, this.f24422k, z10, i10, i11, this.f24426o, this.f24428q, this.f24429r, this.f24430s, this.f24431t, this.f24427p);
    }

    public K0 f(C1851s c1851s) {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, this.f24416e, c1851s, this.f24418g, this.f24419h, this.f24420i, this.f24421j, this.f24422k, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, this.f24429r, this.f24430s, this.f24431t, this.f24427p);
    }

    public K0 g(D1.M m10) {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, this.f24416e, this.f24417f, this.f24418g, this.f24419h, this.f24420i, this.f24421j, this.f24422k, this.f24423l, this.f24424m, this.f24425n, m10, this.f24428q, this.f24429r, this.f24430s, this.f24431t, this.f24427p);
    }

    public K0 h(int i10) {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, i10, this.f24417f, this.f24418g, this.f24419h, this.f24420i, this.f24421j, this.f24422k, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, this.f24429r, this.f24430s, this.f24431t, this.f24427p);
    }

    public K0 i(boolean z10) {
        return new K0(this.f24412a, this.f24413b, this.f24414c, this.f24415d, this.f24416e, this.f24417f, this.f24418g, this.f24419h, this.f24420i, this.f24421j, this.f24422k, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, this.f24429r, this.f24430s, this.f24431t, z10);
    }

    public K0 j(D1.V v10) {
        return new K0(v10, this.f24413b, this.f24414c, this.f24415d, this.f24416e, this.f24417f, this.f24418g, this.f24419h, this.f24420i, this.f24421j, this.f24422k, this.f24423l, this.f24424m, this.f24425n, this.f24426o, this.f24428q, this.f24429r, this.f24430s, this.f24431t, this.f24427p);
    }

    public long m() {
        long j10;
        long j11;
        if (!n()) {
            return this.f24430s;
        }
        do {
            j10 = this.f24431t;
            j11 = this.f24430s;
        } while (j10 != this.f24431t);
        return G1.Y.U0(G1.Y.B1(j11) + ((long) ((SystemClock.elapsedRealtime() - j10) * this.f24426o.f2942a)));
    }

    public boolean n() {
        return this.f24416e == 3 && this.f24423l && this.f24425n == 0;
    }

    public void o(long j10) {
        this.f24430s = j10;
        this.f24431t = SystemClock.elapsedRealtime();
    }
}
