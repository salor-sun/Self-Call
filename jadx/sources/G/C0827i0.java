package G;

import java.util.Arrays;

/* JADX INFO: renamed from: G.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0827i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f5837a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5838b;

    private final int[] i() {
        int[] iArr = this.f5837a;
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
        p026bb.n.f(iArrCopyOf, "copyOf(...)");
        this.f5837a = iArrCopyOf;
        return iArrCopyOf;
    }

    public final void a() {
        this.f5838b = 0;
    }

    public final int b(int i10) {
        int[] iArr = this.f5837a;
        int iMin = Math.min(iArr.length, this.f5838b);
        for (int i11 = 0; i11 < iMin; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public final int c() {
        return this.f5837a[this.f5838b - 1];
    }

    public final int d(int i10) {
        return this.f5837a[i10];
    }

    public final int e() {
        return this.f5837a[this.f5838b - 2];
    }

    public final int f(int i10) {
        int i11 = this.f5838b - 1;
        return i11 >= 0 ? this.f5837a[i11] : i10;
    }

    public final int g() {
        int[] iArr = this.f5837a;
        int i10 = this.f5838b - 1;
        this.f5838b = i10;
        return iArr[i10];
    }

    public final void h(int i10) {
        int[] iArrI = this.f5837a;
        if (this.f5838b >= iArrI.length) {
            iArrI = i();
        }
        int i11 = this.f5838b;
        this.f5838b = i11 + 1;
        iArrI[i11] = i10;
    }
}
