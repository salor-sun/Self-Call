package p293ub;

import Qb.c;
import p026bb.n;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.N;
import p251rb.h0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H extends AbstractC3023n implements N {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c f43865u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f43866v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(p251rb.H h10, c cVar) {
        super(h10, h.f43060m.b(), cVar.g(), h0.f42540a);
        n.g(h10, "module");
        n.g(cVar, "fqName");
        this.f43865u = cVar;
        this.f43866v = "package " + cVar + " of " + h10;
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        n.g(interfaceC2941o, "visitor");
        return interfaceC2941o.d(this, obj);
    }

    @Override // p251rb.N
    public final c f() {
        return this.f43865u;
    }

    @Override // p293ub.AbstractC3023n, p251rb.InterfaceC2942p
    public h0 m() {
        h0 h0Var = h0.f42540a;
        n.f(h0Var, "NO_SOURCE");
        return h0Var;
    }

    @Override // p293ub.AbstractC3022m
    public String toString() {
        return this.f43866v;
    }

    @Override // p293ub.AbstractC3023n, p251rb.InterfaceC2939m
    public p251rb.H b() {
        InterfaceC2939m interfaceC2939mB = super.b();
        n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (p251rb.H) interfaceC2939mB;
    }
}
