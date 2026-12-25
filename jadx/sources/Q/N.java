package Q;

import Na.AbstractC1193n;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f13166b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private O.x[] f13167c = new O.x[16];

    private final int b(Object obj, int i10) {
        int i11 = this.f13165a - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            int i14 = this.f13166b[i13];
            if (i14 < i10) {
                i12 = i13 + 1;
            } else {
                if (i14 <= i10) {
                    O.x xVar = this.f13167c[i13];
                    return obj == (xVar != null ? xVar.get() : null) ? i13 : c(i13, obj, i10);
                }
                i11 = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    private final int c(int i10, Object obj, int i11) {
        int i12 = i10 - 1;
        while (true) {
            if (-1 >= i12 || this.f13166b[i12] != i11) {
                break;
            }
            O.x xVar = this.f13167c[i12];
            if ((xVar != null ? xVar.get() : null) == obj) {
                return i12;
            }
            i12--;
        }
        int i13 = i10 + 1;
        int i14 = this.f13165a;
        while (i13 < i14) {
            if (this.f13166b[i13] != i11) {
                return -(i13 + 1);
            }
            O.x xVar2 = this.f13167c[i13];
            if ((xVar2 != null ? xVar2.get() : null) == obj) {
                return i13;
            }
            i13++;
        }
        i13 = this.f13165a;
        return -(i13 + 1);
    }

    public final boolean a(Object obj) {
        int iB;
        int i10 = this.f13165a;
        int iA = O.r.a(obj);
        if (i10 > 0) {
            iB = b(obj, iA);
            if (iB >= 0) {
                return false;
            }
        } else {
            iB = -1;
        }
        int i11 = -(iB + 1);
        O.x[] xVarArr = this.f13167c;
        int length = xVarArr.length;
        if (i10 == length) {
            int i12 = length * 2;
            O.x[] xVarArr2 = new O.x[i12];
            int[] iArr = new int[i12];
            int i13 = i11 + 1;
            System.arraycopy(xVarArr, i11, xVarArr2, i13, i10 - i11);
            System.arraycopy(this.f13167c, 0, xVarArr2, 0, i11);
            AbstractC1193n.j(this.f13166b, iArr, i13, i11, i10);
            AbstractC1193n.o(this.f13166b, iArr, 0, 0, i11, 6, null);
            this.f13167c = xVarArr2;
            this.f13166b = iArr;
        } else {
            int i14 = i11 + 1;
            System.arraycopy(xVarArr, i11, xVarArr, i14, i10 - i11);
            int[] iArr2 = this.f13166b;
            AbstractC1193n.j(iArr2, iArr2, i14, i11, i10);
        }
        this.f13167c[i11] = new O.x(obj);
        this.f13166b[i11] = iA;
        this.f13165a++;
        return true;
    }

    public final int[] d() {
        return this.f13166b;
    }

    public final int e() {
        return this.f13165a;
    }

    public final O.x[] f() {
        return this.f13167c;
    }

    public final void g(int i10) {
        this.f13165a = i10;
    }
}
