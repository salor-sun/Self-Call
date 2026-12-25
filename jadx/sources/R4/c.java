package R4;

import android.os.SystemClock;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T4.b f15430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f15431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f15433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f15434e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f15435f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f15436g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f15437h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f15438i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f15439j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f15440k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f15441l;

    public c(T4.b bVar) {
        n.g(bVar, "frameScheduler");
        this.f15430a = bVar;
        this.f15432c = 8L;
        this.f15439j = -1;
        this.f15440k = -1;
    }

    private final long d() {
        return SystemClock.uptimeMillis();
    }

    public final int a() {
        long jD = this.f15431b ? (d() - this.f15435f) + this.f15433d : Math.max(this.f15437h, 0L);
        int iB = this.f15430a.b(jD, this.f15437h);
        this.f15437h = jD;
        return iB;
    }

    public final boolean b() {
        return this.f15431b;
    }

    public final long c() {
        if (!this.f15431b) {
            return -1L;
        }
        long jA = this.f15430a.a(d() - this.f15435f);
        if (jA == -1) {
            this.f15431b = false;
            return -1L;
        }
        long j10 = jA + this.f15432c;
        this.f15436g = this.f15435f + j10;
        return j10;
    }

    public final void e() {
        this.f15441l++;
    }

    public final void f(int i10) {
        this.f15439j = i10;
    }

    public final void g(boolean z10) {
        this.f15431b = z10;
    }

    public final boolean h() {
        return this.f15439j != -1 && d() >= this.f15436g;
    }

    public final void i() {
        if (this.f15431b) {
            return;
        }
        long jD = d();
        long j10 = jD - this.f15434e;
        this.f15435f = j10;
        this.f15436g = j10;
        this.f15437h = jD - this.f15438i;
        this.f15439j = this.f15440k;
        this.f15431b = true;
    }

    public final void j() {
        if (this.f15431b) {
            long jD = d();
            this.f15434e = jD - this.f15435f;
            this.f15438i = jD - this.f15437h;
            this.f15435f = 0L;
            this.f15436g = 0L;
            this.f15437h = -1L;
            this.f15439j = -1;
            this.f15431b = false;
        }
    }
}
