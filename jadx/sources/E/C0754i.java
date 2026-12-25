package E;

import G.InterfaceC0838m;
import p001a0.AbstractC1629b0;

/* JADX INFO: renamed from: E.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0754i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0754i f4295a = new C0754i();

    private C0754i() {
    }

    private final float a(float f10, float f11, InterfaceC0838m interfaceC0838m, int i10) {
        interfaceC0838m.B(-1499253717);
        long jU = ((p001a0.Z) interfaceC0838m.R(AbstractC0756k.a())).u();
        if (!G.f3835a.a(interfaceC0838m, 0).m() ? AbstractC1629b0.f(jU) >= 0.5d : AbstractC1629b0.f(jU) <= 0.5d) {
            f10 = f11;
        }
        interfaceC0838m.V();
        return f10;
    }

    public final float b(InterfaceC0838m interfaceC0838m, int i10) {
        interfaceC0838m.B(-651892877);
        float fA = a(0.38f, 0.38f, interfaceC0838m, ((i10 << 6) & 896) | 54);
        interfaceC0838m.V();
        return fA;
    }

    public final float c(InterfaceC0838m interfaceC0838m, int i10) {
        interfaceC0838m.B(-1305244065);
        float fA = a(1.0f, 0.87f, interfaceC0838m, ((i10 << 6) & 896) | 54);
        interfaceC0838m.V();
        return fA;
    }
}
