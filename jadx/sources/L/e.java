package L;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u[] f8420q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f8421r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f8422s = true;

    public e(t tVar, u[] uVarArr) {
        this.f8420q = uVarArr;
        uVarArr[0].q(tVar.p(), tVar.m() * 2);
        this.f8421r = 0;
        d();
    }

    private final void a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void d() {
        if (this.f8420q[this.f8421r].m()) {
            return;
        }
        for (int i10 = this.f8421r; -1 < i10; i10--) {
            int iM = m(i10);
            if (iM == -1 && this.f8420q[i10].n()) {
                this.f8420q[i10].p();
                iM = m(i10);
            }
            if (iM != -1) {
                this.f8421r = iM;
                return;
            }
            if (i10 > 0) {
                this.f8420q[i10 - 1].p();
            }
            this.f8420q[i10].q(t.f8440e.a().p(), 0);
        }
        this.f8422s = false;
    }

    private final int m(int i10) {
        if (this.f8420q[i10].m()) {
            return i10;
        }
        if (!this.f8420q[i10].n()) {
            return -1;
        }
        t tVarB = this.f8420q[i10].b();
        if (i10 == 6) {
            this.f8420q[i10 + 1].q(tVarB.p(), tVarB.p().length);
        } else {
            this.f8420q[i10 + 1].q(tVarB.p(), tVarB.m() * 2);
        }
        return m(i10 + 1);
    }

    protected final Object b() {
        a();
        return this.f8420q[this.f8421r].a();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f8422s;
    }

    protected final u[] i() {
        return this.f8420q;
    }

    protected final void n(int i10) {
        this.f8421r = i10;
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        Object next = this.f8420q[this.f8421r].next();
        d();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
