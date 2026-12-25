package p294uc;

import java.util.Iterator;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements i, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f44082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44083b;

    public static final class a implements Iterator, p040cb.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f44084q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f44085r;

        a(b bVar) {
            this.f44084q = bVar.f44082a.iterator();
            this.f44085r = bVar.f44083b;
        }

        private final void a() {
            while (this.f44085r > 0 && this.f44084q.hasNext()) {
                this.f44084q.next();
                this.f44085r--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f44084q.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            a();
            return this.f44084q.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(i iVar, int i10) {
        n.g(iVar, "sequence");
        this.f44082a = iVar;
        this.f44083b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // p294uc.c
    public i a(int i10) {
        int i11 = this.f44083b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f44082a, i11);
    }

    @Override // p294uc.i
    public Iterator iterator() {
        return new a(this);
    }
}
