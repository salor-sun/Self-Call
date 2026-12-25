package p074f2;

import java.util.Arrays;

/* JADX INFO: renamed from: f2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C2392i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f35209d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f35211f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f35206a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f35207b = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f35210e = -9223372036854775807L;

    /* JADX INFO: renamed from: f2.i$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f35212a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f35213b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f35214c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f35215d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f35216e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f35217f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean[] f35218g = new boolean[15];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f35219h;

        private static int c(long j10) {
            return (int) (j10 % 15);
        }

        public long a() {
            long j10 = this.f35216e;
            if (j10 == 0) {
                return 0L;
            }
            return this.f35217f / j10;
        }

        public long b() {
            return this.f35217f;
        }

        public boolean d() {
            long j10 = this.f35215d;
            if (j10 == 0) {
                return false;
            }
            return this.f35218g[c(j10 - 1)];
        }

        public boolean e() {
            return this.f35215d > 15 && this.f35219h == 0;
        }

        public void f(long j10) {
            long j11 = this.f35215d;
            if (j11 == 0) {
                this.f35212a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f35212a;
                this.f35213b = j12;
                this.f35217f = j12;
                this.f35216e = 1L;
            } else {
                long j13 = j10 - this.f35214c;
                int iC = c(j11);
                if (Math.abs(j13 - this.f35213b) <= 1000000) {
                    this.f35216e++;
                    this.f35217f += j13;
                    boolean[] zArr = this.f35218g;
                    if (zArr[iC]) {
                        zArr[iC] = false;
                        this.f35219h--;
                    }
                } else {
                    boolean[] zArr2 = this.f35218g;
                    if (!zArr2[iC]) {
                        zArr2[iC] = true;
                        this.f35219h++;
                    }
                }
            }
            this.f35215d++;
            this.f35214c = j10;
        }

        public void g() {
            this.f35215d = 0L;
            this.f35216e = 0L;
            this.f35217f = 0L;
            this.f35219h = 0;
            Arrays.fill(this.f35218g, false);
        }
    }

    public long a() {
        if (e()) {
            return this.f35206a.a();
        }
        return -9223372036854775807L;
    }

    public float b() {
        if (e()) {
            return (float) (1.0E9d / this.f35206a.a());
        }
        return -1.0f;
    }

    public int c() {
        return this.f35211f;
    }

    public long d() {
        if (e()) {
            return this.f35206a.b();
        }
        return -9223372036854775807L;
    }

    public boolean e() {
        return this.f35206a.e();
    }

    public void f(long j10) {
        this.f35206a.f(j10);
        if (this.f35206a.e() && !this.f35209d) {
            this.f35208c = false;
        } else if (this.f35210e != -9223372036854775807L) {
            if (!this.f35208c || this.f35207b.d()) {
                this.f35207b.g();
                this.f35207b.f(this.f35210e);
            }
            this.f35208c = true;
            this.f35207b.f(j10);
        }
        if (this.f35208c && this.f35207b.e()) {
            a aVar = this.f35206a;
            this.f35206a = this.f35207b;
            this.f35207b = aVar;
            this.f35208c = false;
            this.f35209d = false;
        }
        this.f35210e = j10;
        this.f35211f = this.f35206a.e() ? 0 : this.f35211f + 1;
    }

    public void g() {
        this.f35206a.g();
        this.f35207b.g();
        this.f35208c = false;
        this.f35210e = -9223372036854775807L;
        this.f35211f = 0;
    }
}
