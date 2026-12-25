package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2180e0 extends X {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final transient V f31675s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final transient S f31676t;

    C2180e0(V v10, S s10) {
        this.f31675s = v10;
        this.f31676t = s10;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int a(Object[] objArr, int i10) {
        return this.f31676t.a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.N, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f31675s.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f31676t.listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.X, com.google.android.gms.internal.play_billing.N
    public final S j() {
        return this.f31676t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f31675s.size();
    }
}
