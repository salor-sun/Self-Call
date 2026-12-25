package p023b8;

import java.util.NoSuchElementException;
import p009a8.l;

/* JADX INFO: renamed from: b8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1918a extends Z {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f27179q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f27180r;

    protected AbstractC1918a(int i10, int i11) {
        l.l(i11, i10);
        this.f27179q = i10;
        this.f27180r = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f27180r < this.f27179q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f27180r > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f27180r;
        this.f27180r = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f27180r;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f27180r - 1;
        this.f27180r = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f27180r - 1;
    }
}
