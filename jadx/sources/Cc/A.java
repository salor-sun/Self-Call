package Cc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p336xc.K0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A extends AbstractC0704b implements K0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f2600d = AtomicIntegerFieldUpdater.newUpdater(A.class, "cleanedAndPointers$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2601c;
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    public A(long j10, A a10, int i10) {
        super(a10);
        this.f2601c = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    @Override // Cc.AbstractC0704b
    public boolean k() {
        return f2600d.get(this) == r() && !l();
    }

    public final boolean p() {
        return f2600d.addAndGet(this, -65536) == r() && !l();
    }

    public abstract int r();

    public abstract void s(int i10, Throwable th, Qa.i iVar);

    public final void t() {
        if (f2600d.incrementAndGet(this) == r()) {
            n();
        }
    }

    public final boolean u() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f2600d;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == r() && !l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }
}
