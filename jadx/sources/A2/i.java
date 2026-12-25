package A2;

import G1.H;
import G1.Y;
import p102h2.F;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.a f89a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f90b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f91c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f92d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f93e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f94f;

    private i(F.a aVar, long j10, long j11, long[] jArr, int i10, int i11) {
        this.f89a = new F.a(aVar);
        this.f90b = j10;
        this.f91c = j11;
        this.f94f = jArr;
        this.f92d = i10;
        this.f93e = i11;
    }

    public static i b(F.a aVar, H h10) {
        long[] jArr;
        int i10;
        int i11;
        int iV = h10.v();
        int iQ = (iV & 1) != 0 ? h10.Q() : -1;
        long jO = (iV & 2) != 0 ? h10.O() : -1L;
        if ((iV & 4) == 4) {
            jArr = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr[i12] = h10.M();
            }
        } else {
            jArr = null;
        }
        long[] jArr2 = jArr;
        if ((iV & 8) != 0) {
            h10.c0(4);
        }
        if (h10.a() >= 24) {
            h10.c0(21);
            int iP = h10.P();
            i11 = iP & 4095;
            i10 = (16773120 & iP) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new i(aVar, iQ, jO, jArr2, i10, i11);
    }

    public long a() {
        long j10 = this.f90b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        F.a aVar = this.f89a;
        return Y.k1((j10 * ((long) aVar.f36863g)) - 1, aVar.f36860d);
    }
}
