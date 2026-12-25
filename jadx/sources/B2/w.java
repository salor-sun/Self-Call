package B2;

import G1.AbstractC0879a;
import G1.Y;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f1234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f1236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f1237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f1239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f1240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1241h;

    public w(t tVar, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, long j10) {
        AbstractC0879a.a(iArr.length == jArr2.length);
        AbstractC0879a.a(jArr.length == jArr2.length);
        AbstractC0879a.a(iArr2.length == jArr2.length);
        this.f1234a = tVar;
        this.f1236c = jArr;
        this.f1237d = iArr;
        this.f1238e = i10;
        this.f1239f = jArr2;
        this.f1240g = iArr2;
        this.f1241h = j10;
        this.f1235b = jArr.length;
        if (iArr2.length > 0) {
            int length = iArr2.length - 1;
            iArr2[length] = iArr2[length] | 536870912;
        }
    }

    public int a(long j10) {
        for (int iK = Y.k(this.f1239f, j10, true, false); iK >= 0; iK--) {
            if ((this.f1240g[iK] & 1) != 0) {
                return iK;
            }
        }
        return -1;
    }

    public int b(long j10) {
        for (int iG = Y.g(this.f1239f, j10, true, false); iG < this.f1239f.length; iG++) {
            if ((this.f1240g[iG] & 1) != 0) {
                return iG;
            }
        }
        return -1;
    }
}
