package p336xc;

import Cc.AbstractC0714l;
import Na.C1192m;

/* JADX INFO: renamed from: xc.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3144h0 extends J {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f45359s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f45360t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C1192m f45361u;

    public static /* synthetic */ void a1(AbstractC3144h0 abstractC3144h0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC3144h0.Z0(z10);
    }

    private final long b1(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void f1(AbstractC3144h0 abstractC3144h0, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        abstractC3144h0.e1(z10);
    }

    @Override // p336xc.J
    public final J X0(int i10, String str) {
        AbstractC0714l.a(i10);
        return AbstractC0714l.b(this, str);
    }

    public final void Z0(boolean z10) {
        long jB1 = this.f45359s - b1(z10);
        this.f45359s = jB1;
        if (jB1 <= 0 && this.f45360t) {
            shutdown();
        }
    }

    public final void c1(AbstractC3130a0 abstractC3130a0) {
        C1192m c1192m = this.f45361u;
        if (c1192m == null) {
            c1192m = new C1192m();
            this.f45361u = c1192m;
        }
        c1192m.addLast(abstractC3130a0);
    }

    protected long d1() {
        C1192m c1192m = this.f45361u;
        return (c1192m == null || c1192m.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public final void e1(boolean z10) {
        this.f45359s += b1(z10);
        if (z10) {
            return;
        }
        this.f45360t = true;
    }

    public final boolean g1() {
        return this.f45359s >= b1(true);
    }

    public final boolean h1() {
        C1192m c1192m = this.f45361u;
        if (c1192m != null) {
            return c1192m.isEmpty();
        }
        return true;
    }

    public abstract long i1();

    public final boolean j1() {
        AbstractC3130a0 abstractC3130a0;
        C1192m c1192m = this.f45361u;
        if (c1192m == null || (abstractC3130a0 = (AbstractC3130a0) c1192m.C()) == null) {
            return false;
        }
        abstractC3130a0.run();
        return true;
    }

    public boolean k1() {
        return false;
    }

    public abstract void shutdown();
}
