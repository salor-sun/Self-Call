package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2279x1 extends AbstractC2284y1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f31834q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f31835r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final /* synthetic */ F1 f31836s;

    C2279x1(F1 f10) {
        Objects.requireNonNull(f10);
        this.f31836s = f10;
        this.f31834q = 0;
        this.f31835r = f10.f();
    }

    @Override // com.google.android.gms.internal.play_billing.A1
    public final byte c() {
        int i10 = this.f31834q;
        if (i10 >= this.f31835r) {
            throw new NoSuchElementException();
        }
        this.f31834q = i10 + 1;
        return this.f31836s.a(i10);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31834q < this.f31835r;
    }
}
