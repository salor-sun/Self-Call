package G;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class Y1 implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A1 f5765q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f5766r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0824h0 f5767s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Z1 f5768t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f5769u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f5770v;

    public Y1(A1 a10, int i10, AbstractC0824h0 abstractC0824h0, Z1 z10) {
        this.f5765q = a10;
        this.f5766r = i10;
        this.f5767s = abstractC0824h0;
        this.f5768t = z10;
        this.f5769u = a10.F();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public S.k next() {
        Object obj;
        ArrayList arrayListE = this.f5767s.e();
        if (arrayListE != null) {
            int i10 = this.f5770v;
            this.f5770v = i10 + 1;
            obj = arrayListE.get(i10);
        } else {
            obj = null;
        }
        if (obj instanceof C0805b) {
            return new B1(this.f5765q, ((C0805b) obj).a(), this.f5769u);
        }
        if (obj instanceof AbstractC0824h0) {
            return new a2(this.f5765q, this.f5766r, (AbstractC0824h0) obj, new C0846o1(this.f5768t, this.f5770v - 1));
        }
        AbstractC0867w.u("Unexpected group information structure");
        throw new Ma.g();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList arrayListE = this.f5767s.e();
        return arrayListE != null && this.f5770v < arrayListE.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
