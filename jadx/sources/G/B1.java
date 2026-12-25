package G;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class B1 implements S.k, Iterable, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A1 f5627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f5628r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f5629s;

    public B1(A1 a10, int i10, int i11) {
        this.f5627q = a10;
        this.f5628r = i10;
        this.f5629s = i11;
    }

    private final void a() {
        if (this.f5627q.F() != this.f5629s) {
            C1.u();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a();
        this.f5627q.O(this.f5628r);
        A1 a10 = this.f5627q;
        int i10 = this.f5628r;
        return new C0818f0(a10, i10 + 1, i10 + C1.o(a10.y(), this.f5628r));
    }
}
