package p336xc;

import Ma.g;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
final class T0 extends B0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f45321w = AtomicIntegerFieldUpdater.newUpdater(T0.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Thread f45322u = Thread.currentThread();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private InterfaceC3136d0 f45323v;

    private final Void B(int i10) {
        throw new IllegalStateException(("Illegal state " + i10).toString());
    }

    public final void C(InterfaceC3173w0 interfaceC3173w0) {
        int i10;
        this.f45323v = A0.m(interfaceC3173w0, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45321w;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2 || i10 == 3) {
                    return;
                }
                B(i10);
                throw new g();
            }
        } while (!f45321w.compareAndSet(this, i10, 0));
    }

    @Override // p336xc.B0
    public boolean w() {
        return true;
    }

    @Override // p336xc.B0
    public void x(Throwable th) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45321w;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return;
                }
                B(i10);
                throw new g();
            }
        } while (!f45321w.compareAndSet(this, i10, 2));
        this.f45322u.interrupt();
        f45321w.set(this, 3);
    }

    public final void z() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f45321w;
        while (true) {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        B(i10);
                        throw new g();
                    }
                }
            } else if (f45321w.compareAndSet(this, i10, 1)) {
                InterfaceC3136d0 interfaceC3136d0 = this.f45323v;
                if (interfaceC3136d0 != null) {
                    interfaceC3136d0.a();
                    return;
                }
                return;
            }
        }
    }
}
