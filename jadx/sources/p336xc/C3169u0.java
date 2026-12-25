package p336xc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: xc.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C3169u0 extends B0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f45391v = AtomicIntegerFieldUpdater.newUpdater(C3169u0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Function1 f45392u;

    public C3169u0(Function1 function1) {
        this.f45392u = function1;
    }

    @Override // p336xc.B0
    public boolean w() {
        return true;
    }

    @Override // p336xc.B0
    public void x(Throwable th) {
        if (f45391v.compareAndSet(this, 0, 1)) {
            this.f45392u.c(th);
        }
    }
}
