package p225q;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p040cb.a;
import p239r.d;

/* JADX INFO: renamed from: q.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2864i implements Iterator, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f41755q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f41756r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f41757s;

    public AbstractC2864i(int i10) {
        this.f41755q = i10;
    }

    protected abstract Object a(int i10);

    protected abstract void b(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f41756r < this.f41755q;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a(this.f41756r);
        this.f41756r++;
        this.f41757s = true;
        return objA;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f41757s) {
            d.b("Call next() before removing an element.");
        }
        int i10 = this.f41756r - 1;
        this.f41756r = i10;
        b(i10);
        this.f41755q--;
        this.f41757s = false;
    }
}
