package K;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object[] f8054s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final m f8055t;

    public i(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        super(i10, i11);
        this.f8054s = objArr2;
        int iD = n.d(i11);
        this.f8055t = new m(objArr, p111hb.g.i(i10, iD), iD, i12);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        a();
        if (this.f8055t.hasNext()) {
            m(d() + 1);
            return this.f8055t.next();
        }
        Object[] objArr = this.f8054s;
        int iD = d();
        m(iD + 1);
        return objArr[iD - this.f8055t.i()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        b();
        if (d() <= this.f8055t.i()) {
            m(d() - 1);
            return this.f8055t.previous();
        }
        Object[] objArr = this.f8054s;
        m(d() - 1);
        return objArr[d() - this.f8055t.i()];
    }
}
