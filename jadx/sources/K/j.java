package K;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a implements ListIterator, p040cb.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final h f8056s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8057t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private m f8058u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8059v;

    public j(h hVar, int i10) {
        super(i10, hVar.size());
        this.f8056s = hVar;
        this.f8057t = hVar.q();
        this.f8059v = -1;
        q();
    }

    private final void o() {
        if (this.f8057t != this.f8056s.q()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void p() {
        if (this.f8059v == -1) {
            throw new IllegalStateException();
        }
    }

    private final void q() {
        Object[] objArrR = this.f8056s.r();
        if (objArrR == null) {
            this.f8058u = null;
            return;
        }
        int iD = n.d(this.f8056s.size());
        int i10 = p111hb.g.i(d(), iD);
        int iS = (this.f8056s.s() / 5) + 1;
        m mVar = this.f8058u;
        if (mVar == null) {
            this.f8058u = new m(objArrR, i10, iD, iS);
        } else {
            p026bb.n.d(mVar);
            mVar.r(objArrR, i10, iD, iS);
        }
    }

    private final void reset() {
        n(this.f8056s.size());
        this.f8057t = this.f8056s.q();
        this.f8059v = -1;
        q();
    }

    @Override // K.a, java.util.ListIterator
    public void add(Object obj) {
        o();
        this.f8056s.add(d(), obj);
        m(d() + 1);
        reset();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        o();
        a();
        this.f8059v = d();
        m mVar = this.f8058u;
        if (mVar == null) {
            Object[] objArrX = this.f8056s.x();
            int iD = d();
            m(iD + 1);
            return objArrX[iD];
        }
        if (mVar.hasNext()) {
            m(d() + 1);
            return mVar.next();
        }
        Object[] objArrX2 = this.f8056s.x();
        int iD2 = d();
        m(iD2 + 1);
        return objArrX2[iD2 - mVar.i()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        o();
        b();
        this.f8059v = d() - 1;
        m mVar = this.f8058u;
        if (mVar == null) {
            Object[] objArrX = this.f8056s.x();
            m(d() - 1);
            return objArrX[d()];
        }
        if (d() <= mVar.i()) {
            m(d() - 1);
            return mVar.previous();
        }
        Object[] objArrX2 = this.f8056s.x();
        m(d() - 1);
        return objArrX2[d() - mVar.i()];
    }

    @Override // K.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        o();
        p();
        this.f8056s.remove(this.f8059v);
        if (this.f8059v < d()) {
            m(this.f8059v);
        }
        reset();
    }

    @Override // K.a, java.util.ListIterator
    public void set(Object obj) {
        o();
        p();
        this.f8056s.set(this.f8059v, obj);
        this.f8057t = this.f8056s.q();
        q();
    }
}
