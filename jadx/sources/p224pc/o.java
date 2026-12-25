package p224pc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f41556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f41557r;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f41558q = true;

        a() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f41558q;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f41558q) {
                throw new NoSuchElementException();
            }
            this.f41558q = false;
            return o.this.o();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Object obj, int i10) {
        super(null);
        n.g(obj, "value");
        this.f41556q = obj;
        this.f41557r = i10;
    }

    @Override // p224pc.c
    public int a() {
        return 1;
    }

    @Override // p224pc.c
    public void b(int i10, Object obj) {
        n.g(obj, "value");
        throw new IllegalStateException();
    }

    @Override // p224pc.c
    public Object get(int i10) {
        if (i10 == this.f41557r) {
            return this.f41556q;
        }
        return null;
    }

    @Override // p224pc.c, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    public final int n() {
        return this.f41557r;
    }

    public final Object o() {
        return this.f41556q;
    }
}
