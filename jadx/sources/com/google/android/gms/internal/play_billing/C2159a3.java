package com.google.android.gms.internal.play_billing;

import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2159a3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final C2159a3 f31658f = new C2159a3(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f31659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f31660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f31661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31662d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f31663e;

    private C2159a3(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f31659a = i10;
        this.f31660b = iArr;
        this.f31661c = objArr;
        this.f31663e = z10;
    }

    public static C2159a3 c() {
        return f31658f;
    }

    static C2159a3 e(C2159a3 c2159a3, C2159a3 c2159a4) {
        int i10 = c2159a3.f31659a + c2159a4.f31659a;
        int[] iArrCopyOf = Arrays.copyOf(c2159a3.f31660b, i10);
        System.arraycopy(c2159a4.f31660b, 0, iArrCopyOf, c2159a3.f31659a, c2159a4.f31659a);
        Object[] objArrCopyOf = Arrays.copyOf(c2159a3.f31661c, i10);
        System.arraycopy(c2159a4.f31661c, 0, objArrCopyOf, c2159a3.f31659a, c2159a4.f31659a);
        return new C2159a3(i10, iArrCopyOf, objArrCopyOf, true);
    }

    static C2159a3 f() {
        return new C2159a3(0, new int[8], new Object[8], true);
    }

    private final void l(int i10) {
        int[] iArr = this.f31660b;
        if (i10 > iArr.length) {
            int i11 = this.f31659a;
            int i12 = i11 + (i11 / 2);
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f31660b = Arrays.copyOf(iArr, i10);
            this.f31661c = Arrays.copyOf(this.f31661c, i10);
        }
    }

    public final int a() {
        int iW;
        int iX;
        int iW2;
        int i10 = this.f31662d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f31659a; i12++) {
            int i13 = this.f31660b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f31661c[i12]).getClass();
                    iW2 = N1.w(i14 << 3) + 8;
                } else if (i15 == 2) {
                    int i16 = i14 << 3;
                    F1 f10 = (F1) this.f31661c[i12];
                    int iW3 = N1.w(i16);
                    int iF = f10.f();
                    iW2 = iW3 + N1.w(iF) + iF;
                } else if (i15 == 3) {
                    int iW4 = N1.w(i14 << 3);
                    iW = iW4 + iW4;
                    iX = ((C2159a3) this.f31661c[i12]).a();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(new C2221l2("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f31661c[i12]).getClass();
                    iW2 = N1.w(i14 << 3) + 4;
                }
                i11 += iW2;
            } else {
                int i17 = i14 << 3;
                long jLongValue = ((Long) this.f31661c[i12]).longValue();
                iW = N1.w(i17);
                iX = N1.x(jLongValue);
            }
            iW2 = iW + iX;
            i11 += iW2;
        }
        this.f31662d = i11;
        return i11;
    }

    public final int b() {
        int i10 = this.f31662d;
        if (i10 != -1) {
            return i10;
        }
        int iW = 0;
        for (int i11 = 0; i11 < this.f31659a; i11++) {
            int i12 = this.f31660b[i11] >>> 3;
            F1 f10 = (F1) this.f31661c[i11];
            int iW2 = N1.w(8);
            int iW3 = N1.w(16) + N1.w(i12);
            int iW4 = N1.w(24);
            int iF = f10.f();
            iW += iW2 + iW2 + iW3 + iW4 + N1.w(iF) + iF;
        }
        this.f31662d = iW;
        return iW;
    }

    final C2159a3 d(C2159a3 c2159a3) {
        if (c2159a3.equals(f31658f)) {
            return this;
        }
        g();
        int i10 = this.f31659a + c2159a3.f31659a;
        l(i10);
        System.arraycopy(c2159a3.f31660b, 0, this.f31660b, this.f31659a, c2159a3.f31659a);
        System.arraycopy(c2159a3.f31661c, 0, this.f31661c, this.f31659a, c2159a3.f31659a);
        this.f31659a = i10;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2159a3)) {
            return false;
        }
        C2159a3 c2159a3 = (C2159a3) obj;
        int i10 = this.f31659a;
        if (i10 == c2159a3.f31659a) {
            int[] iArr = this.f31660b;
            int[] iArr2 = c2159a3.f31660b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f31661c;
            Object[] objArr2 = c2159a3.f31661c;
            int i12 = this.f31659a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    final void g() {
        if (!this.f31663e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        if (this.f31663e) {
            this.f31663e = false;
        }
    }

    public final int hashCode() {
        int i10 = this.f31659a;
        int i11 = i10 + 527;
        int[] iArr = this.f31660b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = ((i11 * 31) + i12) * 31;
        Object[] objArr = this.f31661c;
        int i15 = this.f31659a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    final void i(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.f31659a; i11++) {
            C2.b(sb2, i10, String.valueOf(this.f31660b[i11] >>> 3), this.f31661c[i11]);
        }
    }

    final void j(int i10, Object obj) {
        g();
        l(this.f31659a + 1);
        int[] iArr = this.f31660b;
        int i11 = this.f31659a;
        iArr[i11] = i10;
        this.f31661c[i11] = obj;
        this.f31659a = i11 + 1;
    }

    public final void k(InterfaceC2251r3 interfaceC2251r3) {
        if (this.f31659a != 0) {
            for (int i10 = 0; i10 < this.f31659a; i10++) {
                int i11 = this.f31660b[i10];
                Object obj = this.f31661c[i10];
                int i12 = i11 >>> 3;
                int i13 = i11 & 7;
                if (i13 == 0) {
                    interfaceC2251r3.e(i12, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    interfaceC2251r3.J(i12, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    interfaceC2251r3.k(i12, (F1) obj);
                } else if (i13 == 3) {
                    interfaceC2251r3.m(i12);
                    ((C2159a3) obj).k(interfaceC2251r3);
                    interfaceC2251r3.c(i12);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(new C2221l2("Protocol message tag had invalid wire type."));
                    }
                    interfaceC2251r3.x(i12, ((Integer) obj).intValue());
                }
            }
        }
    }
}
