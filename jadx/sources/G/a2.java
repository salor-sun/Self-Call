package G;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class a2 implements S.k, Iterable, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final A1 f5789q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f5790r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AbstractC0824h0 f5791s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Z1 f5792t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f5793u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Iterable f5794v = this;

    public a2(A1 a10, int i10, AbstractC0824h0 abstractC0824h0, Z1 z10) {
        this.f5789q = a10;
        this.f5790r = i10;
        this.f5791s = abstractC0824h0;
        this.f5792t = z10;
        this.f5793u = Integer.valueOf(abstractC0824h0.f());
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new Y1(this.f5789q, this.f5790r, this.f5791s, this.f5792t);
    }
}
