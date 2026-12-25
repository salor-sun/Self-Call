package Cc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p336xc.AbstractC3130a0;
import p336xc.AbstractC3144h0;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;
import p336xc.S;
import p336xc.S0;

/* JADX INFO: renamed from: Cc.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0710h extends AbstractC3130a0 implements Sa.e, Qa.e {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2623x = AtomicReferenceFieldUpdater.newUpdater(C0710h.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p336xc.J f2624t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Qa.e f2625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f2626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Object f2627w;

    public C0710h(p336xc.J j10, Qa.e eVar) {
        super(-1);
        this.f2624t = j10;
        this.f2625u = eVar;
        this.f2626v = AbstractC0711i.f2628a;
        this.f2627w = K.g(a());
    }

    private final C3157o m() {
        Object obj = f2623x.get(this);
        if (obj instanceof C3157o) {
            return (C3157o) obj;
        }
        return null;
    }

    @Override // Qa.e
    public void H(Object obj) {
        Object objB = p336xc.D.b(obj);
        if (this.f2624t.W0(a())) {
            this.f2626v = objB;
            this.f45338s = 0;
            this.f2624t.V0(a(), this);
            return;
        }
        AbstractC3144h0 abstractC3144h0B = S0.f45317a.b();
        if (abstractC3144h0B.g1()) {
            this.f2626v = objB;
            this.f45338s = 0;
            abstractC3144h0B.c1(this);
            return;
        }
        abstractC3144h0B.e1(true);
        try {
            Qa.i iVarA = a();
            Object objI = K.i(iVarA, this.f2627w);
            try {
                this.f2625u.H(obj);
                Ma.D d10 = Ma.D.f10906a;
                K.f(iVarA, objI);
                while (abstractC3144h0B.j1()) {
                }
            } catch (Throwable th) {
                K.f(iVarA, objI);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                i(th2);
            } finally {
                abstractC3144h0B.Z0(true);
            }
        }
    }

    @Override // Qa.e
    public Qa.i a() {
        return this.f2625u.a();
    }

    @Override // Sa.e
    public Sa.e f() {
        Qa.e eVar = this.f2625u;
        if (eVar instanceof Sa.e) {
            return (Sa.e) eVar;
        }
        return null;
    }

    @Override // p336xc.AbstractC3130a0
    public Object j() {
        Object obj = this.f2626v;
        this.f2626v = AbstractC0711i.f2628a;
        return obj;
    }

    public final void k() {
        while (f2623x.get(this) == AbstractC0711i.f2629b) {
        }
    }

    public final C3157o l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2623x;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f2623x.set(this, AbstractC0711i.f2629b);
                return null;
            }
            if (obj instanceof C3157o) {
                if (androidx.concurrent.futures.b.a(f2623x, this, obj, AbstractC0711i.f2629b)) {
                    return (C3157o) obj;
                }
            } else if (obj != AbstractC0711i.f2629b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean p() {
        return f2623x.get(this) != null;
    }

    public final boolean q(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2623x;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            D d10 = AbstractC0711i.f2629b;
            if (p026bb.n.c(obj, d10)) {
                if (androidx.concurrent.futures.b.a(f2623x, this, d10, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f2623x, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void r() {
        k();
        C3157o c3157oM = m();
        if (c3157oM != null) {
            c3157oM.r();
        }
    }

    public final Throwable s(InterfaceC3153m interfaceC3153m) {
        D d10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2623x;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            d10 = AbstractC0711i.f2629b;
            if (obj != d10) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f2623x, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f2623x, this, d10, interfaceC3153m));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f2624t + ", " + S.c(this.f2625u) + ']';
    }

    @Override // p336xc.AbstractC3130a0
    public Qa.e e() {
        return this;
    }
}
