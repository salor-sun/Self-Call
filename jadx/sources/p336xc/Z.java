package p336xc;

import Cc.AbstractC0711i;
import Cc.z;
import Qa.e;
import Qa.i;
import Ra.b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class Z extends z {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f45335u = AtomicIntegerFieldUpdater.newUpdater(Z.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public Z(i iVar, e eVar) {
        super(iVar, eVar);
    }

    private final boolean d1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45335u;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f45335u.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean e1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45335u;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f45335u.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // Cc.z, p336xc.AbstractC3129a
    protected void X0(Object obj) {
        if (d1()) {
            return;
        }
        AbstractC0711i.b(b.c(this.f2659t), D.a(obj, this.f2659t));
    }

    public final Object b1() {
        if (e1()) {
            return b.e();
        }
        Object objH = D0.h(h0());
        if (objH instanceof B) {
            throw ((B) objH).f45272a;
        }
        return objH;
    }

    @Override // Cc.z, p336xc.C0
    protected void p(Object obj) {
        X0(obj);
    }
}
