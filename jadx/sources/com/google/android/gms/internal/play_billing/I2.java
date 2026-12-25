package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
final class I2 extends AbstractC2254s1 implements RandomAccess {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object[] f31515t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final I2 f31516u;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f31517r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f31518s;

    static {
        Object[] objArr = new Object[0];
        f31515t = objArr;
        f31516u = new I2(objArr, 0, false);
    }

    private I2(Object[] objArr, int i10, boolean z10) {
        super(z10);
        this.f31517r = objArr;
        this.f31518s = i10;
    }

    public static I2 f() {
        return f31516u;
    }

    private static int n(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String o(int i10) {
        return "Index:" + i10 + ", Size:" + this.f31518s;
    }

    private final void p(int i10) {
        if (i10 < 0 || i10 >= this.f31518s) {
            throw new IndexOutOfBoundsException(o(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        a();
        if (i10 < 0 || i10 > (i11 = this.f31518s)) {
            throw new IndexOutOfBoundsException(o(i10));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f31517r;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[n(length)];
            System.arraycopy(this.f31517r, 0, objArr2, 0, i10);
            System.arraycopy(this.f31517r, i10, objArr2, i12, this.f31518s - i10);
            this.f31517r = objArr2;
        }
        this.f31517r[i10] = obj;
        this.f31518s++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2254s1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i10 = this.f31518s;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof I2)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f31517r[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        I2 i12 = (I2) obj;
        for (int i13 = 0; i13 < i10; i13++) {
            if (!this.f31517r[i13].equals(i12.f31517r[i13])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        p(i10);
        return this.f31517r[i10];
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f31518s;
        int iHashCode = 1;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode = (iHashCode * 31) + this.f31517r[i11].hashCode();
        }
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2200h2
    public final /* bridge */ /* synthetic */ InterfaceC2200h2 i(int i10) {
        if (i10 >= this.f31518s) {
            return new I2(i10 == 0 ? f31515t : Arrays.copyOf(this.f31517r, i10), this.f31518s, true);
        }
        throw new IllegalArgumentException();
    }

    final void j(int i10) {
        int length = this.f31517r.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f31517r = new Object[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = n(length);
        }
        this.f31517r = Arrays.copyOf(this.f31517r, length);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2254s1, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        a();
        p(i10);
        Object[] objArr = this.f31517r;
        Object obj = objArr[i10];
        int i11 = this.f31518s;
        if (i10 < i11 - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (i11 - i10) - 1);
        }
        this.f31518s--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        a();
        p(i10);
        Object[] objArr = this.f31517r;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31518s;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        a();
        int i10 = this.f31518s;
        int length = this.f31517r.length;
        if (i10 == length) {
            this.f31517r = Arrays.copyOf(this.f31517r, n(length));
        }
        Object[] objArr = this.f31517r;
        int i11 = this.f31518s;
        this.f31518s = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
