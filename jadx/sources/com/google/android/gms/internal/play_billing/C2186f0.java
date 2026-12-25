package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2186f0 extends S {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final transient Object[] f31677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final transient int f31678u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient int f31679v;

    C2186f0(Object[] objArr, int i10, int i11) {
        this.f31677t = objArr;
        this.f31678u = i10;
        this.f31679v = i11;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        B.a(i10, this.f31679v, "index");
        Object obj = this.f31677t[i10 + i10 + this.f31678u];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31679v;
    }
}
