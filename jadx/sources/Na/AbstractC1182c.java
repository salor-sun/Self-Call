package Na;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: Na.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1182c implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f11662r;

    private final boolean i() {
        this.f11661q = 3;
        a();
        return this.f11661q == 1;
    }

    protected abstract void a();

    protected final void b() {
        this.f11661q = 2;
    }

    protected final void d(Object obj) {
        this.f11662r = obj;
        this.f11661q = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f11661q;
        if (i10 == 0) {
            return i();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f11661q;
        if (i10 == 1) {
            this.f11661q = 0;
            return this.f11662r;
        }
        if (i10 == 2 || !i()) {
            throw new NoSuchElementException();
        }
        this.f11661q = 0;
        return this.f11662r;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
