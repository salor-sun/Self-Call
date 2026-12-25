package E;

import G.InterfaceC0838m;
import p001a0.AbstractC1629b0;

/* JADX INFO: renamed from: E.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0747b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0747b f4210a = new C0747b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f4211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f4212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p337y.D f4213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f4214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f4215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f4216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f4217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f4218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f4219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final p337y.D f4220k;

    static {
        float fJ = K0.h.j(16);
        f4211b = fJ;
        float f10 = 8;
        float fJ2 = K0.h.j(f10);
        f4212c = fJ2;
        p337y.D d10 = androidx.compose.foundation.layout.h.d(fJ, fJ2, fJ, fJ2);
        f4213d = d10;
        f4214e = K0.h.j(64);
        f4215f = K0.h.j(36);
        f4216g = K0.h.j(18);
        f4217h = K0.h.j(f10);
        f4218i = K0.h.j(1);
        float fJ3 = K0.h.j(f10);
        f4219j = fJ3;
        f4220k = androidx.compose.foundation.layout.h.d(fJ3, d10.c(), fJ3, d10.a());
    }

    private C0747b() {
    }

    public final InterfaceC0746a a(long j10, long j11, long j12, long j13, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        long jE;
        interfaceC0838m.B(2063544006);
        long jH = (i11 & 1) != 0 ? G.f3835a.a(interfaceC0838m, 0).h() : j10;
        long jB = (i11 & 2) != 0 ? AbstractC0751f.b(jH, interfaceC0838m, i10 & 14) : j11;
        if ((i11 & 4) != 0) {
            G g10 = G.f3835a;
            jE = AbstractC1629b0.e(p001a0.Z.k(g10.a(interfaceC0838m, 0).g(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), g10.a(interfaceC0838m, 0).l());
        } else {
            jE = j12;
        }
        C0757l c0757l = new C0757l(jH, jB, jE, (i11 & 8) != 0 ? p001a0.Z.k(G.f3835a.a(interfaceC0838m, 0).g(), C0754i.f4295a.b(interfaceC0838m, 0), 0.0f, 0.0f, 0.0f, 14, null) : j13, null);
        interfaceC0838m.V();
        return c0757l;
    }

    public final InterfaceC0748c b(float f10, float f11, float f12, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        interfaceC0838m.B(399129690);
        if ((i11 & 1) != 0) {
            f10 = K0.h.j(2);
        }
        if ((i11 & 2) != 0) {
            f11 = K0.h.j(8);
        }
        if ((i11 & 4) != 0) {
            f12 = K0.h.j(0);
        }
        K0.h hVarF = K0.h.f(f10);
        K0.h hVarF2 = K0.h.f(f11);
        K0.h hVarF3 = K0.h.f(f12);
        interfaceC0838m.B(-3686095);
        boolean zW = interfaceC0838m.W(hVarF) | interfaceC0838m.W(hVarF2) | interfaceC0838m.W(hVarF3);
        Object objC = interfaceC0838m.C();
        if (zW || objC == InterfaceC0838m.f5942a.a()) {
            objC = new C0758m(f10, f11, f12, null);
            interfaceC0838m.u(objC);
        }
        interfaceC0838m.V();
        C0758m c0758m = (C0758m) objC;
        interfaceC0838m.V();
        return c0758m;
    }

    public final p337y.D c() {
        return f4213d;
    }

    public final float d() {
        return f4215f;
    }

    public final float e() {
        return f4214e;
    }

    public final p337y.D f() {
        return f4220k;
    }

    public final InterfaceC0746a g(long j10, long j11, long j12, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        interfaceC0838m.B(1409303640);
        long jD = (i11 & 1) != 0 ? p001a0.Z.f19739b.d() : j10;
        C0757l c0757l = new C0757l(jD, (i11 & 2) != 0 ? G.f3835a.a(interfaceC0838m, 0).h() : j11, jD, (i11 & 4) != 0 ? p001a0.Z.k(G.f3835a.a(interfaceC0838m, 0).g(), C0754i.f4295a.b(interfaceC0838m, 0), 0.0f, 0.0f, 0.0f, 14, null) : j12, null);
        interfaceC0838m.V();
        return c0757l;
    }
}
