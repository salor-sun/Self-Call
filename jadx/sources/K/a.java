package K;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f8036q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f8037r;

    public a(int i10, int i11) {
        this.f8036q = i10;
        this.f8037r = i11;
    }

    public final void a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
    }

    public final int d() {
        return this.f8036q;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f8036q < this.f8037r;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f8036q > 0;
    }

    public final int i() {
        return this.f8037r;
    }

    public final void m(int i10) {
        this.f8036q = i10;
    }

    public final void n(int i10) {
        this.f8037r = i10;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f8036q;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f8036q - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
