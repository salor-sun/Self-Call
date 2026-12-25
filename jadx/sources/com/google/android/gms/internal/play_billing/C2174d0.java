package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2174d0 extends X {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final transient V f31668s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final transient Object[] f31669t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final transient int f31670u;

    C2174d0(V v10, Object[] objArr, int i10, int i11) {
        this.f31668s = v10;
        this.f31669t = objArr;
        this.f31670u = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int a(Object[] objArr, int i10) {
        return j().a(objArr, 0);
    }

    @Override // com.google.android.gms.internal.play_billing.N, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.f31668s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return j().listIterator(0);
    }

    @Override // com.google.android.gms.internal.play_billing.X
    final S q() {
        return new C2168c0(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f31670u;
    }
}
