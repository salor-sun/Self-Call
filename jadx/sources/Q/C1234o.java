package Q;

import Na.AbstractC1193n;

/* JADX INFO: renamed from: Q.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1234o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f13239b = r.b(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f13240c = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f13241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f13242e;

    public C1234o() {
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        this.f13241d = iArr;
    }

    private final int b() {
        int length = this.f13241d.length;
        if (this.f13242e >= length) {
            int i10 = length * 2;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                iArr[i11] = i12;
                i11 = i12;
            }
            AbstractC1193n.o(this.f13241d, iArr, 0, 0, 0, 14, null);
            this.f13241d = iArr;
        }
        int i13 = this.f13242e;
        this.f13242e = this.f13241d[i13];
        return i13;
    }

    private final void c(int i10) {
        int length = this.f13239b.length;
        if (i10 <= length) {
            return;
        }
        int i11 = length * 2;
        long[] jArrB = r.b(i11);
        int[] iArr = new int[i11];
        AbstractC1193n.p(this.f13239b, jArrB, 0, 0, 0, 12, null);
        AbstractC1193n.o(this.f13240c, iArr, 0, 0, 0, 14, null);
        this.f13239b = jArrB;
        this.f13240c = iArr;
    }

    private final void d(int i10) {
        this.f13241d[i10] = this.f13242e;
        this.f13242e = i10;
    }

    private final void g(int i10) {
        long[] jArr = this.f13239b;
        int i11 = this.f13238a >> 1;
        while (i10 < i11) {
            int i12 = (i10 + 1) << 1;
            int i13 = i12 - 1;
            if (i12 >= this.f13238a || p026bb.n.i(jArr[i12], jArr[i13]) >= 0) {
                if (p026bb.n.i(jArr[i13], jArr[i10]) >= 0) {
                    return;
                }
                i(i13, i10);
                i10 = i13;
            } else {
                if (p026bb.n.i(jArr[i12], jArr[i10]) >= 0) {
                    return;
                }
                i(i12, i10);
                i10 = i12;
            }
        }
    }

    private final void h(int i10) {
        long[] jArr = this.f13239b;
        long j10 = jArr[i10];
        while (i10 > 0) {
            int i11 = ((i10 + 1) >> 1) - 1;
            if (p026bb.n.i(jArr[i11], j10) <= 0) {
                return;
            }
            i(i11, i10);
            i10 = i11;
        }
    }

    private final void i(int i10, int i11) {
        long[] jArr = this.f13239b;
        int[] iArr = this.f13240c;
        int[] iArr2 = this.f13241d;
        long j10 = jArr[i10];
        jArr[i10] = jArr[i11];
        jArr[i11] = j10;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        iArr[i10] = i13;
        iArr[i11] = i12;
        iArr2[i13] = i10;
        iArr2[i12] = i11;
    }

    public final int a(long j10) {
        c(this.f13238a + 1);
        int i10 = this.f13238a;
        this.f13238a = i10 + 1;
        int iB = b();
        this.f13239b[i10] = j10;
        this.f13240c[i10] = iB;
        this.f13241d[iB] = i10;
        h(i10);
        return iB;
    }

    public final long e(long j10) {
        return this.f13238a > 0 ? this.f13239b[0] : j10;
    }

    public final void f(int i10) {
        int i11 = this.f13241d[i10];
        i(i11, this.f13238a - 1);
        this.f13238a--;
        h(i11);
        g(i11);
        d(i10);
    }
}
