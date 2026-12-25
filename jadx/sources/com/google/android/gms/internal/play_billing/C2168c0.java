package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2168c0 extends S {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final /* synthetic */ C2174d0 f31667t;

    C2168c0(C2174d0 c2174d0) {
        Objects.requireNonNull(c2174d0);
        this.f31667t = c2174d0;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i10) {
        C2174d0 c2174d0 = this.f31667t;
        B.a(i10, c2174d0.f31670u, "index");
        int i11 = i10 + i10;
        Object obj = c2174d0.f31669t[i11];
        Objects.requireNonNull(obj);
        Object obj2 = c2174d0.f31669t[i11 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.N
    public final boolean n() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31667t.f31670u;
    }
}
