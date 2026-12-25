package Cc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Cc.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0704b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2618a = AtomicReferenceFieldUpdater.newUpdater(AbstractC0704b.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2619b = AtomicReferenceFieldUpdater.newUpdater(AbstractC0704b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC0704b(AbstractC0704b abstractC0704b) {
        this._prev$volatile = abstractC0704b;
    }

    private final AbstractC0704b d() {
        AbstractC0704b abstractC0704bH = h();
        while (abstractC0704bH != null && abstractC0704bH.k()) {
            abstractC0704bH = (AbstractC0704b) f2619b.get(abstractC0704bH);
        }
        return abstractC0704bH;
    }

    private final AbstractC0704b e() {
        AbstractC0704b abstractC0704bF;
        AbstractC0704b abstractC0704bF2 = f();
        p026bb.n.d(abstractC0704bF2);
        while (abstractC0704bF2.k() && (abstractC0704bF = abstractC0704bF2.f()) != null) {
            abstractC0704bF2 = abstractC0704bF;
        }
        return abstractC0704bF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return f2618a.get(this);
    }

    public final void c() {
        f2619b.set(this, null);
    }

    public final AbstractC0704b f() {
        Object objG = g();
        if (objG == AbstractC0703a.f2617a) {
            return null;
        }
        return (AbstractC0704b) objG;
    }

    public final AbstractC0704b h() {
        return (AbstractC0704b) f2619b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return androidx.concurrent.futures.b.a(f2618a, this, null, AbstractC0703a.f2617a);
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            AbstractC0704b abstractC0704bD = d();
            AbstractC0704b abstractC0704bE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2619b;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC0704bE);
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, abstractC0704bE, obj, ((AbstractC0704b) obj) == null ? null : abstractC0704bD));
            if (abstractC0704bD != null) {
                f2618a.set(abstractC0704bD, abstractC0704bE);
            }
            if (!abstractC0704bE.k() || abstractC0704bE.l()) {
                if (abstractC0704bD == null || !abstractC0704bD.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(AbstractC0704b abstractC0704b) {
        return androidx.concurrent.futures.b.a(f2618a, this, null, abstractC0704b);
    }
}
