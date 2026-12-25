package p336xc;

import Ma.q;
import Ma.r;

/* JADX INFO: loaded from: classes2.dex */
final class M0 extends B0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final C3157o f45308u;

    public M0(C3157o c3157o) {
        this.f45308u = c3157o;
    }

    @Override // p336xc.B0
    public boolean w() {
        return false;
    }

    @Override // p336xc.B0
    public void x(Throwable th) {
        Object objH0 = v().h0();
        if (objH0 instanceof B) {
            C3157o c3157o = this.f45308u;
            q.a aVar = q.f10928r;
            c3157o.H(q.b(r.a(((B) objH0).f45272a)));
        } else {
            C3157o c3157o2 = this.f45308u;
            q.a aVar2 = q.f10928r;
            c3157o2.H(q.b(D0.h(objH0)));
        }
    }
}
