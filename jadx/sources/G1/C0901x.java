package G1;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: G1.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0901x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long[] f6236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6237e;

    public C0901x() {
        this(16);
    }

    private void c() {
        long[] jArr = this.f6236d;
        int length = jArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        long[] jArr2 = new long[length];
        int length2 = jArr.length;
        int i10 = this.f6233a;
        int i11 = length2 - i10;
        System.arraycopy(jArr, i10, jArr2, 0, i11);
        System.arraycopy(this.f6236d, 0, jArr2, i11, i10);
        this.f6233a = 0;
        this.f6234b = this.f6235c - 1;
        this.f6236d = jArr2;
        this.f6237e = jArr2.length - 1;
    }

    public void a(long j10) {
        if (this.f6235c == this.f6236d.length) {
            c();
        }
        int i10 = (this.f6234b + 1) & this.f6237e;
        this.f6234b = i10;
        this.f6236d[i10] = j10;
        this.f6235c++;
    }

    public void b() {
        this.f6233a = 0;
        this.f6234b = -1;
        this.f6235c = 0;
    }

    public long d() {
        if (this.f6235c != 0) {
            return this.f6236d[this.f6233a];
        }
        throw new NoSuchElementException();
    }

    public boolean e() {
        return this.f6235c == 0;
    }

    public long f() {
        int i10 = this.f6235c;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = this.f6236d;
        int i11 = this.f6233a;
        long j10 = jArr[i11];
        this.f6233a = this.f6237e & (i11 + 1);
        this.f6235c = i10 - 1;
        return j10;
    }

    public C0901x(int i10) {
        AbstractC0879a.a(i10 >= 0 && i10 <= 1073741824);
        i10 = i10 == 0 ? 1 : i10;
        i10 = Integer.bitCount(i10) != 1 ? Integer.highestOneBit(i10 - 1) << 1 : i10;
        this.f6233a = 0;
        this.f6234b = -1;
        this.f6235c = 0;
        long[] jArr = new long[i10];
        this.f6236d = jArr;
        this.f6237e = jArr.length - 1;
    }
}
