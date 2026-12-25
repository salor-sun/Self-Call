package p025ba;

import java.util.Iterator;
import p026bb.n;
import p040cb.a;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Iterator, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e f27308q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f27309r;

    public k(e eVar) {
        n.g(eVar, "typedArray");
        this.f27308q = eVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f27309r < this.f27308q.getLength();
    }

    @Override // java.util.Iterator
    public Object next() {
        e eVar = this.f27308q;
        int i10 = this.f27309r;
        this.f27309r = i10 + 1;
        return eVar.get(i10);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
