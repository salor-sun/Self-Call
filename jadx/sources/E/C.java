package E;

import G.InterfaceC0838m;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f3798a = new C();

    private C() {
    }

    public final D a(float f10, float f11, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        interfaceC0838m.B(795786825);
        if ((i11 & 1) != 0) {
            f10 = K0.h.j(6);
        }
        if ((i11 & 2) != 0) {
            f11 = K0.h.j(12);
        }
        K0.h hVarF = K0.h.f(f10);
        K0.h hVarF2 = K0.h.f(f11);
        interfaceC0838m.B(-3686552);
        boolean zW = interfaceC0838m.W(hVarF) | interfaceC0838m.W(hVarF2);
        Object objC = interfaceC0838m.C();
        if (zW || objC == InterfaceC0838m.f5942a.a()) {
            objC = new C0760o(f10, f11, null);
            interfaceC0838m.u(objC);
        }
        interfaceC0838m.V();
        C0760o c0760o = (C0760o) objC;
        interfaceC0838m.V();
        return c0760o;
    }
}
