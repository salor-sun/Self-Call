package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2209j0 extends X {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final transient Object f31699s;

    C2209j0(Object obj) {
        obj.getClass();
        this.f31699s = obj;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int a(Object[] objArr, int i10) {
        objArr[0] = this.f31699s;
        return 1;
    }

    @Override // com.google.android.gms.internal.play_billing.N, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f31699s.equals(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.X, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f31699s.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new Z(this.f31699s);
    }

    @Override // com.google.android.gms.internal.play_billing.X, com.google.android.gms.internal.play_billing.N
    public final S j() {
        return S.x(this.f31699s);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.f31699s.toString() + "]";
    }
}
