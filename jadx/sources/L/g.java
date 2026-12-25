package L;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import p026bb.J;

/* JADX INFO: loaded from: classes.dex */
public class g extends e implements Iterator, p040cb.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final f f8429t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Object f8430u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f8431v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f8432w;

    public g(f fVar, u[] uVarArr) {
        super(fVar.m(), uVarArr);
        this.f8429t = fVar;
        this.f8432w = fVar.i();
    }

    private final void o() {
        if (this.f8429t.i() != this.f8432w) {
            throw new ConcurrentModificationException();
        }
    }

    private final void p() {
        if (!this.f8431v) {
            throw new IllegalStateException();
        }
    }

    private final void q(int i10, t tVar, Object obj, int i11) {
        int i12 = i11 * 5;
        if (i12 > 30) {
            i()[i11].r(tVar.p(), tVar.p().length, 0);
            while (!p026bb.n.c(i()[i11].a(), obj)) {
                i()[i11].o();
            }
            n(i11);
            return;
        }
        int iF = 1 << x.f(i10, i12);
        if (tVar.q(iF)) {
            i()[i11].r(tVar.p(), tVar.m() * 2, tVar.n(iF));
            n(i11);
        } else {
            int iO = tVar.O(iF);
            t tVarN = tVar.N(iO);
            i()[i11].r(tVar.p(), tVar.m() * 2, iO);
            q(i10, tVarN, obj, i11 + 1);
        }
    }

    @Override // L.e, java.util.Iterator
    public Object next() {
        o();
        this.f8430u = b();
        this.f8431v = true;
        return super.next();
    }

    public final void r(Object obj, Object obj2) {
        if (this.f8429t.containsKey(obj)) {
            if (hasNext()) {
                Object objB = b();
                this.f8429t.put(obj, obj2);
                q(objB != null ? objB.hashCode() : 0, this.f8429t.m(), objB, 0);
            } else {
                this.f8429t.put(obj, obj2);
            }
            this.f8432w = this.f8429t.i();
        }
    }

    @Override // L.e, java.util.Iterator
    public void remove() {
        p();
        if (hasNext()) {
            Object objB = b();
            J.c(this.f8429t).remove(this.f8430u);
            q(objB != null ? objB.hashCode() : 0, this.f8429t.m(), objB, 0);
        } else {
            J.c(this.f8429t).remove(this.f8430u);
        }
        this.f8430u = null;
        this.f8431v = false;
        this.f8432w = this.f8429t.i();
    }
}
