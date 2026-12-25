package A2;

import G1.Y;
import android.util.Pair;
import p102h2.J;
import p102h2.K;
import p298v2.l;

/* JADX INFO: loaded from: classes.dex */
final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f57a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f58b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f59c;

    private c(long[] jArr, long[] jArr2, long j10) {
        this.f57a = jArr;
        this.f58b = jArr2;
        this.f59c = j10 == -9223372036854775807L ? Y.U0(jArr2[jArr2.length - 1]) : j10;
    }

    public static c a(long j10, l lVar, long j11) {
        int length = lVar.f44592e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (lVar.f44590c + lVar.f44592e[i12]);
            j12 += (long) (lVar.f44591d + lVar.f44593f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new c(jArr, jArr2, j11);
    }

    private static Pair b(long j10, long[] jArr, long[] jArr2) {
        int iK = Y.k(jArr, j10, true, true);
        long j11 = jArr[iK];
        long j12 = jArr2[iK];
        int i10 = iK + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // A2.g
    public long c(long j10) {
        return Y.U0(((Long) b(j10, this.f57a, this.f58b).second).longValue());
    }

    @Override // A2.g
    public long e() {
        return 0L;
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        Pair pairB = b(Y.B1(Y.s(j10, 0L, this.f59c)), this.f58b, this.f57a);
        return new J.a(new K(Y.U0(((Long) pairB.first).longValue()), ((Long) pairB.second).longValue()));
    }

    @Override // A2.g
    public long i() {
        return -1L;
    }

    @Override // p102h2.J
    public boolean j() {
        return true;
    }

    @Override // A2.g
    public int l() {
        return -2147483647;
    }

    @Override // p102h2.J
    public long m() {
        return this.f59c;
    }
}
