package Ub;

import p126ic.AbstractC2530d0;
import p126ic.G0;
import p126ic.N0;
import p126ic.S;
import p251rb.A;
import p251rb.I;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.Z;
import p251rb.a0;
import p251rb.r0;
import p251rb.u0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Qb.c f17499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Qb.b f17500b;

    static {
        Qb.c cVar = new Qb.c("kotlin.jvm.JvmInline");
        f17499a = cVar;
        f17500b = Qb.b.f13822d.c(cVar);
    }

    public static final boolean a(InterfaceC2927a interfaceC2927a) {
        p026bb.n.g(interfaceC2927a, "<this>");
        if (!(interfaceC2927a instanceof a0)) {
            return false;
        }
        Z zA0 = ((a0) interfaceC2927a).a0();
        p026bb.n.f(zA0, "getCorrespondingProperty(...)");
        return f(zA0);
    }

    public static final boolean b(InterfaceC2939m interfaceC2939m) {
        p026bb.n.g(interfaceC2939m, "<this>");
        return (interfaceC2939m instanceof InterfaceC2931e) && (((InterfaceC2931e) interfaceC2939m).Z() instanceof A);
    }

    public static final boolean c(S s10) {
        p026bb.n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR != null) {
            return b(interfaceC2934hR);
        }
        return false;
    }

    public static final boolean d(InterfaceC2939m interfaceC2939m) {
        p026bb.n.g(interfaceC2939m, "<this>");
        return (interfaceC2939m instanceof InterfaceC2931e) && (((InterfaceC2931e) interfaceC2939m).Z() instanceof I);
    }

    public static final boolean e(u0 u0Var) {
        A aQ;
        p026bb.n.g(u0Var, "<this>");
        if (u0Var.T() != null) {
            return false;
        }
        InterfaceC2939m interfaceC2939mB = u0Var.b();
        Qb.f fVarC = null;
        InterfaceC2931e interfaceC2931e = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
        if (interfaceC2931e != null && (aQ = Yb.e.q(interfaceC2931e)) != null) {
            fVarC = aQ.c();
        }
        return p026bb.n.c(fVarC, u0Var.getName());
    }

    public static final boolean f(u0 u0Var) {
        r0 r0VarZ;
        p026bb.n.g(u0Var, "<this>");
        if (u0Var.T() != null) {
            return false;
        }
        InterfaceC2939m interfaceC2939mB = u0Var.b();
        InterfaceC2931e interfaceC2931e = interfaceC2939mB instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2939mB : null;
        if (interfaceC2931e == null || (r0VarZ = interfaceC2931e.Z()) == null) {
            return false;
        }
        Qb.f name = u0Var.getName();
        p026bb.n.f(name, "getName(...)");
        return r0VarZ.a(name);
    }

    public static final boolean g(InterfaceC2939m interfaceC2939m) {
        p026bb.n.g(interfaceC2939m, "<this>");
        return b(interfaceC2939m) || d(interfaceC2939m);
    }

    public static final boolean h(S s10) {
        p026bb.n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        if (interfaceC2934hR != null) {
            return g(interfaceC2934hR);
        }
        return false;
    }

    public static final boolean i(S s10) {
        p026bb.n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        return (interfaceC2934hR == null || !d(interfaceC2934hR) || p140jc.s.f38434a.U(s10)) ? false : true;
    }

    public static final S j(S s10) {
        p026bb.n.g(s10, "<this>");
        S sK = k(s10);
        if (sK != null) {
            return G0.f(s10).p(sK, N0.INVARIANT);
        }
        return null;
    }

    public static final S k(S s10) {
        A aQ;
        p026bb.n.g(s10, "<this>");
        InterfaceC2934h interfaceC2934hR = s10.U0().r();
        InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
        if (interfaceC2931e == null || (aQ = Yb.e.q(interfaceC2931e)) == null) {
            return null;
        }
        return (AbstractC2530d0) aQ.d();
    }
}
