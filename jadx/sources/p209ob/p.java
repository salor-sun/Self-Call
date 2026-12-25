package p209ob;

import Na.AbstractC1199u;
import Qb.f;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p112hc.n;
import p126ic.AbstractC2530d0;
import p126ic.B0;
import p126ic.N0;
import p126ic.S;
import p126ic.V;
import p126ic.r0;
import p126ic.v0;
import p154kc.l;
import p196nc.d;
import p251rb.AbstractC2945t;
import p251rb.E;
import p251rb.EnumC2932f;
import p251rb.h0;
import p265sb.h;
import p293ub.C3025p;
import p293ub.G;
import p293ub.U;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final G f40975a;

    static {
        C3025p c3025p = new C3025p(l.f38704a.i(), o.f40867s);
        EnumC2932f enumC2932f = EnumC2932f.INTERFACE;
        f fVarF = o.f40870v.f();
        h0 h0Var = h0.f42540a;
        n nVar = p112hc.f.f37333e;
        G g10 = new G(c3025p, enumC2932f, false, false, fVarF, h0Var, nVar);
        g10.T0(E.ABSTRACT);
        g10.V0(AbstractC2945t.f42552e);
        g10.U0(AbstractC1199u.e(U.Y0(g10, h.f43060m.b(), false, N0.IN_VARIANCE, f.l("T"), 0, nVar)));
        g10.R0();
        f40975a = g10;
    }

    public static final AbstractC2530d0 a(S s10) {
        p026bb.n.g(s10, "suspendFunType");
        h.r(s10);
        i iVarN = d.n(s10);
        h annotations = s10.getAnnotations();
        S sK = h.k(s10);
        List listE = h.e(s10);
        List listM = h.m(s10);
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(((B0) it.next()).getType());
        }
        r0 r0VarK = r0.f37907r.k();
        v0 v0VarN = f40975a.n();
        p026bb.n.f(v0VarN, "getTypeConstructor(...)");
        List listG0 = AbstractC1199u.G0(arrayList, V.k(r0VarK, v0VarN, AbstractC1199u.e(d.d(h.l(s10))), false, null, 16, null));
        AbstractC2530d0 abstractC2530d0J = d.n(s10).J();
        p026bb.n.f(abstractC2530d0J, "getNullableAnyType(...)");
        return h.b(iVarN, annotations, sK, listE, listG0, null, abstractC2530d0J, (IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? false : false).Y0(s10.V0());
    }
}
