package E;

import G.InterfaceC0838m;
import p001a0.AbstractC1629b0;

/* JADX INFO: renamed from: E.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0759n implements InterfaceC0766v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0759n f4319a = new C0759n();

    private C0759n() {
    }

    @Override // E.InterfaceC0766v
    public long a(long j10, float f10, InterfaceC0838m interfaceC0838m, int i10) {
        C0750e c0750eA = G.f3835a.a(interfaceC0838m, 0);
        if (K0.h.h(f10, K0.h.j(0)) <= 0 || c0750eA.m()) {
            interfaceC0838m.B(-1272525098);
            interfaceC0838m.V();
            return j10;
        }
        interfaceC0838m.B(-1272525241);
        long jE = AbstractC1629b0.e(AbstractC0767w.b(j10, f10, interfaceC0838m, i10 & 126), j10);
        interfaceC0838m.V();
        return jE;
    }
}
