package G1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f6122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f6123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6125d;

    public L() {
        this(10);
    }

    private void b(long j10, Object obj) {
        int i10 = this.f6124c;
        int i11 = this.f6125d;
        Object[] objArr = this.f6123b;
        int length = (i10 + i11) % objArr.length;
        this.f6122a[length] = j10;
        objArr[length] = obj;
        this.f6125d = i11 + 1;
    }

    private void d(long j10) {
        int i10 = this.f6125d;
        if (i10 > 0) {
            if (j10 <= this.f6122a[((this.f6124c + i10) - 1) % this.f6123b.length]) {
                c();
            }
        }
    }

    private void e() {
        int length = this.f6123b.length;
        if (this.f6125d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        Object[] objArrF = f(i10);
        int i11 = this.f6124c;
        int i12 = length - i11;
        System.arraycopy(this.f6122a, i11, jArr, 0, i12);
        System.arraycopy(this.f6123b, this.f6124c, objArrF, 0, i12);
        int i13 = this.f6124c;
        if (i13 > 0) {
            System.arraycopy(this.f6122a, 0, jArr, i12, i13);
            System.arraycopy(this.f6123b, 0, objArrF, i12, this.f6124c);
        }
        this.f6122a = jArr;
        this.f6123b = objArrF;
        this.f6124c = 0;
    }

    private static Object[] f(int i10) {
        return new Object[i10];
    }

    private Object h(long j10, boolean z10) {
        Object objK = null;
        long j11 = Long.MAX_VALUE;
        while (this.f6125d > 0) {
            long j12 = j10 - this.f6122a[this.f6124c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            objK = k();
            j11 = j12;
        }
        return objK;
    }

    private Object k() {
        AbstractC0879a.g(this.f6125d > 0);
        Object[] objArr = this.f6123b;
        int i10 = this.f6124c;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f6124c = (i10 + 1) % objArr.length;
        this.f6125d--;
        return obj;
    }

    public synchronized void a(long j10, Object obj) {
        d(j10);
        e();
        b(j10, obj);
    }

    public synchronized void c() {
        this.f6124c = 0;
        this.f6125d = 0;
        Arrays.fill(this.f6123b, (Object) null);
    }

    public synchronized Object g(long j10) {
        return h(j10, false);
    }

    public synchronized Object i() {
        return this.f6125d == 0 ? null : k();
    }

    public synchronized Object j(long j10) {
        return h(j10, true);
    }

    public synchronized int l() {
        return this.f6125d;
    }

    public L(int i10) {
        this.f6122a = new long[i10];
        this.f6123b = f(i10);
    }
}
