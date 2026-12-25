package com.google.android.gms.internal.play_billing;

import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class P extends S {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final transient int f31552t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final transient int f31553u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ S f31554v;

    P(S s10, int i10, int i11) {
        Objects.requireNonNull(s10);
        this.f31554v = s10;
        this.f31552t = i10;
        this.f31553u = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int b() {
        return this.f31554v.f() + this.f31552t + this.f31553u;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final int f() {
        return this.f31554v.f() + this.f31552t;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        B.a(i10, this.f31553u, "index");
        return this.f31554v.get(i10 + this.f31552t);
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final boolean n() {
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.N
    final Object[] o() {
        return this.f31554v.o();
    }

    @Override // com.google.android.gms.internal.play_billing.S
    /* JADX INFO: renamed from: p */
    public final S subList(int i10, int i11) {
        B.d(i10, i11, this.f31553u);
        int i12 = this.f31552t;
        return this.f31554v.subList(i10 + i12, i11 + i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31553u;
    }

    @Override // com.google.android.gms.internal.play_billing.S, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i10, int i11) {
        return subList(i10, i11);
    }
}
