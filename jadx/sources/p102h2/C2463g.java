package p102h2;

import G1.Y;
import java.util.Arrays;

/* JADX INFO: renamed from: h2.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2463g implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f36980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f36981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f36982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f36983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f36984f;

    public C2463g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f36980b = iArr;
        this.f36981c = jArr;
        this.f36982d = jArr2;
        this.f36983e = jArr3;
        int length = iArr.length;
        this.f36979a = length;
        if (length > 0) {
            this.f36984f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f36984f = 0L;
        }
    }

    public int a(long j10) {
        return Y.k(this.f36983e, j10, true, true);
    }

    @Override // p102h2.J
    public J.a f(long j10) {
        int iA = a(j10);
        K k10 = new K(this.f36983e[iA], this.f36981c[iA]);
        if (k10.f36870a >= j10 || iA == this.f36979a - 1) {
            return new J.a(k10);
        }
        int i10 = iA + 1;
        return new J.a(k10, new K(this.f36983e[i10], this.f36981c[i10]));
    }

    @Override // p102h2.J
    public boolean j() {
        return true;
    }

    @Override // p102h2.J
    public long m() {
        return this.f36984f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f36979a + ", sizes=" + Arrays.toString(this.f36980b) + ", offsets=" + Arrays.toString(this.f36981c) + ", timeUs=" + Arrays.toString(this.f36983e) + ", durationsUs=" + Arrays.toString(this.f36982d) + ")";
    }
}
