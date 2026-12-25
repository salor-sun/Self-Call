package p198o0;

import p170m0.t;

/* JADX INFO: loaded from: classes.dex */
final class s0 implements o0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t f40341q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final S f40342r;

    public s0(t tVar, S s10) {
        this.f40341q = tVar;
        this.f40342r = s10;
    }

    public final S a() {
        return this.f40342r;
    }

    public final t b() {
        return this.f40341q;
    }

    public final void c(t tVar) {
        this.f40341q = tVar;
    }

    @Override // p198o0.o0
    public boolean y0() {
        return this.f40342r.v().a();
    }
}
