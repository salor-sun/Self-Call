package p317w7;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class v extends m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f44973q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f44974r;

    protected v(int i10, int i11) {
        s.c(i11, i10, "index");
        this.f44973q = i10;
        this.f44974r = i11;
    }

    protected abstract Object a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f44974r < this.f44973q;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f44974r > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f44974r;
        this.f44974r = i10 + 1;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f44974r;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i10 = this.f44974r - 1;
        this.f44974r = i10;
        return a(i10);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f44974r - 1;
    }
}
