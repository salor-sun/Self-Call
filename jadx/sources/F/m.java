package F;

import G.InterfaceC0838m;
import G.Q1;
import G.c2;
import p001a0.Z;
import p253s.AbstractC2975y;
import p253s.InterfaceC2960i;
import p253s.U;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final U f4922a = new U(15, 0, AbstractC2975y.d(), 2, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2960i c(p309w.h hVar) {
        return hVar instanceof p309w.b ? new U(45, 0, AbstractC2975y.d(), 2, null) : f4922a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2960i d(p309w.h hVar) {
        return hVar instanceof p309w.b ? new U(150, 0, AbstractC2975y.d(), 2, null) : f4922a;
    }

    public static final p281u.m e(boolean z10, float f10, long j10, InterfaceC0838m interfaceC0838m, int i10, int i11) {
        interfaceC0838m.B(-1508283871);
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            f10 = K0.h.f8075r.a();
        }
        if ((i11 & 4) != 0) {
            j10 = Z.f19739b.e();
        }
        c2 c2VarI = Q1.i(Z.g(j10), interfaceC0838m, (i10 >> 6) & 14);
        Boolean boolValueOf = Boolean.valueOf(z10);
        K0.h hVarF = K0.h.f(f10);
        interfaceC0838m.B(-3686552);
        boolean zW = interfaceC0838m.W(boolValueOf) | interfaceC0838m.W(hVarF);
        Object objC = interfaceC0838m.C();
        if (zW || objC == InterfaceC0838m.f5942a.a()) {
            objC = new d(z10, f10, c2VarI, null);
            interfaceC0838m.u(objC);
        }
        interfaceC0838m.V();
        d dVar = (d) objC;
        interfaceC0838m.V();
        return dVar;
    }
}
