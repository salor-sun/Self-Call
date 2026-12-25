package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class I extends AbstractC2219l0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f31511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f31512r;

    I(int i10, int i11) {
        B.b(i11, i10, "index");
        this.f31511q = i10;
        this.f31512r = i11;
    }

    abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f31512r < this.f31511q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f31512r > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f31512r;
        this.f31512r = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f31512r;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f31512r - 1;
        this.f31512r = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f31512r - 1;
    }
}
