package androidx.media3.exoplayer;

import android.os.SystemClock;

/* JADX INFO: renamed from: androidx.media3.exoplayer.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1832i implements L1.G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f24993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f24994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f24995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f24996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f24997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f24998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f24999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f25000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f25001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f25002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f25003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f25004l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f25005m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f25006n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f25007o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f25008p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f25009q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f25010r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f25011s;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.i$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f25012a = 0.97f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f25013b = 1.03f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f25014c = 1000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f25015d = 1.0E-7f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f25016e = G1.Y.U0(20);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f25017f = G1.Y.U0(500);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f25018g = 0.999f;

        public C1832i a() {
            return new C1832i(this.f25012a, this.f25013b, this.f25014c, this.f25015d, this.f25016e, this.f25017f, this.f25018g);
        }
    }

    private void f(long j10) {
        long j11 = this.f25010r + (this.f25011s * 3);
        if (this.f25005m > j11) {
            float fU0 = G1.Y.U0(this.f24995c);
            this.f25005m = p066e8.h.d(j11, this.f25002j, this.f25005m - (((long) ((this.f25008p - 1.0f) * fU0)) + ((long) ((this.f25006n - 1.0f) * fU0))));
            return;
        }
        long jS = G1.Y.s(j10 - ((long) (Math.max(0.0f, this.f25008p - 1.0f) / this.f24996d)), this.f25005m, j11);
        this.f25005m = jS;
        long j12 = this.f25004l;
        if (j12 == -9223372036854775807L || jS <= j12) {
            return;
        }
        this.f25005m = j12;
    }

    private void g() {
        long j10;
        long j11 = this.f25000h;
        if (j11 != -9223372036854775807L) {
            j10 = this.f25001i;
            if (j10 == -9223372036854775807L) {
                long j12 = this.f25003k;
                if (j12 != -9223372036854775807L && j11 < j12) {
                    j11 = j12;
                }
                j10 = this.f25004l;
                if (j10 == -9223372036854775807L || j11 <= j10) {
                    j10 = j11;
                }
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.f25002j == j10) {
            return;
        }
        this.f25002j = j10;
        this.f25005m = j10;
        this.f25010r = -9223372036854775807L;
        this.f25011s = -9223372036854775807L;
        this.f25009q = -9223372036854775807L;
    }

    private static long h(long j10, long j11, float f10) {
        return (long) ((j10 * f10) + ((1.0f - f10) * j11));
    }

    private void i(long j10, long j11) {
        long j12 = j10 - j11;
        long j13 = this.f25010r;
        if (j13 == -9223372036854775807L) {
            this.f25010r = j12;
            this.f25011s = 0L;
        } else {
            long jMax = Math.max(j12, h(j13, j12, this.f24999g));
            this.f25010r = jMax;
            this.f25011s = h(this.f25011s, Math.abs(j12 - jMax), this.f24999g);
        }
    }

    @Override // L1.G
    public float a(long j10, long j11) {
        if (this.f25000h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j10, j11);
        if (this.f25009q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f25009q < this.f24995c) {
            return this.f25008p;
        }
        this.f25009q = SystemClock.elapsedRealtime();
        f(j10);
        long j12 = j10 - this.f25005m;
        if (Math.abs(j12) < this.f24997e) {
            this.f25008p = 1.0f;
        } else {
            this.f25008p = G1.Y.q((this.f24996d * j12) + 1.0f, this.f25007o, this.f25006n);
        }
        return this.f25008p;
    }

    @Override // L1.G
    public long b() {
        return this.f25005m;
    }

    @Override // L1.G
    public void c() {
        long j10 = this.f25005m;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.f24998f;
        this.f25005m = j11;
        long j12 = this.f25004l;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.f25005m = j12;
        }
        this.f25009q = -9223372036854775807L;
    }

    @Override // L1.G
    public void d(D1.A.g gVar) {
        this.f25000h = G1.Y.U0(gVar.f2752a);
        this.f25003k = G1.Y.U0(gVar.f2753b);
        this.f25004l = G1.Y.U0(gVar.f2754c);
        float f10 = gVar.f2755d;
        if (f10 == -3.4028235E38f) {
            f10 = this.f24993a;
        }
        this.f25007o = f10;
        float f11 = gVar.f2756e;
        if (f11 == -3.4028235E38f) {
            f11 = this.f24994b;
        }
        this.f25006n = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            this.f25000h = -9223372036854775807L;
        }
        g();
    }

    @Override // L1.G
    public void e(long j10) {
        this.f25001i = j10;
        g();
    }

    private C1832i(float f10, float f11, long j10, float f12, long j11, long j12, float f13) {
        this.f24993a = f10;
        this.f24994b = f11;
        this.f24995c = j10;
        this.f24996d = f12;
        this.f24997e = j11;
        this.f24998f = j12;
        this.f24999g = f13;
        this.f25000h = -9223372036854775807L;
        this.f25001i = -9223372036854775807L;
        this.f25003k = -9223372036854775807L;
        this.f25004l = -9223372036854775807L;
        this.f25007o = f10;
        this.f25006n = f11;
        this.f25008p = 1.0f;
        this.f25009q = -9223372036854775807L;
        this.f25002j = -9223372036854775807L;
        this.f25005m = -9223372036854775807L;
        this.f25010r = -9223372036854775807L;
        this.f25011s = -9223372036854775807L;
    }
}
