package p046d2;

import G1.AbstractC0879a;
import G1.Y;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f34111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f34112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f34113d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f34114e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f34115f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a[] f34116g;

    public g(boolean z10, int i10) {
        this(z10, i10, 0);
    }

    @Override // p046d2.b
    public synchronized a a() {
        a aVar;
        try {
            this.f34114e++;
            int i10 = this.f34115f;
            if (i10 > 0) {
                a[] aVarArr = this.f34116g;
                int i11 = i10 - 1;
                this.f34115f = i11;
                aVar = (a) AbstractC0879a.e(aVarArr[i11]);
                this.f34116g[this.f34115f] = null;
            } else {
                aVar = new a(new byte[this.f34111b], 0);
                int i12 = this.f34114e;
                a[] aVarArr2 = this.f34116g;
                if (i12 > aVarArr2.length) {
                    this.f34116g = (a[]) Arrays.copyOf(aVarArr2, aVarArr2.length * 2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar;
    }

    @Override // p046d2.b
    public synchronized void b(b.a aVar) {
        while (aVar != null) {
            try {
                a[] aVarArr = this.f34116g;
                int i10 = this.f34115f;
                this.f34115f = i10 + 1;
                aVarArr[i10] = aVar.a();
                this.f34114e--;
                aVar = aVar.next();
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyAll();
    }

    @Override // p046d2.b
    public synchronized void c(a aVar) {
        a[] aVarArr = this.f34116g;
        int i10 = this.f34115f;
        this.f34115f = i10 + 1;
        aVarArr[i10] = aVar;
        this.f34114e--;
        notifyAll();
    }

    @Override // p046d2.b
    public synchronized void d() {
        try {
            int i10 = 0;
            int iMax = Math.max(0, Y.n(this.f34113d, this.f34111b) - this.f34114e);
            int i11 = this.f34115f;
            if (iMax >= i11) {
                return;
            }
            if (this.f34112c != null) {
                int i12 = i11 - 1;
                while (i10 <= i12) {
                    a aVar = (a) AbstractC0879a.e(this.f34116g[i10]);
                    if (aVar.f34099a == this.f34112c) {
                        i10++;
                    } else {
                        a aVar2 = (a) AbstractC0879a.e(this.f34116g[i12]);
                        if (aVar2.f34099a != this.f34112c) {
                            i12--;
                        } else {
                            a[] aVarArr = this.f34116g;
                            aVarArr[i10] = aVar2;
                            aVarArr[i12] = aVar;
                            i12--;
                            i10++;
                        }
                    }
                }
                iMax = Math.max(iMax, i10);
                if (iMax >= this.f34115f) {
                    return;
                }
            }
            Arrays.fill(this.f34116g, iMax, this.f34115f, (Object) null);
            this.f34115f = iMax;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p046d2.b
    public int e() {
        return this.f34111b;
    }

    public synchronized int f() {
        return this.f34114e * this.f34111b;
    }

    public synchronized void g() {
        if (this.f34110a) {
            h(0);
        }
    }

    public synchronized void h(int i10) {
        boolean z10 = i10 < this.f34113d;
        this.f34113d = i10;
        if (z10) {
            d();
        }
    }

    public g(boolean z10, int i10, int i11) {
        AbstractC0879a.a(i10 > 0);
        AbstractC0879a.a(i11 >= 0);
        this.f34110a = z10;
        this.f34111b = i10;
        this.f34115f = i11;
        this.f34116g = new a[i11 + 100];
        if (i11 <= 0) {
            this.f34112c = null;
            return;
        }
        this.f34112c = new byte[i11 * i10];
        for (int i12 = 0; i12 < i11; i12++) {
            this.f34116g[i12] = new a(this.f34112c, i12 * i10);
        }
    }
}
