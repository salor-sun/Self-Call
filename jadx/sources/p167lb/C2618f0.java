package p167lb;

import p012ab.a;

/* JADX INFO: renamed from: lb.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
class C2618f0 implements a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final C2624i0 f39052q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f39053r;

    public C2618f0(C2624i0 c2624i0, String str) {
        this.f39052q = c2624i0;
        this.f39053r = str;
    }

    @Override // p012ab.a
    public Object invoke() {
        return C2624i0.s0(this.f39052q, this.f39053r);
    }
}
