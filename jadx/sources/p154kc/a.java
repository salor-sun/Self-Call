package p154kc;

import Na.AbstractC1199u;
import Na.X;
import Qb.f;
import java.util.List;
import p026bb.n;
import p027bc.k;
import p126ic.E0;
import p126ic.G0;
import p140jc.g;
import p251rb.AbstractC2945t;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.H;
import p251rb.InterfaceC2931e;
import p251rb.h0;
import p265sb.h;
import p293ub.C3018i;
import p293ub.C3020k;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends C3020k {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(f fVar) {
        n.g(fVar, "name");
        l lVar = l.f38704a;
        H hI = lVar.i();
        E e10 = E.OPEN;
        EnumC2932f enumC2932f = EnumC2932f.CLASS;
        List listL = AbstractC1199u.l();
        h0 h0Var = h0.f42540a;
        super(hI, fVar, e10, enumC2932f, listL, h0Var, false, p112hc.f.f37333e);
        C3018i c3018iU1 = C3018i.u1(this, h.f43060m.b(), true, h0Var);
        c3018iU1.x1(AbstractC1199u.l(), AbstractC2945t.f42551d);
        n.f(c3018iU1, "apply(...)");
        k kVarB = l.b(h.SCOPE_FOR_ERROR_CLASS, c3018iU1.getName().toString(), "");
        k kVar = k.f38634I0;
        c3018iU1.n1(new i(lVar.e(kVar, new String[0]), kVarB, kVar, null, false, new String[0], 24, null));
        R0(kVarB, X.c(c3018iU1), c3018iU1);
    }

    @Override // p293ub.AbstractC3010a, p251rb.j0
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2931e c(G0 g10) {
        n.g(g10, "substitutor");
        return this;
    }

    @Override // p293ub.AbstractC3010a, p293ub.z
    public k m0(E0 e10, g gVar) {
        n.g(e10, "typeSubstitution");
        n.g(gVar, "kotlinTypeRefiner");
        return l.b(h.SCOPE_FOR_ERROR_CLASS, getName().toString(), e10.toString());
    }

    @Override // p293ub.C3020k
    public String toString() {
        String strF = getName().f();
        n.f(strF, "asString(...)");
        return strF;
    }
}
