package p102h2;

import G1.AbstractC0879a;
import G1.Y;

/* JADX INFO: loaded from: classes.dex */
public final class x implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f37043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37044b;

    public x(y yVar, long j10) {
        this.f37043a = yVar;
        this.f37044b = j10;
    }

    private K a(long j10, long j11) {
        return new K((j10 * 1000000) / ((long) this.f37043a.f37049e), this.f37044b + j11);
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        AbstractC0879a.i(this.f37043a.f37055k);
        y yVar = this.f37043a;
        y.a aVar = yVar.f37055k;
        long[] jArr = aVar.f37057a;
        long[] jArr2 = aVar.f37058b;
        int iK = Y.k(jArr, yVar.i(j10), true, false);
        K kA = a(iK == -1 ? 0L : jArr[iK], iK != -1 ? jArr2[iK] : 0L);
        if (kA.f36870a == j10 || iK == jArr.length - 1) {
            return new J.a(kA);
        }
        int i10 = iK + 1;
        return new J.a(kA, a(jArr[i10], jArr2[i10]));
    }

    @Override // p102h2.J
    public boolean j() {
        return true;
    }

    @Override // p102h2.J
    public long m() {
        return this.f37043a.f();
    }
}
