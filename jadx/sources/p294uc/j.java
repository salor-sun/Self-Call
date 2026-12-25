package p294uc;

import Ma.D;
import Ma.q;
import Ma.r;
import Qa.e;
import Qa.i;
import Ra.b;
import Sa.h;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p026bb.n;
import p040cb.a;

/* JADX INFO: loaded from: classes2.dex */
final class j extends k implements Iterator, e, a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f44112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object f44113r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Iterator f44114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private e f44115t;

    private final Throwable n() {
        int i10 = this.f44112q;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f44112q);
    }

    private final Object p() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // Qa.e
    public void H(Object obj) {
        r.b(obj);
        this.f44112q = 4;
    }

    @Override // Qa.e
    public i a() {
        return Qa.j.f13810q;
    }

    @Override // p294uc.k
    public Object d(Object obj, e eVar) {
        this.f44113r = obj;
        this.f44112q = 3;
        this.f44115t = eVar;
        Object objE = b.e();
        if (objE == b.e()) {
            h.c(eVar);
        }
        return objE == b.e() ? objE : D.f10906a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.f44112q;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw n();
                }
                Iterator it = this.f44114s;
                n.d(it);
                if (it.hasNext()) {
                    this.f44112q = 2;
                    return true;
                }
                this.f44114s = null;
            }
            this.f44112q = 5;
            e eVar = this.f44115t;
            n.d(eVar);
            this.f44115t = null;
            eVar.H(q.b(D.f10906a));
        }
    }

    @Override // p294uc.k
    public Object i(Iterator it, e eVar) {
        if (!it.hasNext()) {
            return D.f10906a;
        }
        this.f44114s = it;
        this.f44112q = 2;
        this.f44115t = eVar;
        Object objE = b.e();
        if (objE == b.e()) {
            h.c(eVar);
        }
        return objE == b.e() ? objE : D.f10906a;
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i10 = this.f44112q;
        if (i10 == 0 || i10 == 1) {
            return p();
        }
        if (i10 == 2) {
            this.f44112q = 1;
            Iterator it = this.f44114s;
            n.d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw n();
        }
        this.f44112q = 0;
        Object obj = this.f44113r;
        this.f44113r = null;
        return obj;
    }

    public final void q(e eVar) {
        this.f44115t = eVar;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
