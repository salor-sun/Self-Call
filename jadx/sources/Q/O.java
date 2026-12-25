package Q;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class O implements ListIterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final F f13168q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f13169r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f13170s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f13171t;

    public O(F f10, int i10) {
        this.f13168q = f10;
        this.f13169r = i10 - 1;
        this.f13171t = G.h(f10);
    }

    private final void a() {
        if (G.h(this.f13168q) != this.f13171t) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        a();
        this.f13168q.add(this.f13169r + 1, obj);
        this.f13170s = -1;
        this.f13169r++;
        this.f13171t = G.h(this.f13168q);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f13169r < this.f13168q.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f13169r >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        a();
        int i10 = this.f13169r + 1;
        this.f13170s = i10;
        G.m(i10, this.f13168q.size());
        Object obj = this.f13168q.get(i10);
        this.f13169r = i10;
        return obj;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f13169r + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        a();
        G.m(this.f13169r, this.f13168q.size());
        int i10 = this.f13169r;
        this.f13170s = i10;
        Object obj = this.f13168q.get(i10);
        this.f13169r--;
        return obj;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f13169r;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        a();
        this.f13168q.remove(this.f13170s);
        this.f13169r--;
        this.f13170s = -1;
        this.f13171t = G.h(this.f13168q);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        a();
        int i10 = this.f13170s;
        if (i10 < 0) {
            G.i();
            throw new Ma.g();
        }
        this.f13168q.set(i10, obj);
        this.f13171t = G.h(this.f13168q);
    }
}
