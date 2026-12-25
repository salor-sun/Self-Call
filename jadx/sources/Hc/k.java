package Hc;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Mc.g f7050a;

    public k(Mc.g gVar) {
        p026bb.n.g(gVar, "delegate");
        this.f7050a = gVar;
    }

    public final Mc.g a() {
        return this.f7050a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(int i10, long j10, TimeUnit timeUnit) {
        this(new Mc.g(Lc.e.f9245i, i10, j10, timeUnit));
        p026bb.n.g(timeUnit, "timeUnit");
    }

    public k() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
