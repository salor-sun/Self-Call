package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2198h0 extends X {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Object[] f31691x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final C2198h0 f31692y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final transient Object[] f31693s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final transient int f31694t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final transient Object[] f31695u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient int f31696v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int f31697w;

    static {
        Object[] objArr = new Object[0];
        f31691x = objArr;
        f31692y = new C2198h0(objArr, 0, objArr, 0, 0);
    }

    C2198h0(Object[] objArr, int i10, Object[] objArr2, int i11, int i12) {
        this.f31693s = objArr;
        this.f31694t = i10;
        this.f31695u = objArr2;
        this.f31696v = i11;
        this.f31697w = i12;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int a(Object[] objArr, int i10) {
        Object[] objArr2 = this.f31693s;
        int i11 = this.f31697w;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int b() {
        return this.f31697w;
    }

    @Override // com.google.android.gms.internal.play_billing.N, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f31695u;
            if (objArr.length != 0) {
                int iA = K.a(obj.hashCode());
                while (true) {
                    int i10 = iA & this.f31696v;
                    Object obj2 = objArr[i10];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iA = i10 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int f() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.X, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f31694t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final Object[] o() {
        return this.f31693s;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final S q() {
        return S.q(this.f31693s, this.f31697w);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f31697w;
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final boolean x() {
        return true;
    }
}
