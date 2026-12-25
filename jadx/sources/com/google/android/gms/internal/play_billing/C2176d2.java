package com.google.android.gms.internal.play_billing;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2176d2 extends AbstractC2254s1 implements RandomAccess, InterfaceC2194g2 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f31671t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final C2176d2 f31672u;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f31673r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f31674s;

    static {
        int[] iArr = new int[0];
        f31671t = iArr;
        f31672u = new C2176d2(iArr, 0, false);
    }

    private C2176d2(int[] iArr, int i10, boolean z10) {
        super(z10);
        this.f31673r = iArr;
        this.f31674s = i10;
    }

    public static C2176d2 j() {
        return f31672u;
    }

    private static int o(int i10) {
        return Math.max(((i10 * 3) / 2) + 1, 10);
    }

    private final String p(int i10) {
        return "Index:" + i10 + ", Size:" + this.f31674s;
    }

    private final void q(int i10) {
        if (i10 < 0 || i10 >= this.f31674s) {
            throw new IndexOutOfBoundsException(p(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i10, Object obj) {
        int i11;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i10 < 0 || i10 > (i11 = this.f31674s)) {
            throw new IndexOutOfBoundsException(p(i10));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f31673r;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[o(length)];
            System.arraycopy(this.f31673r, 0, iArr2, 0, i10);
            System.arraycopy(this.f31673r, i10, iArr2, i12, this.f31674s - i10);
            this.f31673r = iArr2;
        }
        this.f31673r[i10] = iIntValue;
        this.f31674s++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2254s1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        a();
        collection.getClass();
        if (!(collection instanceof C2176d2)) {
            return super.addAll(collection);
        }
        C2176d2 c2176d2 = (C2176d2) collection;
        int i10 = c2176d2.f31674s;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31674s;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f31673r;
        if (i12 > iArr.length) {
            this.f31673r = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2176d2.f31673r, 0, this.f31673r, this.f31674s, c2176d2.f31674s);
        this.f31674s = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2194g2
    public final void c(int i10) {
        a();
        int i11 = this.f31674s;
        int length = this.f31673r.length;
        if (i11 == length) {
            int[] iArr = new int[o(length)];
            System.arraycopy(this.f31673r, 0, iArr, 0, this.f31674s);
            this.f31673r = iArr;
        }
        int[] iArr2 = this.f31673r;
        int i12 = this.f31674s;
        this.f31674s = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2254s1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2176d2)) {
            return super.equals(obj);
        }
        C2176d2 c2176d2 = (C2176d2) obj;
        if (this.f31674s != c2176d2.f31674s) {
            return false;
        }
        int[] iArr = c2176d2.f31673r;
        for (int i10 = 0; i10 < this.f31674s; i10++) {
            if (this.f31673r[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i10) {
        q(i10);
        return this.f31673r[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        q(i10);
        return Integer.valueOf(this.f31673r[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f31674s; i11++) {
            i10 = (i10 * 31) + this.f31673r[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i10 = this.f31674s;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31673r[i11] == iIntValue) {
                return i11;
            }
        }
        return -1;
    }

    final void n(int i10) {
        int length = this.f31673r.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f31673r = new int[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = o(length);
        }
        this.f31673r = Arrays.copyOf(this.f31673r, length);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC2254s1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        a();
        q(i10);
        int[] iArr = this.f31673r;
        int i11 = iArr[i10];
        int i12 = this.f31674s;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f31674s--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i10, int i11) {
        a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f31673r;
        System.arraycopy(iArr, i11, iArr, i10, this.f31674s - i11);
        this.f31674s -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        q(i10);
        int[] iArr = this.f31673r;
        int i11 = iArr[i10];
        iArr[i10] = iIntValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31674s;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2200h2
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final InterfaceC2194g2 i(int i10) {
        if (i10 >= this.f31674s) {
            return new C2176d2(i10 == 0 ? f31671t : Arrays.copyOf(this.f31673r, i10), this.f31674s, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        c(((Integer) obj).intValue());
        return true;
    }
}
