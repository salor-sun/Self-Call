package p336xc;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: xc.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3148j0 extends AbstractC3144h0 {
    protected abstract Thread l1();

    protected void m1(long j10, AbstractC3146i0.c cVar) {
        T.f45319y.A1(j10, cVar);
    }

    protected final void n1() {
        Thread threadL1 = l1();
        if (Thread.currentThread() != threadL1) {
            AbstractC3133c.a();
            LockSupport.unpark(threadL1);
        }
    }
}
