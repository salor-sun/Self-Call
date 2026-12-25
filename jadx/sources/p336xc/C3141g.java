package p336xc;

import Qa.i;
import java.util.concurrent.locks.LockSupport;
import p026bb.n;

/* JADX INFO: renamed from: xc.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3141g extends AbstractC3129a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Thread f45355t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final AbstractC3144h0 f45356u;

    public C3141g(i iVar, Thread thread, AbstractC3144h0 abstractC3144h0) {
        super(iVar, true, true);
        this.f45355t = thread;
        this.f45356u = abstractC3144h0;
    }

    public final Object b1() throws Throwable {
        AbstractC3133c.a();
        try {
            AbstractC3144h0 abstractC3144h0 = this.f45356u;
            if (abstractC3144h0 != null) {
                AbstractC3144h0.f1(abstractC3144h0, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    AbstractC3144h0 abstractC3144h1 = this.f45356u;
                    long jI1 = abstractC3144h1 != null ? abstractC3144h1.i1() : Long.MAX_VALUE;
                    if (o()) {
                        AbstractC3144h0 abstractC3144h2 = this.f45356u;
                        if (abstractC3144h2 != null) {
                            AbstractC3144h0.a1(abstractC3144h2, false, 1, null);
                        }
                        AbstractC3133c.a();
                        Object objH = D0.h(h0());
                        B b10 = objH instanceof B ? (B) objH : null;
                        if (b10 == null) {
                            return objH;
                        }
                        throw b10.f45272a;
                    }
                    AbstractC3133c.a();
                    LockSupport.parkNanos(this, jI1);
                } catch (Throwable th) {
                    AbstractC3144h0 abstractC3144h3 = this.f45356u;
                    if (abstractC3144h3 != null) {
                        AbstractC3144h0.a1(abstractC3144h3, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            s(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractC3133c.a();
            throw th2;
        }
    }

    @Override // p336xc.C0
    protected boolean o0() {
        return true;
    }

    @Override // p336xc.C0
    protected void p(Object obj) {
        if (n.c(Thread.currentThread(), this.f45355t)) {
            return;
        }
        Thread thread = this.f45355t;
        AbstractC3133c.a();
        LockSupport.unpark(thread);
    }
}
