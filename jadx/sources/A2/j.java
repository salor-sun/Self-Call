package A2;

import G1.AbstractC0879a;
import G1.Y;
import p102h2.F;
import p102h2.J;
import p102h2.K;

/* JADX INFO: loaded from: classes.dex */
final class j implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f95a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f96b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f97c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f98d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f99e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long[] f101g;

    private j(long j10, int i10, long j11, int i11, long j12, long[] jArr) {
        this.f95a = j10;
        this.f96b = i10;
        this.f97c = j11;
        this.f98d = i11;
        this.f99e = j12;
        this.f101g = jArr;
        this.f100f = j12 != -1 ? j10 + j12 : -1L;
    }

    public static j a(i iVar, long j10) {
        long jA = iVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        F.a aVar = iVar.f89a;
        return new j(j10, aVar.f36859c, jA, aVar.f36862f, iVar.f91c, iVar.f94f);
    }

    private long b(int i10) {
        return (this.f97c * ((long) i10)) / 100;
    }

    @Override // A2.g
    public long c(long j10) {
        long j11 = j10 - this.f95a;
        if (!j() || j11 <= this.f96b) {
            return 0L;
        }
        long[] jArr = (long[]) AbstractC0879a.i(this.f101g);
        double d10 = (j11 * 256.0d) / this.f99e;
        int iK = Y.k(jArr, (long) d10, true, true);
        long jB = b(iK);
        long j12 = jArr[iK];
        int i10 = iK + 1;
        long jB2 = b(i10);
        long j13 = iK == 99 ? 256L : jArr[i10];
        return jB + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jB2 - jB));
    }

    @Override // A2.g
    public long e() {
        return this.f95a + ((long) this.f96b);
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        if (!j()) {
            return new J.a(new K(0L, this.f95a + ((long) this.f96b)));
        }
        long jS = Y.s(j10, 0L, this.f97c);
        double d10 = (jS * 100.0d) / this.f97c;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = (long[]) AbstractC0879a.i(this.f101g);
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        return new J.a(new K(jS, this.f95a + Y.s(Math.round((d11 / 256.0d) * this.f99e), this.f96b, this.f99e - 1)));
    }

    @Override // A2.g
    public long i() {
        return this.f100f;
    }

    @Override // p102h2.J
    public boolean j() {
        return this.f101g != null;
    }

    @Override // A2.g
    public int l() {
        return this.f98d;
    }

    @Override // p102h2.J
    public long m() {
        return this.f97c;
    }
}
