package A2;

import G1.AbstractC0899v;
import G1.H;
import G1.Y;
import p102h2.F;
import p102h2.J;
import p102h2.K;

/* JADX INFO: loaded from: classes.dex */
final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f83a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f84b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f85c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f86d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f87e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f88f;

    private h(long[] jArr, long[] jArr2, long j10, long j11, long j12, int i10) {
        this.f83a = jArr;
        this.f84b = jArr2;
        this.f85c = j10;
        this.f86d = j11;
        this.f87e = j12;
        this.f88f = i10;
    }

    public static h a(long j10, long j11, F.a aVar, H h10) {
        int iM;
        h10.c0(6);
        int iV = h10.v();
        long j12 = j11 + ((long) aVar.f36859c);
        long jMax = ((long) iV) + j12;
        int iV2 = h10.v();
        if (iV2 <= 0) {
            return null;
        }
        long jK1 = Y.k1((((long) iV2) * ((long) aVar.f36863g)) - 1, aVar.f36860d);
        int iU = h10.U();
        int iU2 = h10.U();
        int iU3 = h10.U();
        h10.c0(2);
        int i10 = iU2;
        long[] jArr = new long[iU];
        long[] jArr2 = new long[iU];
        int i11 = 0;
        long j13 = j11 + ((long) aVar.f36859c);
        while (i11 < iU) {
            long[] jArr3 = jArr2;
            long[] jArr4 = jArr;
            jArr4[i11] = (((long) i11) * jK1) / ((long) iU);
            jArr3[i11] = j13;
            if (iU3 == 1) {
                iM = h10.M();
            } else if (iU3 == 2) {
                iM = h10.U();
            } else if (iU3 == 3) {
                iM = h10.P();
            } else {
                if (iU3 != 4) {
                    return null;
                }
                iM = h10.Q();
            }
            int i12 = i11;
            int i13 = i10;
            j13 += ((long) iM) * ((long) i13);
            i10 = i13;
            i11 = i12 + 1;
            iU = iU;
            jArr = jArr4;
            jArr2 = jArr3;
        }
        long[] jArr5 = jArr2;
        long[] jArr6 = jArr;
        if (j10 != -1 && j10 != jMax) {
            AbstractC0899v.i("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + jMax);
        }
        if (jMax != j13) {
            AbstractC0899v.i("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j13 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j13);
        }
        return new h(jArr6, jArr5, jK1, j12, jMax, aVar.f36862f);
    }

    @Override // A2.g
    public long c(long j10) {
        return this.f83a[Y.k(this.f84b, j10, true, true)];
    }

    @Override // A2.g
    public long e() {
        return this.f86d;
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        int iK = Y.k(this.f83a, j10, true, true);
        K k10 = new K(this.f83a[iK], this.f84b[iK]);
        if (k10.f36870a >= j10 || iK == this.f83a.length - 1) {
            return new J.a(k10);
        }
        int i10 = iK + 1;
        return new J.a(k10, new K(this.f83a[i10], this.f84b[i10]));
    }

    @Override // A2.g
    public long i() {
        return this.f87e;
    }

    @Override // p102h2.J
    public boolean j() {
        return true;
    }

    @Override // A2.g
    public int l() {
        return this.f88f;
    }

    @Override // p102h2.J
    public long m() {
        return this.f85c;
    }
}
