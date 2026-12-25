package p026bb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p040cb.a;

/* JADX INFO: renamed from: bb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1944b implements Iterator, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object[] f27338q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f27339r;

    public C1944b(Object[] objArr) {
        n.g(objArr, "array");
        this.f27338q = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27339r < this.f27338q.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f27338q;
            int i10 = this.f27339r;
            this.f27339r = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f27339r--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
