package p224pc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i f41547q = new i();

    public static final class a implements Iterator, p040cb.a {
        a() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private i() {
        super(null);
    }

    @Override // p224pc.c
    public int a() {
        return 0;
    }

    @Override // p224pc.c, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }

    @Override // p224pc.c
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Void get(int i10) {
        return null;
    }

    @Override // p224pc.c
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void b(int i10, Void r10) {
        n.g(r10, "value");
        throw new IllegalStateException();
    }
}
