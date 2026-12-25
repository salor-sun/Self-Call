package K;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object[] f8039s;

    public d(Object[] objArr, int i10, int i11) {
        super(i10, i11);
        this.f8039s = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f8039s;
        int iD = d();
        m(iD + 1);
        return objArr[iD];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f8039s;
        m(d() - 1);
        return objArr[d()];
    }
}
