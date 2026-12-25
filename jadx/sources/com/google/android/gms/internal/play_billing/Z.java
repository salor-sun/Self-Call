package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class Z extends AbstractC2214k0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f31651q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f31652r;

    Z(Object obj) {
        this.f31651q = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f31652r;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f31652r) {
            throw new NoSuchElementException();
        }
        this.f31652r = true;
        return this.f31651q;
    }
}
