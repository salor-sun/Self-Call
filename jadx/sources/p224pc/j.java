package p224pc;

import Yb.e;
import p026bb.n;
import p126ic.S;
import p196nc.d;
import p251rb.InterfaceC2951z;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f41548a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f41549b = "second parameter must be of type KProperty<*> or its supertype";

    private j() {
    }

    @Override // p224pc.f
    public String a(InterfaceC2951z interfaceC2951z) {
        return f.a.a(this, interfaceC2951z);
    }

    @Override // p224pc.f
    public String b() {
        return f41549b;
    }

    @Override // p224pc.f
    public boolean c(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "functionDescriptor");
        t0 t0Var = (t0) interfaceC2951z.k().get(1);
        ob.n.b bVar = p209ob.n.f40826k;
        n.d(t0Var);
        S sA = bVar.a(e.s(t0Var));
        if (sA == null) {
            return false;
        }
        S type = t0Var.getType();
        n.f(type, "getType(...)");
        return d.w(sA, d.A(type));
    }
}
