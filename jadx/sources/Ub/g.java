package Ub;

import Na.AbstractC1199u;
import java.util.Collection;
import kotlin.jvm.functions.Function2;
import p126ic.v0;
import p251rb.D;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.N;
import p251rb.h0;
import p251rb.m0;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f17489a = new g();

    private g() {
    }

    public static /* synthetic */ boolean f(g gVar, InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, boolean z10, boolean z11, boolean z12, p140jc.g gVar2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            z12 = false;
        }
        return gVar.e(interfaceC2927a, interfaceC2927a2, z10, z13, z12, gVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(boolean z10, InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, v0 v0Var, v0 v0Var2) {
        p026bb.n.g(v0Var, "c1");
        p026bb.n.g(v0Var2, "c2");
        if (p026bb.n.c(v0Var, v0Var2)) {
            return true;
        }
        InterfaceC2934h interfaceC2934hR = v0Var.r();
        InterfaceC2934h interfaceC2934hR2 = v0Var2.r();
        if ((interfaceC2934hR instanceof m0) && (interfaceC2934hR2 instanceof m0)) {
            return f17489a.n((m0) interfaceC2934hR, (m0) interfaceC2934hR2, z10, new f(interfaceC2927a, interfaceC2927a2));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        return p026bb.n.c(interfaceC2939m, interfaceC2927a) && p026bb.n.c(interfaceC2939m2, interfaceC2927a2);
    }

    private final boolean j(InterfaceC2931e interfaceC2931e, InterfaceC2931e interfaceC2931e2) {
        return p026bb.n.c(interfaceC2931e.n(), interfaceC2931e2.n());
    }

    public static /* synthetic */ boolean l(g gVar, InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return gVar.k(interfaceC2939m, interfaceC2939m2, z10, z11);
    }

    public static /* synthetic */ boolean o(g gVar, m0 m0Var, m0 m0Var2, boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            function2 = c.f17482q;
        }
        return gVar.n(m0Var, m0Var2, z10, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2) {
        return false;
    }

    private final boolean q(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2, Function2 function2, boolean z10) {
        InterfaceC2939m interfaceC2939mB = interfaceC2939m.b();
        InterfaceC2939m interfaceC2939mB2 = interfaceC2939m2.b();
        return ((interfaceC2939mB instanceof InterfaceC2928b) || (interfaceC2939mB2 instanceof InterfaceC2928b)) ? ((Boolean) function2.w(interfaceC2939mB, interfaceC2939mB2)).booleanValue() : l(this, interfaceC2939mB, interfaceC2939mB2, z10, false, 8, null);
    }

    private final h0 r(InterfaceC2927a interfaceC2927a) {
        while (interfaceC2927a instanceof InterfaceC2928b) {
            InterfaceC2928b interfaceC2928b = (InterfaceC2928b) interfaceC2927a;
            if (interfaceC2928b.l() != InterfaceC2928b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionD = interfaceC2928b.d();
            p026bb.n.f(collectionD, "getOverriddenDescriptors(...)");
            interfaceC2927a = (InterfaceC2928b) AbstractC1199u.J0(collectionD);
            if (interfaceC2927a == null) {
                return null;
            }
        }
        return interfaceC2927a.m();
    }

    public final boolean e(InterfaceC2927a interfaceC2927a, InterfaceC2927a interfaceC2927a2, boolean z10, boolean z11, boolean z12, p140jc.g gVar) {
        p026bb.n.g(interfaceC2927a, "a");
        p026bb.n.g(interfaceC2927a2, "b");
        p026bb.n.g(gVar, "kotlinTypeRefiner");
        if (p026bb.n.c(interfaceC2927a, interfaceC2927a2)) {
            return true;
        }
        if (!p026bb.n.c(interfaceC2927a.getName(), interfaceC2927a2.getName())) {
            return false;
        }
        if (z11 && (interfaceC2927a instanceof D) && (interfaceC2927a2 instanceof D) && ((D) interfaceC2927a).o0() != ((D) interfaceC2927a2).o0()) {
            return false;
        }
        if ((p026bb.n.c(interfaceC2927a.b(), interfaceC2927a2.b()) && (!z10 || !p026bb.n.c(r(interfaceC2927a), r(interfaceC2927a2)))) || i.E(interfaceC2927a) || i.E(interfaceC2927a2) || !q(interfaceC2927a, interfaceC2927a2, d.f17483q, z10)) {
            return false;
        }
        o oVarI = o.i(gVar, new e(z10, interfaceC2927a, interfaceC2927a2));
        p026bb.n.f(oVarI, "create(...)");
        o.i.a aVarC = oVarI.E(interfaceC2927a, interfaceC2927a2, null, !z12).c();
        o.i.a aVar = o.i.a.OVERRIDABLE;
        return aVarC == aVar && oVarI.E(interfaceC2927a2, interfaceC2927a, null, z12 ^ true).c() == aVar;
    }

    public final boolean k(InterfaceC2939m interfaceC2939m, InterfaceC2939m interfaceC2939m2, boolean z10, boolean z11) {
        if ((interfaceC2939m instanceof InterfaceC2931e) && (interfaceC2939m2 instanceof InterfaceC2931e)) {
            return j((InterfaceC2931e) interfaceC2939m, (InterfaceC2931e) interfaceC2939m2);
        }
        if ((interfaceC2939m instanceof m0) && (interfaceC2939m2 instanceof m0)) {
            return o(this, (m0) interfaceC2939m, (m0) interfaceC2939m2, z10, null, 8, null);
        }
        if ((interfaceC2939m instanceof InterfaceC2927a) && (interfaceC2939m2 instanceof InterfaceC2927a)) {
            return f(this, (InterfaceC2927a) interfaceC2939m, (InterfaceC2927a) interfaceC2939m2, z10, z11, false, jc.g.a.f38409a, 16, null);
        }
        return ((interfaceC2939m instanceof N) && (interfaceC2939m2 instanceof N)) ? p026bb.n.c(((N) interfaceC2939m).f(), ((N) interfaceC2939m2).f()) : p026bb.n.c(interfaceC2939m, interfaceC2939m2);
    }

    public final boolean m(m0 m0Var, m0 m0Var2, boolean z10) {
        p026bb.n.g(m0Var, "a");
        p026bb.n.g(m0Var2, "b");
        return o(this, m0Var, m0Var2, z10, null, 8, null);
    }

    public final boolean n(m0 m0Var, m0 m0Var2, boolean z10, Function2 function2) {
        p026bb.n.g(m0Var, "a");
        p026bb.n.g(m0Var2, "b");
        p026bb.n.g(function2, "equivalentCallables");
        if (p026bb.n.c(m0Var, m0Var2)) {
            return true;
        }
        return !p026bb.n.c(m0Var.b(), m0Var2.b()) && q(m0Var, m0Var2, function2, z10) && m0Var.getIndex() == m0Var2.getIndex();
    }
}
