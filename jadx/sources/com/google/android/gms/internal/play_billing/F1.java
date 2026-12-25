package com.google.android.gms.internal.play_billing;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F1 implements Iterable, Serializable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final F1 f31501r = new D1(AbstractC2206i2.f31698a);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31502q = 0;

    static {
        int i10 = AbstractC2259t1.f31796a;
    }

    F1() {
    }

    static int q(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static F1 r(byte[] bArr, int i10, int i11) {
        try {
            q(i10, i10 + i11, bArr.length);
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return new D1(bArr2);
        } catch (C2226m2 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    static /* bridge */ /* synthetic */ boolean s(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13 = i10 + i12;
        q(i10, i13, bArr.length);
        q(i11, i12 + i11, bArr2.length);
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    abstract byte a(int i10);

    protected abstract int b(int i10, int i11, int i12);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof F1)) {
            return false;
        }
        F1 f10 = (F1) obj;
        int iF = f();
        if (iF != f10.f()) {
            return false;
        }
        if (iF == 0) {
            return true;
        }
        int i10 = this.f31502q;
        int i11 = f10.f31502q;
        if (i10 == 0 || i11 == 0 || i10 == i11) {
            return p(f10);
        }
        return false;
    }

    public abstract int f();

    public final int hashCode() {
        int iB = this.f31502q;
        if (iB == 0) {
            int iF = f();
            iB = b(iF, 0, iF);
            if (iB == 0) {
                iB = 1;
            }
            this.f31502q = iB;
        }
        return iB;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C2279x1(this);
    }

    public abstract F1 j(int i10, int i11);

    protected abstract void n(byte[] bArr, int i10, int i11, int i12);

    abstract void o(AbstractC2274w1 abstractC2274w1);

    protected abstract boolean p(F1 f10);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(f()), f() <= 50 ? X2.a(x()) : X2.a(j(0, 47).x()).concat("..."));
    }

    public final byte[] x() {
        int iF = f();
        if (iF == 0) {
            return AbstractC2206i2.f31698a;
        }
        byte[] bArr = new byte[iF];
        n(bArr, 0, 0, iF);
        return bArr;
    }
}
