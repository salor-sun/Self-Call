package p167lb;

import kotlin.Lazy;
import p012ab.a;

/* JADX INFO: loaded from: classes2.dex */
class T0 implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final U0 f38978q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f38979r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Lazy f38980s;

    public T0(U0 u10, int i10, Lazy lazy) {
        this.f38978q = u10;
        this.f38979r = i10;
        this.f38980s = lazy;
    }

    @Override // p012ab.a
    public Object invoke() {
        return U0.w(this.f38978q, this.f38979r, this.f38980s);
    }
}
