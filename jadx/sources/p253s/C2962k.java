package p253s;

import G.InterfaceC0877z0;
import G.W1;
import G.c2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: s.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2962k implements c2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final V f42699q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC0877z0 f42700r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractC2968q f42701s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f42702t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f42703u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f42704v;

    public C2962k(V v10, Object obj, AbstractC2968q abstractC2968q, long j10, long j11, boolean z10) {
        AbstractC2968q abstractC2968qE;
        this.f42699q = v10;
        this.f42700r = W1.d(obj, null, 2, null);
        this.f42701s = (abstractC2968q == null || (abstractC2968qE = r.e(abstractC2968q)) == null) ? AbstractC2963l.c(v10, obj) : abstractC2968qE;
        this.f42702t = j10;
        this.f42703u = j11;
        this.f42704v = z10;
    }

    @Override // G.c2
    public Object getValue() {
        return this.f42700r.getValue();
    }

    public final long m() {
        return this.f42703u;
    }

    public final long n() {
        return this.f42702t;
    }

    public final V o() {
        return this.f42699q;
    }

    public final Object p() {
        return this.f42699q.b().c(this.f42701s);
    }

    public final AbstractC2968q q() {
        return this.f42701s;
    }

    public final boolean r() {
        return this.f42704v;
    }

    public final void s(long j10) {
        this.f42703u = j10;
    }

    public final void t(long j10) {
        this.f42702t = j10;
    }

    public String toString() {
        return "AnimationState(value=" + getValue() + ", velocity=" + p() + ", isRunning=" + this.f42704v + ", lastFrameTimeNanos=" + this.f42702t + ", finishedTimeNanos=" + this.f42703u + ')';
    }

    public final void u(boolean z10) {
        this.f42704v = z10;
    }

    public void v(Object obj) {
        this.f42700r.setValue(obj);
    }

    public final void w(AbstractC2968q abstractC2968q) {
        this.f42701s = abstractC2968q;
    }

    public /* synthetic */ C2962k(V v10, Object obj, AbstractC2968q abstractC2968q, long j10, long j11, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(v10, obj, (i10 & 4) != 0 ? null : abstractC2968q, (i10 & 8) != 0 ? Long.MIN_VALUE : j10, (i10 & 16) != 0 ? Long.MIN_VALUE : j11, (i10 & 32) != 0 ? false : z10);
    }
}
