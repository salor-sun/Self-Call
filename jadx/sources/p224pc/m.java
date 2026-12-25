package p224pc;

import Yb.e;
import java.util.List;
import p026bb.n;
import p251rb.InterfaceC2951z;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
final class m implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f41554a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f41555b = "should not have varargs or parameters with default values";

    private m() {
    }

    @Override // p224pc.f
    public String a(InterfaceC2951z interfaceC2951z) {
        return f.a.a(this, interfaceC2951z);
    }

    @Override // p224pc.f
    public String b() {
        return f41555b;
    }

    @Override // p224pc.f
    public boolean c(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "functionDescriptor");
        List<t0> listK = interfaceC2951z.k();
        n.f(listK, "getValueParameters(...)");
        if (listK != null && listK.isEmpty()) {
            return true;
        }
        for (t0 t0Var : listK) {
            n.d(t0Var);
            if (e.f(t0Var) || t0Var.y0() != null) {
                return false;
            }
        }
        return true;
    }
}
