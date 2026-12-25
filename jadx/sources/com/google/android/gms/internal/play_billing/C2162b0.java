package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2162b0 extends S {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final S f31664v = new C2162b0(new Object[0], 0);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final transient Object[] f31665t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final transient int f31666u;

    C2162b0(Object[] objArr, int i10) {
        this.f31665t = objArr;
        this.f31666u = i10;
    }

    @Override // com.google.android.gms.internal.play_billing.S, com.google.android.gms.internal.play_billing.N
    final int a(Object[] objArr, int i10) {
        Object[] objArr2 = this.f31665t;
        int i11 = this.f31666u;
        System.arraycopy(objArr2, 0, objArr, 0, i11);
        return i11;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int b() {
        return this.f31666u;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int f() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        B.a(i10, this.f31666u, "index");
        Object obj = this.f31665t[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final boolean n() {
        return false;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final Object[] o() {
        return this.f31665t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31666u;
    }
}
