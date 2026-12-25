package G1;

import java.util.Arrays;

/* JADX INFO: renamed from: G1.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0900w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f6232b;

    public C0900w() {
        this(32);
    }

    public void a(long j10) {
        int i10 = this.f6231a;
        long[] jArr = this.f6232b;
        if (i10 == jArr.length) {
            this.f6232b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f6232b;
        int i11 = this.f6231a;
        this.f6231a = i11 + 1;
        jArr2[i11] = j10;
    }

    public void b(long[] jArr) {
        int length = this.f6231a + jArr.length;
        long[] jArr2 = this.f6232b;
        if (length > jArr2.length) {
            this.f6232b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f6232b, this.f6231a, jArr.length);
        this.f6231a = length;
    }

    public long c(int i10) {
        if (i10 >= 0 && i10 < this.f6231a) {
            return this.f6232b[i10];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i10 + ", size is " + this.f6231a);
    }

    public int d() {
        return this.f6231a;
    }

    public C0900w(int i10) {
        this.f6232b = new long[i10];
    }
}
