package p102h2;

/* JADX INFO: renamed from: h2.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2465i implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f36986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f36989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f36990e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f36991f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f36992g;

    public C2465i(long j10, long j11, int i10, int i11, boolean z10) {
        this.f36986a = j10;
        this.f36987b = j11;
        this.f36988c = i11 == -1 ? 1 : i11;
        this.f36990e = i10;
        this.f36992g = z10;
        if (j10 == -1) {
            this.f36989d = -1L;
            this.f36991f = -9223372036854775807L;
        } else {
            this.f36989d = j10 - j11;
            this.f36991f = d(j10, j11, i10);
        }
    }

    private long a(long j10) {
        long j11 = (j10 * ((long) this.f36990e)) / 8000000;
        int i10 = this.f36988c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f36989d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f36987b + Math.max(jMin, 0L);
    }

    private static long d(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    public long b(long j10) {
        return d(j10, this.f36987b, this.f36990e);
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        if (this.f36989d == -1 && !this.f36992g) {
            return new J.a(new K(0L, this.f36987b));
        }
        long jA = a(j10);
        long jB = b(jA);
        K k10 = new K(jB, jA);
        if (this.f36989d != -1 && jB < j10) {
            int i10 = this.f36988c;
            if (((long) i10) + jA < this.f36986a) {
                long j11 = jA + ((long) i10);
                return new J.a(k10, new K(b(j11), j11));
            }
        }
        return new J.a(k10);
    }

    @Override // p102h2.J
    public boolean j() {
        return this.f36989d != -1 || this.f36992g;
    }

    @Override // p102h2.J
    public long m() {
        return this.f36991f;
    }
}
