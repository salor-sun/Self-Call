package G;

import java.util.Iterator;

/* JADX INFO: renamed from: G.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0818f0 implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A1 f5818q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f5819r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5820s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f5821t;

    public C0818f0(A1 a10, int i10, int i11) {
        this.f5818q = a10;
        this.f5819r = i11;
        this.f5820s = i10;
        this.f5821t = a10.F();
        if (a10.G()) {
            C1.u();
        }
    }

    private final void b() {
        if (this.f5818q.F() != this.f5821t) {
            C1.u();
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public S.k next() {
        b();
        int i10 = this.f5820s;
        this.f5820s = C1.o(this.f5818q.y(), i10) + i10;
        return new B1(this.f5818q, i10, this.f5821t);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f5820s < this.f5819r;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
