package Cc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p336xc.S;

/* JADX INFO: renamed from: Cc.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0717o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2640q = AtomicReferenceFieldUpdater.newUpdater(C0717o.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2641r = AtomicReferenceFieldUpdater.newUpdater(C0717o.class, Object.class, "_prev$volatile");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2642s = AtomicReferenceFieldUpdater.newUpdater(C0717o.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final C0717o i() {
        C0717o c0717o;
        Object obj;
        while (true) {
            C0717o c0717o2 = (C0717o) f2641r.get(this);
            c0717o = c0717o2;
            while (true) {
                C0717o c0717o3 = null;
                while (true) {
                    obj = f2640q.get(c0717o);
                    if (obj == this) {
                        if (c0717o2 != c0717o && !androidx.concurrent.futures.b.a(f2641r, this, c0717o2, c0717o)) {
                            break;
                        }
                        break;
                    }
                    if (r()) {
                        return null;
                    }
                    if (!(obj instanceof x)) {
                        p026bb.n.e(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        c0717o3 = c0717o;
                        c0717o = (C0717o) obj;
                    } else {
                        if (c0717o3 != null) {
                            break;
                        }
                        c0717o = (C0717o) f2641r.get(c0717o);
                    }
                }
                if (!androidx.concurrent.futures.b.a(f2640q, c0717o3, c0717o, ((x) obj).f2658a)) {
                    break;
                }
                c0717o = c0717o3;
            }
        }
        return c0717o;
    }

    private final C0717o j(C0717o c0717o) {
        while (c0717o.r()) {
            c0717o = (C0717o) f2641r.get(c0717o);
        }
        return c0717o;
    }

    private final void k(C0717o c0717o) {
        C0717o c0717o2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2641r;
        do {
            c0717o2 = (C0717o) atomicReferenceFieldUpdater.get(c0717o);
            if (l() != c0717o) {
                return;
            }
        } while (!androidx.concurrent.futures.b.a(f2641r, c0717o, c0717o2, this));
        if (r()) {
            c0717o.i();
        }
    }

    private final x u() {
        x xVar = (x) f2642s.get(this);
        if (xVar != null) {
            return xVar;
        }
        x xVar2 = new x(this);
        f2642s.set(this, xVar2);
        return xVar2;
    }

    public final boolean d(C0717o c0717o, int i10) {
        C0717o c0717oN;
        do {
            c0717oN = n();
            if (c0717oN instanceof C0715m) {
                return (((C0715m) c0717oN).f2639t & i10) == 0 && c0717oN.d(c0717o, i10);
            }
        } while (!c0717oN.e(c0717o, this));
        return true;
    }

    public final boolean e(C0717o c0717o, C0717o c0717o2) {
        f2641r.set(c0717o, this);
        f2640q.set(c0717o, c0717o2);
        if (!androidx.concurrent.futures.b.a(f2640q, this, c0717o2, c0717o)) {
            return false;
        }
        c0717o.k(c0717o2);
        return true;
    }

    public final boolean g(C0717o c0717o) {
        f2641r.set(c0717o, this);
        f2640q.set(c0717o, this);
        while (l() == this) {
            if (androidx.concurrent.futures.b.a(f2640q, this, this, c0717o)) {
                c0717o.k(this);
                return true;
            }
        }
        return false;
    }

    public final void h(int i10) {
        d(new C0715m(i10), i10);
    }

    public final Object l() {
        return f2640q.get(this);
    }

    public final C0717o m() {
        C0717o c0717o;
        Object objL = l();
        x xVar = objL instanceof x ? (x) objL : null;
        if (xVar != null && (c0717o = xVar.f2658a) != null) {
            return c0717o;
        }
        p026bb.n.e(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (C0717o) objL;
    }

    public final C0717o n() {
        C0717o c0717oI = i();
        return c0717oI == null ? j((C0717o) f2641r.get(this)) : c0717oI;
    }

    public boolean r() {
        return l() instanceof x;
    }

    public boolean s() {
        return t() == null;
    }

    public final C0717o t() {
        Object objL;
        C0717o c0717o;
        do {
            objL = l();
            if (objL instanceof x) {
                return ((x) objL).f2658a;
            }
            if (objL == this) {
                return (C0717o) objL;
            }
            p026bb.n.e(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            c0717o = (C0717o) objL;
        } while (!androidx.concurrent.futures.b.a(f2640q, this, objL, c0717o.u()));
        c0717o.i();
        return null;
    }

    public String toString() {
        return new p026bb.v(this) { // from class: Cc.o.a
            @Override // p125ib.l
            public Object get() {
                return S.a(this.f27342r);
            }
        } + '@' + S.b(this);
    }
}
